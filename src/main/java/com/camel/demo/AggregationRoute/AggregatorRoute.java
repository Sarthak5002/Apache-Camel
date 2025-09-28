package com.camel.demo.AggregationRoute;

import com.camel.demo.AggregationStrategy.CarOwnerAggregationStrategy;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Component;

@Component
public class AggregatorRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        restConfiguration()
                .component("servlet")
                .contextPath("/api")
                .port(8080)
                .bindingMode(RestBindingMode.auto);

        rest("/aggregatedCar")
                .get()
                .to("direct:aggregate");

        from("direct:aggregate")
                .log("Starting aggregation route")
                .multicast(new CarOwnerAggregationStrategy()).parallelProcessing()
                .to("http://localhost:9090/getAllCars?bridgeEndpoint=true",
                        "http://localhost:9090/getOwner?bridgeEndpoint=true")
                .log("Aggregation complete")
                .end();
    }

    }

