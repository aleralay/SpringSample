package com.example.demobatch.component;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.AfterStep;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.stereotype.Component;

// インターセプトアノテーションの使用メモ
@Component
public class SimpleLitener {

	@BeforeStep
	public void beforeStep(StepExecution stepExecution) {
		System.out.println("BeforeStep : " + stepExecution.getStepName());
	}

	@AfterStep
	public void afterStep(StepExecution stepExecution) {
		System.out.println("AfterStep : " + stepExecution.getStepName());
	}

}