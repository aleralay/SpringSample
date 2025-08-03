package com.example.demo.component;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.util.ErrorHandler;

@Component
public class ExceptionHandler implements ErrorHandler {
    @Override
    public void handleError(Throwable t) {
        // 例外処理 (ログ出力、リトライ、別のタスク実行など)
        System.err.println("エラーが発生しました: " + t.getMessage());
    }
}
