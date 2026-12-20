package io.sevk.types;

public class UpdateInboundRouteRequest extends InboundRouteFields<UpdateInboundRouteRequest> {
    @Override
    public UpdateInboundRouteRequest name(String name) {
        return super.name(name);
    }

    @Override
    public UpdateInboundRouteRequest pattern(String pattern) {
        return super.pattern(pattern);
    }

    @Override
    public UpdateInboundRouteRequest target(String target) {
        return super.target(target);
    }

    @Override
    protected UpdateInboundRouteRequest self() {
        return this;
    }
}
