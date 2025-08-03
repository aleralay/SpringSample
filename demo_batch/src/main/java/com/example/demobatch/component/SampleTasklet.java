package com.example.demobatch.component;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Deprecated
@Component
public class SampleTasklet implements Tasklet {
    // TaskletモデルではTaskletインターフェイスを実装したクラスを作成する

    @Override
    public RepeatStatus execute(StepContribution contribution,
            ChunkContext chunkContext) throws Exception {
        // Taskletインターフェイスに定義されているexecuteメソッドを実装する
        contribution.setExitStatus(ExitStatus.FAILED);

        // Stepの『処理結果ステータス』を設定する
        return RepeatStatus.FINISHED;
        // Taskletの『繰り返し要否ステータス』を返却する
    }
}
