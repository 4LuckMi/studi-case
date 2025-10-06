package com.perpus.management;

import com.perpus.management.config.JPAConfig;
import com.perpus.management.delivery.server;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        server sv = server.serve();
        sv.start();
    }
}
