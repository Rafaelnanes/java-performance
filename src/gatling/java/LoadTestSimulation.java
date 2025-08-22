import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static io.gatling.javaapi.core.CoreDsl.bodyString;
import static io.gatling.javaapi.core.CoreDsl.global;
import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class LoadTestSimulation extends Simulation {

  HttpProtocolBuilder httpProtocol = http
      .baseUrl("http://localhost:8080")
      .acceptHeader("application/json")
      .userAgentHeader("Gatling Load Test");

  ScenarioBuilder scn = scenario("Load Test Scenario")
      .exec(
          http("GET Request")
              .get("/")
              .check(status().is(200).saveAs("currentStatus"))
              .check(bodyString().saveAs("currentBody"))
      );
  //.pause(1) // Pausa de 1 segundo entre requests (opcional)

  {
    setUp(
        scn.injectOpen(atOnceUsers(100))
    )
        .protocols(httpProtocol)
        .assertions(
            global().responseTime().max().lt(150),
            global().failedRequests().percent().lt(10.0)
        );
  }
}