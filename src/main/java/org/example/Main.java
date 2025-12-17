package org.example;

import reactor.netty.http.client.HttpClient;

public class Main {
	static void main() {
		System.out.println(
				HttpClient.create()
						.get()
						.uri("https://projectreactor.io")
						.responseContent()
						.aggregate()
						.asString()
						.block());
	}
}
