package org.example.interceptor;

import io.vertx.core.Handler;
import io.vertx.ext.web.client.impl.HttpContext;

public class LoggingInterceptor implements Handler<HttpContext<?>> {
    @Override
    public void handle(HttpContext<?> context) {
        // 1. Log Request
        System.out.println(">>> OUTGOING: " + context.request().method() + " " + context.request().uri());

        // 2. Proceed
        context.next();

        // 3. (Optional) You can also intercept the response here if needed using context.clientPhase()
    }
}