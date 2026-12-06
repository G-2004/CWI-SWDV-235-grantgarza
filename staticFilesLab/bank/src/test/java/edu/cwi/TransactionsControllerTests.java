
package edu.cwi;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import org.junit.jupiter.api.Test;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.*;

class TransactionsControllerTests {

    Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            path("/transactions", () -> {
                crud("/{id}", new TransactionsController());
            });
        });
    });

    @Test
    void get_all_returns_405() {
        JavalinTest.test(app, (server, client) -> {

            var response = client.get("/transactions");

            assertEquals(405, response.code());
        });
    }

    @Test
    void get_one_returns_405() {
        JavalinTest.test(app, (server, client) -> {

            var response = client.get("/transactions/1");

            assertEquals(405, response.code());
        });
    }

}
