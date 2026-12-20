package io.sevk.types;

public class CreateInboundRouteRequest extends InboundRouteFields<CreateInboundRouteRequest> {
    public CreateInboundRouteRequest() {
    }

    public CreateInboundRouteRequest(String name, String pattern, String target) {
        super(name, pattern, target);
    }

    @Override
    public CreateInboundRouteRequest name(String name) {
        return super.name(name);
    }

    @Override
    public CreateInboundRouteRequest pattern(String pattern) {
        return super.pattern(pattern);
    }

    @Override
    public CreateInboundRouteRequest target(String target) {
        return super.target(target);
    }

    @Override
    protected CreateInboundRouteRequest self() {
        return this;
    }
}
