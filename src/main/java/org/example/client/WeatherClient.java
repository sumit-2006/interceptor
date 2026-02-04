package org.example.client;

import io.reactivex.rxjava3.core.Single;
import io.vertx.core.json.JsonObject;
import io.vertx.rxjava3.core.Vertx;
import io.vertx.rxjava3.ext.web.client.HttpResponse;
import io.vertx.rxjava3.ext.web.client.WebClient;

public class WeatherClient {

    // We store the RxJava client to use for requests
    private final WebClient rxWebClient;

    public WeatherClient(Vertx vertx, String apiKey) {
        // 1. Get the Core Vert.x instance
        io.vertx.core.Vertx coreVertx = vertx.getDelegate();

        // 2. Create the CORE client explicitly (This version has addInterceptor)
        io.vertx.ext.web.client.WebClient coreClient = io.vertx.ext.web.client.WebClient.create(coreVertx);

        // 3. Add the Interceptor to the CORE client
        coreClient.addInterceptor(ctx -> {
            System.out.println(">> [Weather] Intercepting request to: " + ctx.request().uri());
            // Inject the API Key query param
            ctx.request().addQueryParam("appid", apiKey);
            ctx.next();
        });

        // 4. Wrap the Core client into the RxJava client
        this.rxWebClient = WebClient.newInstance(coreClient);
    }

    public Single<JsonObject> getWeather(String city) {
        // Use the Rx client for the actual call
        return rxWebClient
                .getAbs("https://api.openweathermap.org/data/2.5/weather")
                .addQueryParam("q", city)
                .rxSend()
                .map(HttpResponse::bodyAsJsonObject);
    }
}