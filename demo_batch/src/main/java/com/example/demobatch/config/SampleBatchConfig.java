package com.example.demobatch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// import org.springframework.scheduling.config.Task;
import org.springframework.transaction.PlatformTransactionManager;
import com.example.demobatch.component.SimpleLitener;
import com.example.demobatch.component.SimpleProcessor;
import com.example.demobatch.component.SimpleReader;
import com.example.demobatch.component.SimpleReader2;
import com.example.demobatch.component.SimpleWriter;
import com.example.demobatch.component.Task;


@Configuration
public class SampleBatchConfig {
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private PlatformTransactionManager transactionManager;
    @Autowired
    private SimpleReader reader;
    @Autowired
    private SimpleReader2 reader2;
    @Autowired
    private SimpleProcessor processor;
    @Autowired
    private SimpleWriter writer;
    @Autowired
    private SimpleLitener listener;

    @Bean
    Job sampleJob(Step step1, Step step2, Step taskStep) {
        return new JobBuilder("sampleJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .flow(taskStep)
                .next(step1)
                .next(step2)
                .end()
                .build();
    }

    @Bean
    Step taskStep(Task tasklet) {
        return new StepBuilder("taskStep", jobRepository)
                .tasklet(tasklet, transactionManager)
                .build();
    }

    @Bean
    Step step1() {
        return new StepBuilder("step1", jobRepository)
                .<String, String>chunk(1, transactionManager)
                .listener(listener)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    Step step2() {
        return new StepBuilder("step2", jobRepository)
                .<String, String>chunk(1, transactionManager)
                .listener(listener)
                .reader(reader2)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
