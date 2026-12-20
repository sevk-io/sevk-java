package io.sevk.types;

public class UpdateInboundQuotaRequest extends MonthlyLimitRequest {
    public UpdateInboundQuotaRequest(Integer monthlyEmailLimit) {
        super(monthlyEmailLimit);
    }
}
