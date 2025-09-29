package com.simulation.credits.loan.http;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;

@AllArgsConstructor
@Component
public class SnsImpl {
/**
    private final SnsClient snsClient;
    private final String snsTopicArn = "arn:aws:sns:us-east-2:718881315036:notification-loan";

    public Boolean sendMessage(String msg){
        try{
            PublishRequest request = PublishRequest.builder()
                    .topicArn(snsTopicArn)
                    .message(msg)
                    .build();
            snsClient.publish(request);
            return true;
        } catch (Exception e) {
            return false;
        }

    }
*/
}
