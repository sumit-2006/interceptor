package org.example.interceptor;

import io.vertx.core.Handler;
import io.vertx.ext.web.client.impl.HttpContext;

public class AuthInterceptor implements Handler<HttpContext<?>> {
    private final String type; // "HEADER" or "QUERY"
    private final String keyName;
    private final String keyValue;

    public AuthInterceptor(String type, String keyName, String keyValue) {
        this.type = type;
        this.keyName = keyName;
        this.keyValue = keyValue;
    }

    @Override
    public void handle(HttpContext<?> context) {
        if ("HEADER".equalsIgnoreCase(type)) {
            context.request().putHeader(keyName, "Bearer " + keyValue);
        } else if ("QUERY".equalsIgnoreCase(type)) {
            context.request().addQueryParam(keyName, keyValue);
        }
        context.next();
    }
}