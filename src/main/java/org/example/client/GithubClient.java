package org.example.client;

import io.reactivex.rxjava3.core.Single;
import io.vertx.core.json.JsonObject;
import io.vertx.rxjava3.core.Vertx;
import io.vertx.rxjava3.ext.web.client.HttpResponse;

// NOTE: No WebClient imports here to prevent confusion!

public class GithubClient {

    // 1. We hold the RxJava client for the public methods
    private final io.vertx.rxjava3.ext.web.client.WebClient rxWebClient;

    public GithubClient(Vertx vertx, String token) {
        // 2. Get the underlying CORE Vert.x instance
        io.vertx.core.Vertx coreVertx = vertx.getDelegate();

        // 3. Create the CORE Client explicitly (This is the one with addInterceptor)
        io.vertx.ext.web.client.WebClient coreClient = io.vertx.ext.web.client.WebClient.create(coreVertx);

        // 4. Add Interceptor to the CORE client
        coreClient.addInterceptor(ctx -> {
            System.out.println(">> [GitHub] Intercepting: " + ctx.request().uri());

            // Inject Headers
            ctx.request()
                    .putHeader("Authorization", "Bearer " + token)
                    .putHeader("User-Agent", "Vertx-Interceptor-App");

            ctx.next();
        });

        // 5. Wrap the CORE client into the RxJava client
        this.rxWebClient = io.vertx.rxjava3.ext.web.client.WebClient.newInstance(coreClient);
    }

    public Single<JsonObject> getUser(String username) {
        // 6. Use the RxJava client for the actual request
        return rxWebClient
                .getAbs("https://api.github.com/users/" + username)
                .rxSend()
                .map(HttpResponse::bodyAsJsonObject);
    }
}