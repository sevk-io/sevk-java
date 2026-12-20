package io.sevk.markup;

import static io.sevk.markup.MarkupSupport.assertMarkupDepth;
import static io.sevk.markup.MarkupSupport.extractAllStyleAttributes;
import static io.sevk.markup.MarkupSupport.parseAttributes;
import static io.sevk.markup.MarkupSupport.processListItems;
import static io.sevk.markup.MarkupSupport.processTag;
import static io.sevk.markup.MarkupSupport.styleToString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class MarkupProcessor {
    private static final Pattern ANCHOR_OPEN = TagScanner.openingPattern("a");
    private static final Pattern ANCHOR_CLOSE = Pattern.compile("</a>", Pattern.CASE_INSENSITIVE);
    private static final Pattern CLASS_SEPARATOR = Pattern.compile("[ \\t\\n\\f\\r]+");
    private static final Pattern COLUMN = Pattern.compile("class=\"sevk-column[ \"]");
    private static final Pattern COLUMN_STYLE = Pattern.compile("<td class=\"sevk-column((?: [^\"]*)?)\" style=\"([^\"]*)\"");
    private static final Pattern OWN_WIDTH = Pattern.compile("(?:^|;)\\s*(?:min-|max-)?width\\s*:");

    static String processMarkup(String content, List<HeldCodeBlock> held, List<String> gapStylesCollector) {
        assertMarkupDepth(content);
        RenderBudget budget = new RenderBudget();
        String result = processTag(content, "block", (attrs, inner) -> expandBlock(attrs, inner, held), budget, true);

        result = TagScanner.replaceSelfClosing(result, "block", true, attributes -> expandBlock(parseAttributes(attributes, true), "", held));
        assertMarkupDepth(result);
        result = result.replaceAll("(?i)<link([ \\t\\n\\r\\f]+(?:[\\w-]+=(?:\"[^\"]*\"|'[^']*')\\s+)*)href=", "<sevk-link$1href=");
        result = result.replaceAll("(?i)</link>", "</sevk-link>");

        result = processTag(result, "section", (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            Map<String, String> tdStyle = new LinkedHashMap<>();

            for (String key : new String[] {"padding", "padding-top", "padding-right", "padding-bottom", "padding-left"}) {
                if (style.containsKey(key)) { tdStyle.put(key, style.remove(key)); }
            }
            if (style.containsKey("text-align")) { tdStyle.put("text-align", style.remove("text-align")); }

            String[] radiusKeys = {"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-left-radius", "border-bottom-right-radius"};
            for (String rk : radiusKeys) {
                if (style.containsKey(rk)) { style.put("border-collapse", "separate"); break; }
            }

            String styleStr = styleToString(style);
            String tdStyleStr = styleToString(tdStyle);
            return "<table align=\"center\" width=\"100%\" border=\"0\" cellPadding=\"0\" cellSpacing=\"0\" role=\"presentation\" style=\"" + styleStr + "\"" + classAttribute(attrs) + ">\n" +
                "<tbody>\n<tr>\n<td style=\"" + tdStyleStr + "\">" + inner + "</td>\n</tr>\n</tbody>\n</table>";
        }, budget);

        result = processTag(result, "column", (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            if (!style.containsKey("vertical-align")) {
                style.put("vertical-align", "top");
            }
            String styleStr = styleToString(style);
            return "<td class=\"" + classList(attrs, "sevk-column") + "\" style=\"" + styleStr + "\">" + inner + "</td>";
        }, budget);

        final int[] rowCounter = {0};
        result = processTag(result, "row", (attrs, inner) -> {
            String gap = attrs.getOrDefault("gap", "0");
            Map<String, String> style = extractAllStyleAttributes(attrs);
            style.remove("gap");

            String gapPx = gap.replaceFirst("px", "");
            int gapNum = parsePx(gapPx);

            String rowId = "sevk-row-" + rowCounter[0]++;

            String processedInner = inner;
            Matcher colCountMatcher = COLUMN.matcher(processedInner);
            int columnCount = 0;

            while (colCountMatcher.find()) {
                columnCount++;
            }

            if (columnCount > 1) {
                String equalWidth = (100 / columnCount) + "%";
                Matcher column = COLUMN_STYLE.matcher(processedInner);
                StringBuilder widened = new StringBuilder();
                while (column.find()) {
                    String existingStyle = column.group(2);
                    String replacement = OWN_WIDTH.matcher(existingStyle).find()
                        ? column.group()
                        : "<td class=\"sevk-column" + column.group(1) + "\" style=\"width:" + equalWidth + ";" + existingStyle + "\"";
                    column.appendReplacement(widened, Matcher.quoteReplacement(replacement));
                }
                column.appendTail(widened);
                processedInner = widened.toString();
            }

            if (gapNum > 0) {
                String spacerTd = "</td><td class=\"sevk-gap\" style=\"width:" + gapPx + "px;min-width:" + gapPx + "px\" width=\"" + gapPx + "\"></td><td class=\"sevk-column";
                processedInner = processedInner.replaceAll("</td>\\s*<td class=\"sevk-column([ \"])", Matcher.quoteReplacement(spacerTd) + "$1");

                gapStylesCollector.add(
                    "." + rowId + " .sevk-gap{display:none !important;}" +
                    "." + rowId + " > tbody > tr > td.sevk-column{display:block !important;width:100% !important;margin-bottom:" + gapPx + "px !important;}" +
                    "." + rowId + " > tbody > tr > td.sevk-column:last-of-type{margin-bottom:0 !important;}"
                );
            }

            String styleStr = styleToString(style);
            return "<table align=\"center\" width=\"100%\" border=\"0\" cellPadding=\"0\" cellSpacing=\"0\" role=\"presentation\" class=\"" + classList(attrs, "sevk-row-table", rowId) + "\" style=\"" + styleStr + "\">\n" +
                "<tbody style=\"width:100%\">\n<tr style=\"width:100%\">" + processedInner.replaceAll("class=\"sevk-column([ \"])", "class=\"sevk-column\u007F$1") + "</tr>\n</tbody>\n</table>";
        }, budget);
        result = result.replaceAll("class=\"sevk-column\u007F([ \"])", "class=\"sevk-column$1");

        result = processTag(result, "container", (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            Map<String, String> tdStyle = new LinkedHashMap<>();
            Map<String, String> tableStyle = new LinkedHashMap<>();

            Set<String> visualKeys = new HashSet<>(Arrays.asList(
                "background-color", "background-image", "background-size", "background-position", "background-repeat",
                "border", "border-top", "border-right", "border-bottom", "border-left",
                "border-color", "border-width", "border-style",
                "border-radius", "border-top-left-radius", "border-top-right-radius",
                "border-bottom-left-radius", "border-bottom-right-radius",
                "padding", "padding-top", "padding-right", "padding-bottom", "padding-left"
            ));

            for (Map.Entry<String, String> entry : style.entrySet()) {
                if (visualKeys.contains(entry.getKey())) {
                    tdStyle.put(entry.getKey(), entry.getValue());
                } else {
                    tableStyle.put(entry.getKey(), entry.getValue());
                }
            }

            boolean hasBorderRadius = tdStyle.containsKey("border-radius")
                || tdStyle.containsKey("border-top-left-radius")
                || tdStyle.containsKey("border-top-right-radius")
                || tdStyle.containsKey("border-bottom-left-radius")
                || tdStyle.containsKey("border-bottom-right-radius");
            if (hasBorderRadius) {
                tableStyle.put("border-collapse", "separate");
            }

            String widthVal = tableStyle.get("width");
            if (widthVal != null && !"100%".equals(widthVal) && !"auto".equals(widthVal)) {
                if (!tableStyle.containsKey("max-width")) {
                    tableStyle.put("max-width", widthVal);
                }
                tableStyle.put("width", "100%");
            }

            String tableStyleStr = styleToString(tableStyle);
            String tdStyleStr = styleToString(tdStyle);
            return "<table width=\"100%\" border=\"0\" cellPadding=\"0\" cellSpacing=\"0\" role=\"presentation\" style=\"" + tableStyleStr + "\"" + classAttribute(attrs) + ">\n" +
                "<tbody>\n<tr style=\"width:100%\">\n<td style=\"" + tdStyleStr + "\">" + inner + "</td>\n</tr>\n</tbody>\n</table>";
        }, budget);

        result = processTag(result, "heading", (attrs, inner) -> {
            String level = attrs.getOrDefault("level", "").isEmpty() ? "1" : attrs.get("level");
            Map<String, String> style = extractAllStyleAttributes(attrs);
            style.putIfAbsent("margin", "0");
            String styleStr = styleToString(style);
            return "<h" + level + " style=\"" + styleStr + "\"" + classAttribute(attrs) + ">" + inner + "</h" + level + ">";
        }, budget);

        result = processTag(result, "paragraph", (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            style.putIfAbsent("margin", "0");
            String styleStr = styleToString(style);
            return "<p style=\"" + styleStr + "\"" + classAttribute(attrs) + ">" + inner + "</p>";
        }, budget);

        result = processTag(result, "text", (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            String styleStr = styleToString(style);
            return "<span style=\"" + styleStr + "\"" + classAttribute(attrs) + ">" + inner + "</span>";
        }, budget);

        result = processTag(result, "button", (attrs, inner) -> processButton(attrs, processImages(inner, false)), budget);

        result = processTag(result, "sevk-link", (attrs, inner) -> {
            String href = attrs.getOrDefault("href", "");
            String target = attrs.getOrDefault("target", "");
            href = href.isEmpty() ? "#" : href;
            target = target.isEmpty() ? "_blank" : target;
            Map<String, String> style = extractAllStyleAttributes(attrs);
            String styleStr = styleToString(style);
            return "<a href=\"" + href + "\" target=\"" + target + "\" style=\"" + styleStr + "\"" + classAttribute(attrs) + ">"
                + processImages(inner, false) + "</a>";
        }, budget);

        result = processImagesOutsideAnchors(result);
        result = result.replaceAll("(?i)</image>", "");

        result = TagScanner.replaceSelfClosing(result, "divider", false, attributes -> {
            Map<String, String> attrs = parseAttributes(attributes);
            String styleStr = styleToString(extractAllStyleAttributes(attrs));

            return "<hr style=\"" + styleStr + "\"" + classAttribute(attrs) + " />";
        });
        result = result.replaceAll("(?i)</divider>", "");

        result = processTag(result, "list", (attrs, inner) -> {
            String listType = attrs.getOrDefault("type", "unordered");
            String tag = "ordered".equals(listType) ? "ol" : "ul";
            Map<String, String> style = extractAllStyleAttributes(attrs);
            style.putIfAbsent("margin", "0");
            String listStyleType = attrs.get("list-style-type");
            if (listStyleType != null) {
                style.put("list-style-type", listStyleType);
            }
            String styleStr = styleToString(style);
            String classStr = classAttribute(attrs);
            return "<" + tag + " style=\"" + styleStr + "\"" + classStr + ">" + inner + "</" + tag + ">";
        }, budget);

        result = processListItems(result, (attrs, inner) -> {
            Map<String, String> style = extractAllStyleAttributes(attrs);
            String styleStr = styleToString(style);
            String classStr = classAttribute(attrs);
            return "<li style=\"" + styleStr + "\"" + classStr + ">" + inner + "</li>";
        }, budget);

        budget.chargeScanWork(result.length());
        result = TagScanner.releaseCodeBlocks(result, held, (block, length) -> {
            String html = SyntaxHighlighter.processCodeBlock(parseAttributes(block.attributes), block.code, budget);
            if (length + html.length() > RenderBudget.MAX_RENDER_OUTPUT) {
                throw new IllegalArgumentException("Email markup expands beyond the maximum size of " + RenderBudget.MAX_RENDER_OUTPUT + " bytes");
            }
            return html;
        });

        result = result.replaceAll("(?i)</(?:container|section|row|column|heading|paragraph|text|button|sevk-link)>", "");

        for (String wrapper : new String[] {"sevk-email", "sevk-body", "email", "mail", "body"}) {
            result = TagScanner.replaceSelfClosing(result, wrapper, false, attributes -> "");
            result = result.replaceAll("(?i)</" + wrapper + ">", "");
        }

        gapStylesCollector.replaceAll(rule -> TagScanner.writtenCodeBlocks(rule, held));

        return result.trim();
    }

    private static String expandBlock(Map<String, String> attrs, String inner, List<HeldCodeBlock> held) {
        Map<String, String> written = Map.of(
            "template", TagScanner.writtenCodeBlocks(attrs.getOrDefault("template", ""), held),
            "config", TagScanner.writtenCodeBlocks(attrs.getOrDefault("config", ""), held));

        return TagScanner.holdCodeBlocks(TemplateEngine.processBlockTag(written, TagScanner.writtenCodeBlocks(inner, held)), held);
    }

    private static String processImagesOutsideAnchors(String content) {
        Matcher opening = ANCHOR_OPEN.matcher(content);
        Matcher closing = ANCHOR_CLOSE.matcher(content);
        StringBuilder output = new StringBuilder();
        int lastIndex = 0;

        while (opening.find(lastIndex)) {
            int closingBracket = TagScanner.findTagEnd(content, opening.start() + 2);
            if (closingBracket == -1) {
                break;
            }

            int end = closing.find(closingBracket + 1) ? closing.end() : content.length();
            output.append(processImages(content.substring(lastIndex, opening.start()), true))
                .append(processImages(content.substring(opening.start(), end), false));
            lastIndex = end;
        }

        return output.append(processImages(content.substring(lastIndex), true)).toString();
    }

    private static String processImages(String content, boolean linkable) {
        return TagScanner.replaceSelfClosing(content, "image", false, attributes -> processImage(attributes, linkable));
    }

    private static String processImage(String attributes, boolean linkable) {
        Map<String, String> attrs = parseAttributes(attributes);
        String src = attrs.getOrDefault("src", "");
        String alt = attrs.getOrDefault("alt", "");
        String width = attrs.get("width");
        String height = attrs.get("height");

        Map<String, String> style = extractAllStyleAttributes(attrs);
        style.putIfAbsent("vertical-align", "middle");
        style.putIfAbsent("max-width", "100%");

        String styleStr = styleToString(style);
        String widthValue = width != null ? width.replaceFirst("px", "") : "";
        String heightValue = height != null ? height.replaceFirst("px", "") : "";
        String widthAttr = widthValue.isEmpty() ? "" : " width=\"" + widthValue + "\"";
        String heightAttr = heightValue.isEmpty() ? "" : " height=\"" + heightValue + "\"";
        String image = "<img src=\"" + src + "\" alt=\"" + alt + "\"" + widthAttr + heightAttr + " style=\"" + styleStr + "\"" + classAttribute(attrs) + " />";

        String href = attrs.getOrDefault("href", "");
        if (!linkable || href.isEmpty()) {
            return image;
        }

        String target = attrs.getOrDefault("target", "");
        return "<a href=\"" + href + "\" target=\"" + (target.isEmpty() ? "_blank" : target) + "\" style=\"text-decoration:none\">" + image + "</a>";
    }

    private static String processButton(Map<String, String> attrs, String inner) {
        String href = attrs.getOrDefault("href", "");
        href = href.isEmpty() ? "#" : href;
        Map<String, String> style = extractAllStyleAttributes(attrs);

        int[] padding = parsePadding(style);
        int paddingTop = padding[0];
        int paddingRight = padding[1];
        int paddingBottom = padding[2];
        int paddingLeft = padding[3];

        int y = paddingTop + paddingBottom;
        int textRaise = pxToPt(y);

        double[] plResult = computeFontWidthAndSpaceCount(paddingLeft);
        double plFontWidth = plResult[0];
        int plSpaceCount = (int) plResult[1];

        double[] prResult = computeFontWidthAndSpaceCount(paddingRight);
        double prFontWidth = prResult[0];
        int prSpaceCount = (int) prResult[1];

        Map<String, String> buttonStyle = new LinkedHashMap<>();
        buttonStyle.put("line-height", "100%");
        buttonStyle.put("text-decoration", "none");
        buttonStyle.put("display", "inline-block");
        buttonStyle.put("max-width", "100%");
        buttonStyle.put("mso-padding-alt", "0px");

        buttonStyle.putAll(style);

        buttonStyle.put("padding-top", paddingTop + "px");
        buttonStyle.put("padding-right", paddingRight + "px");
        buttonStyle.put("padding-bottom", paddingBottom + "px");
        buttonStyle.put("padding-left", paddingLeft + "px");

        String styleStr = styleToString(buttonStyle);

        StringBuilder leftMsoSpaces = new StringBuilder();

        for (int i = 0; i < plSpaceCount; i++) {
            leftMsoSpaces.append("&#8202;");
        }

        StringBuilder rightMsoSpaces = new StringBuilder();

        for (int i = 0; i < prSpaceCount; i++) {
            rightMsoSpaces.append("&#8202;");
        }

        return "<a href=\"" + href + "\" target=\"_blank\" style=\"" + styleStr + "\"" + classAttribute(attrs) + ">" +
            "<!--[if mso]><i style=\"mso-font-width:" + Math.round(plFontWidth * 100) + "%;mso-text-raise:" + textRaise + "\" hidden>" + leftMsoSpaces + "</i><![endif]-->" +
            "<span style=\"max-width:100%;display:inline-block;line-height:120%;mso-padding-alt:0px;mso-text-raise:" + pxToPt(paddingBottom) + "\">" + inner + "</span>" +
            "<!--[if mso]><i style=\"mso-font-width:" + Math.round(prFontWidth * 100) + "%\" hidden>" + rightMsoSpaces + "&#8203;</i><![endif]-->" +
            "</a>";
    }

    private static int[] parsePadding(Map<String, String> style) {
        int pt = 0, pr = 0, pb = 0, pl = 0;
        String padding = style.get("padding");
        if (padding != null) {
            String[] parts = padding.trim().split("\\s+");
            switch (parts.length) {
                case 1: {
                    int val = parsePx(parts[0]);
                    pt = pr = pb = pl = val;
                    break;
                }
                case 2: {
                    int vertical = parsePx(parts[0]);
                    int horizontal = parsePx(parts[1]);
                    pt = vertical;
                    pr = horizontal;
                    pb = vertical;
                    pl = horizontal;
                    break;
                }
                case 3: {
                    pt = parsePx(parts[0]);
                    pr = parsePx(parts[1]);
                    pb = parsePx(parts[2]);
                    pl = parsePx(parts[1]);
                    break;
                }
                case 4: {
                    pt = parsePx(parts[0]);
                    pr = parsePx(parts[1]);
                    pb = parsePx(parts[2]);
                    pl = parsePx(parts[3]);
                    break;
                }
            }
        }

        if (style.containsKey("padding-top")) {
            pt = parsePx(style.get("padding-top"));
        }
        if (style.containsKey("padding-right")) {
            pr = parsePx(style.get("padding-right"));
        }
        if (style.containsKey("padding-bottom")) {
            pb = parsePx(style.get("padding-bottom"));
        }
        if (style.containsKey("padding-left")) {
            pl = parsePx(style.get("padding-left"));
        }

        return new int[]{pt, pr, pb, pl};
    }

    private static String classList(Map<String, String> attrs, String... builtIn) {
        List<String> classes = new ArrayList<>(Arrays.asList(builtIn));
        for (String name : CLASS_SEPARATOR.split(attrs.getOrDefault("class", ""))) {
            if (!name.isEmpty() && !classes.contains(name)) {
                classes.add(name);
            }
        }

        return String.join(" ", classes);
    }

    static String classAttribute(Map<String, String> attrs) {
        String classes = classList(attrs);

        return classes.isEmpty() ? "" : " class=\"" + classes + "\"";
    }

    private static int parsePx(String s) {
        String value = s.trim();
        int end = value.startsWith("+") || value.startsWith("-") ? 1 : 0;
        while (end < value.length() && value.charAt(end) >= '0' && value.charAt(end) <= '9') {
            end++;
        }
        try {
            return Integer.parseInt(value.substring(0, end));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static int pxToPt(int px) {
        return Math.floorDiv(px * 3 + 2, 4);
    }

    private static double[] computeFontWidthAndSpaceCount(int expectedWidth) {
        if (expectedWidth <= 0) {
            return new double[]{0, 0};
        }

        int spaceCount = Math.min(1000, Math.max(1, (int) Math.ceil(expectedWidth / 10.0)));
        return new double[]{(double) expectedWidth / spaceCount / 2.0, spaceCount};
    }

}
