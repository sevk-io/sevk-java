package io.sevk.resources;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.types.MonthlyLimitRequest;

final class MonthlyLimitBody {
    private MonthlyLimitBody() {
    }

    static JsonObject from(MonthlyLimitRequest request) {
        JsonObject body = new JsonObject();

        if (request != null) {
            if (request.getMonthlyEmailLimit() == null) {
                body.add("monthlyEmailLimit", JsonNull.INSTANCE);
            } else {
                body.addProperty("monthlyEmailLimit", request.getMonthlyEmailLimit());
            }
        }

        return body;
    }
}
