package org.example;

import io.reactivex.rxjava3.core.Completable;
import io.vertx.rxjava3.core.AbstractVerticle;
import io.vertx.rxjava3.ext.web.Router;
import org.example.client.GithubClient;
import org.example.client.WeatherClient;
import org.example.config.AppConfig;
import org.example.exception.GlobalErrorHandler;
import org.example.handler.UserWeatherHandler;

public class MainVerticle extends AbstractVerticle {

    @Override
    public Completable rxStart() {
        GithubClient github = new GithubClient(vertx);
        WeatherClient weather = new WeatherClient(vertx);

        UserWeatherHandler businessLogic = new UserWeatherHandler(github, weather);

        Router router = Router.router(vertx);

        // Route: GET /api/combined/:username
        router.get("/api/combined/:username").handler(businessLogic::handle);

        // 4. Attach Global Error Handler
        router.route().failureHandler(new GlobalErrorHandler());


        return vertx.createHttpServer()
                .requestHandler(router)
                .rxListen(AppConfig.HTTP_PORT)
                .doOnSuccess(server -> System.out.println("🚀 Server started on port " + server.actualPort()))
                .doOnError(err -> System.err.println("❌ Failed to start server: " + err.getMessage()))
                .ignoreElement();
    }
}