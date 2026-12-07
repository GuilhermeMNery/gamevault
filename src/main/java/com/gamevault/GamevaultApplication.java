package com.gamevault;

import com.gamevault.model.Game;
import com.gamevault.services.JsonWorker;
import com.gamevault.services.RequestApi;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

@SpringBootApplication
public class GamevaultApplication implements CommandLineRunner {
	private final RequestApi requestApi;
	private final ObjectMapper objectMapper;
    // final JsonDessializer jsonDessializer;

	public GamevaultApplication(RequestApi requestApi,  ObjectMapper objectMapper) {
		this.requestApi = requestApi;
       // this.jsonDessializer = jsonDessializer;
        this.objectMapper = objectMapper;
    }
	public static void main(String[] args) {
		SpringApplication.run(GamevaultApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var jsonWorker = new JsonWorker(objectMapper);
		var object = jsonWorker.fromJson(requestApi.requestData("hollow+knight"));
		var gameTest = new Game(object);
	}
}
