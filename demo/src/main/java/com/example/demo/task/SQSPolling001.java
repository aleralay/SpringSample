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
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import io.awspring.cloud.sqs.operations.SqsTemplateOptions;
import io.awspring.cloud.sqs.operations.TemplateAcknowledgementMode;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * タスクの実行とスケジューリング
 * 
 */
@Component
public class SQSPolling001 {
    private static final Logger log = LoggerFactory.getLogger(SQSPolling001.class);

    // https://docs.awspring.io/spring-cloud-aws/docs/3.4.0/reference/html/index.html#sample-listener-application
    // @SqsListener("my-queue.fifo")
    @SqsListener("my-queue.fifo")
    public void listen(String message) {
        // 最もシンプルなリスナーを使った実装
        log.info(message);
    }

}
