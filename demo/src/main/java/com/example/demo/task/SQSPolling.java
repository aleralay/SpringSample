package com.example.demo.task;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.component.DataConvertSample;

import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.listener.QueueAttributes;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import io.awspring.cloud.sqs.operations.SqsTemplateOptions;
import io.awspring.cloud.sqs.operations.TemplateAcknowledgementMode;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * タスクの実行とスケジューリング
 * 
 */
@Component
public class SQSPolling {
    private static final Logger log = LoggerFactory.getLogger(SQSPolling.class);

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

    @Autowired
    DataConvertSample conv;

    // aws sqs create-queue --queue-name my-queue.fifo --attributes
    // file://attributes.json --endpoint-url http://localhost:9324
    // aws sqs send-message --queue-url http://localhost:9324/queue/my-queue.fifo
    // --message-body "ElasticMQ Test Message" --endpoint-url http://localhost:9324

    // aws sqs delete-queue --queue-url http://localhost:9324/queue/my-queue.fifo

    // @Autowired
    // private QueueMessagingTemplate queueMessagingTemplate;// = new
    // QueueMessagingTemplate(amazonSQSAsync);

    // @Autowired
    // AmazonSQSAsync amazonSQSAsync;

    // public SQSPolling(/*AmazonSQSAsync amazonSQSAsync*/) {
    // this.queueMessagingTemplate = new QueueMessagingTemplate(amazonSQSAsync);
    // }

    // @Scheduled(fixedDelay = 10000, initialDelay = 1000)
    // @Async
    // public void reportCurrentTime() {
    // SqsTemplate template = SqsTemplate.builder()
    // .sqsAsyncClient(SqsAsyncClient.builder().build())
    // .configure(options -> options
    // .acknowledgementMode(TemplateAcknowledgementMode.MANUAL)
    // .defaultQueue("my-queue"))
    // .build();
    // Optional<Message<String>> receivedMessage = template
    // .receive(from -> from.queue("my-queue")
    // // .visibilityTimeout(Duration.ofSeconds(10))
    // // .pollTimeout(Duration.ofSeconds(5))
    // // .additionalHeaders(Map.of("my-custom-header-name",
    // "my-custom-header-value"))
    // ,
    // String.class);
    // log.info("SQS Polling 001 {},{}", dateFormat.format(new Date()),
    // receivedMessage.get().getPayload());
    // }

    // https://docs.awspring.io/spring-cloud-aws/docs/3.4.0/reference/html/index.html#sample-listener-application
    @SqsListener("my-queue.fifo")
    public void listen(String message,QueueAttributes attrs) {
        log.info("{}",attrs.getQueueAttributes());
        // 最もシンプルなリスナーを使った実装
        log.info(conv.convert(message));
        // System.out.println(a);
    }

}
