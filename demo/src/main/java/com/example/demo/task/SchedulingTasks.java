package com.example.demo.task;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.config.Messages;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import io.awspring.cloud.sqs.operations.TemplateAcknowledgementMode;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;

/**
 * タスクの実行とスケジューリング
 * 
 */
@Component
public class SchedulingTasks {
    private static final Logger log = LoggerFactory.getLogger(SchedulingTasks.class);

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

    @Autowired
    SqsAsyncClient sqsAsyncClient;

    @Autowired
    Messages msg;

    @Scheduled(fixedDelay = 500, initialDelay = 1000)
    @Async
    public void reportCurrentTime() {
        List<MessageSystemAttributeName> msa = new ArrayList<>();
        msa.add(MessageSystemAttributeName.MESSAGE_DEDUPLICATION_ID);
        msa.add(MessageSystemAttributeName.MESSAGE_GROUP_ID);
        SqsTemplate template = SqsTemplate.builder()
                .sqsAsyncClient(this.sqsAsyncClient)
                .configure(options -> options
                        .acknowledgementMode(TemplateAcknowledgementMode.MANUAL)
                        .defaultMaxNumberOfMessages(1)
                        .messageSystemAttributeNames(msa)
                        .defaultQueue("my-queue.fifo"))
                .build();
        template.send(to -> to.payload(String.format("time:%s", dateFormat.format(new Date())))
                .messageGroupId("aaaaaaaaaaaaaaaaaaa"));
        template.send(String.format("time:%s", dateFormat.format(new Date())));
        log.info(msg.getMessage("MI00001"), dateFormat.format(new Date()));
    }

    @Scheduled(fixedDelay = 1000, initialDelay = 2000)
    @Async
    public void reportCurrentTime2() {
        log.info(msg.getMessage("MI00002"), dateFormat.format(new Date()));
    }

    @Scheduled(fixedDelay = 1000, initialDelay = 3000)
    @Async
    public void reportCurrentTime3() {
        log.info(msg.getMessage("MI00003"), dateFormat.format(new Date()));
    }
}
