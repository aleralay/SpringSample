package com.example.demobatch.component;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class SimpleProcessor implements ItemProcessor<String, String> {

    // readしたデータが流れてくる
    @Override
    public String process(String item) {
        item = "processed - " + item;
        return item;
    }

}
