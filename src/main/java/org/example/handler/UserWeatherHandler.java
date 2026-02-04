package org.example.handler;

import io.reactivex.rxjava3.core.Single;
import io.vertx.core.json.JsonObject;
import io.vertx.rxjava3.ext.web.RoutingContext;
import org.example.client.GithubClient;
import org.example.client.WeatherClient;

public class UserWeatherHandler {
    private final GithubClient githubClient;
    private final WeatherClient weatherClient;

    public UserWeatherHandler(GithubClient githubClient, WeatherClient weatherClient) {
        this.githubClient = githubClient;
        this.weatherClient = weatherClient;
    }

    public void handle(RoutingContext ctx) {
        String username = ctx.pathParam("username");

        // 1. Call GitHub
        githubClient.getUser(username)
                .flatMap(userJson -> {
                    String location = userJson.getString("location");
                    if (location == null) {
                        return Single.error(new RuntimeException("User " + username + " has no location on GitHub"));
                    }
                    // 2. Call Weather using location from Step 1
                    return weatherClient.getWeather(location)
                            .map(weatherJson -> new JsonObject()
                                    .put("user", username)
                                    .put("location", location)
                                    .put("weather_data", weatherJson)
                            );
                })
                .subscribe(
                        resultJson -> {
                            // Success Response
                            ctx.response()
                                    .putHeader("content-type", "application/json")
                                    .end(resultJson.encodePrettily());
                        },
                        error -> {
                            // Forward to Global Error Handler
                            ctx.fail(500, error);
                        }
                );
    }
}