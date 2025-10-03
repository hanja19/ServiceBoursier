package com.miagem2.bourse.serviceboursier;

import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ReceiverTitre {


    //@RabbitListener(queues = "${nomfile}")
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(value = "${nomfile}"),
                    exchange = @Exchange(
                            value = "trucdirect",type = ExchangeTypes.DIRECT, durable = "true"),
                    key = "ze.key")
                    )
    public void onMessage(String message) {
        System.out.println(message);
    }
}
