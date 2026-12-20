package io.sevk.types;

public class UpdateOutboundQuotaRequest extends MonthlyLimitRequest {
    public UpdateOutboundQuotaRequest(Integer monthlyEmailLimit) {
        super(monthlyEmailLimit);
    }
}
