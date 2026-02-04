package org.example.exception;

import io.vertx.core.Handler;
import io.vertx.core.json.JsonObject;
import io.vertx.rxjava3.ext.web.RoutingContext;

public class GlobalErrorHandler implements Handler<RoutingContext> {
    @Override
    public void handle(RoutingContext ctx) {
        Throwable failure = ctx.failure();
        int statusCode = ctx.statusCode() != -1 ? ctx.statusCode() : 500;

        String message = failure != null ? failure.getMessage() : "Unknown Server Error";

        System.err.println("❌ GLOBAL ERROR: " + message);

        ctx.response()
                .setStatusCode(statusCode)
                .putHeader("content-type", "application/json")
                .end(new JsonObject()
                        .put("success", false)
                        .put("error", message)
                        .put("code", statusCode)
                        .encode()
                );
    }
}