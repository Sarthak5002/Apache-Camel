package com.camel.demo.AggregationStrategy;

import com.camel.demo.Model.Car;
import com.camel.demo.Model.CarWithOwner;
import com.camel.demo.Model.Owner;
import org.apache.camel.AggregationStrategy;
import org.apache.camel.Exchange;

public class CarOwnerAggregationStrategy implements AggregationStrategy {

    @Override
    public Exchange aggregate(Exchange oldExchange, Exchange newExchange) {
        if (oldExchange == null) return newExchange;

        Car[] cars = oldExchange.getIn().getBody(Car[].class);
        Owner[] owners = newExchange.getIn().getBody(Owner[].class);

        CarWithOwner combined = new CarWithOwner();
        combined.car = cars[0];
        combined.owner = owners[0];

        oldExchange.getIn().setBody(combined);
        return oldExchange;
    }
}

