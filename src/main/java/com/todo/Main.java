package com.todo;

import org.glassfish.jersey.jetty.JettyHttpContainerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.jackson.JacksonFeature;

import java.net.URI;

public class Main {

    public static void main(String[] args) {
        ResourceConfig config = new ResourceConfig()
                .packages("com.todo.resource")  // your resource package
                .register(JacksonFeature.class); // <-- ADD THIS LINE

        URI uri = URI.create("http://localhost:8080/");

        JettyHttpContainerFactory.createServer(uri, config);
        System.out.println("Server started at http://localhost:8080/");
    }
}
