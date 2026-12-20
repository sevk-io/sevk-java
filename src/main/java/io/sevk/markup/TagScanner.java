package io.sevk.markup;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class TagScanner {
    private static final Pattern DIV_OPEN = openingPattern("div");
    private static final Pattern DIV_CLOSE = Pattern.compile("</div>", Pattern.CASE_INSENSITIVE);
    private static final Pattern HIDDEN_STYLE = Pattern.compile("style=[\"'][^\"']*display:\\s*none", Pattern.CASE_INSENSITIVE);
    private static final Pattern CODE_BLOCK_OPEN = openingPattern("codeblock");
    private static final Pattern CODE_BLOCK_CLOSE = closingPattern("codeblock");
    private static final Pattern HELD_MARK = Pattern.compile("\u007F(?:\u007F|([0-9]+)\u007F)");

    private TagScanner() {
    }

    static String holdCodeBlocks(String text, List<HeldCodeBlock> held) {
        Matcher opening = CODE_BLOCK_OPEN.matcher(text);
        Matcher closing = CODE_BLOCK_CLOSE.matcher(text);
        StringBuilder output = new StringBuilder();
        int lastIndex = 0;

        while (opening.find(lastIndex)) {
            int open = opening.start();
            int closingBracket = findTagEnd(text, open + 10);
            if (closingBracket == -1 || !closing.find(closingBracket + 1)) {
                break;
            }

            output.append(text.substring(lastIndex, open).replace("\u007F", "\u007F\u007F"))
                .append('\u007F').append(held.size()).append('\u007F');
            held.add(new HeldCodeBlock(
                text.substring(open, closing.end()),
                text.substring(open + 10, closingBracket),
                text.substring(closingBracket + 1, closing.start())));
            lastIndex = closing.end();
        }

        return output.append(text.substring(lastIndex).replace("\u007F", "\u007F\u007F")).toString();
    }

    static String releaseCodeBlocks(String text, List<HeldCodeBlock> held, BiFunction<HeldCodeBlock, Integer, String> render) {
        Matcher mark = HELD_MARK.matcher(text);
        StringBuilder output = new StringBuilder();
        int lastIndex = 0;

        while (mark.find()) {
            output.append(text, lastIndex, mark.start());
            lastIndex = mark.end();

            if (mark.group(1) == null) {
                output.append('\u007F');
                continue;
            }

            HeldCodeBlock block = heldAt(held, mark.group(1));
            output.append(block == null ? mark.group() : render.apply(block, output.length()));
        }

        return output.append(text, lastIndex, text.length()).toString();
    }

    static String writtenCodeBlocks(String text, List<HeldCodeBlock> held) {
        return releaseCodeBlocks(text, held, (block, length) -> block.source);
    }

    static String replaceSelfClosing(String source, String tag, boolean selfCloseOnly, Function<String, String> processor) {
        Matcher opening = openingPattern(tag).matcher(source);
        int nameLength = tag.length() + 1;
        StringBuilder output = new StringBuilder();
        int lastIndex = 0;
        int position = 0;

        while (position <= source.length() && opening.find(position)) {
            int open = opening.start();
            int closingBracket = findTagEnd(source, open + nameLength);
            if (closingBracket == -1) {
                break;
            }
            position = closingBracket + 1;
            if (selfCloseOnly && source.charAt(closingBracket - 1) != '/') {
                continue;
            }

            int attributesEnd = selfCloseOnly ? closingBracket - 1 : closingBracket;
            output.append(source, lastIndex, open).append(processor.apply(source.substring(open + nameLength, attributesEnd)));
            lastIndex = closingBracket + 1;
        }

        return output.append(source, lastIndex, source.length()).toString();
    }

    static String getFirstTagContent(String source, String tag) {
        Matcher opening = openingPattern(tag).matcher(source);
        if (!opening.find()) {
            return null;
        }
        int closingBracket = findTagEnd(source, opening.start() + tag.length() + 1);
        if (closingBracket == -1) {
            return null;
        }
        Matcher closing = closingPattern(tag).matcher(source);
        if (!closing.find(closingBracket + 1)) {
            return null;
        }
        return source.substring(closingBracket + 1, closing.start());
    }

    static List<String> getAllTagContents(String source, String tag) {
        Matcher opening = openingPattern(tag).matcher(source);
        Matcher closing = closingPattern(tag).matcher(source);
        List<String> contents = new ArrayList<>();
        int position = 0;

        while (position <= source.length() && opening.find(position)) {
            int closingBracket = findTagEnd(source, opening.start() + tag.length() + 1);
            if (closingBracket == -1 || !closing.find(closingBracket + 1)) {
                break;
            }
            contents.add(source.substring(closingBracket + 1, closing.start()));
            position = closing.end();
        }

        return contents;
    }

    static String stripTagPairs(String source, String tag) {
        Matcher opening = openingPattern(tag).matcher(source);
        Matcher closing = closingPattern(tag).matcher(source);
        StringBuilder output = new StringBuilder();
        int lastIndex = 0;
        int position = 0;

        while (position <= source.length() && opening.find(position)) {
            int closingBracket = findTagEnd(source, opening.start() + tag.length() + 1);
            if (closingBracket == -1 || !closing.find(closingBracket + 1)) {
                break;
            }
            output.append(source, lastIndex, opening.start());
            lastIndex = closing.end();
            position = lastIndex;
        }

        return output.append(source, lastIndex, source.length()).toString();
    }

    static List<String> getTagAttributes(String source, String tag) {
        Matcher opening = openingPattern(tag).matcher(source);
        List<String> attributes = new ArrayList<>();
        int position = 0;

        while (position <= source.length() && opening.find(position)) {
            int closingBracket = findTagEnd(source, opening.start() + tag.length() + 1);
            if (closingBracket == -1) {
                break;
            }
            attributes.add(source.substring(opening.start() + tag.length() + 1, closingBracket));
            position = closingBracket + 1;
        }

        return attributes;
    }

    static String[] findHiddenPreviewDiv(String html) {
        Matcher opening = DIV_OPEN.matcher(html);
        Matcher closing = DIV_CLOSE.matcher(html);
        int position = 0;

        while (position <= html.length() && opening.find(position)) {
            int open = opening.start();
            int closingBracket = findTagEnd(html, open + 4);
            if (closingBracket == -1) {
                return null;
            }
            if (HIDDEN_STYLE.matcher(html.substring(open, closingBracket + 1)).find()) {
                if (!closing.find(closingBracket + 1)) {
                    return null;
                }
                return new String[] {html.substring(closingBracket + 1, closing.start()), html.substring(open, closing.end())};
            }
            position = closingBracket + 1;
        }

        return null;
    }

    static int findTagEnd(String source, int from) {
        char quote = 0;

        for (int index = from; index < source.length(); index++) {
            char character = source.charAt(index);

            if (quote != 0) {
                if (character == '<') {
                    break;
                }

                if (character == quote) {
                    quote = 0;
                }
            } else if ((character == '"' || character == '\'') && index > 0 && source.charAt(index - 1) == '=') {
                quote = character;
            } else if (character == '>') {
                return index;
            }
        }

        return source.indexOf('>', from);
    }

    private static HeldCodeBlock heldAt(List<HeldCodeBlock> held, String digits) {
        try {
            int index = Integer.parseInt(digits);

            return index < held.size() ? held.get(index) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static Pattern openingPattern(String tag) {
        return Pattern.compile("<" + Pattern.quote(tag) + "(?=[ \\t\\n\\r\\f/>])", Pattern.CASE_INSENSITIVE);
    }

    private static Pattern closingPattern(String tag) {
        return Pattern.compile("</" + Pattern.quote(tag) + ">", Pattern.CASE_INSENSITIVE);
    }
}
