package com.example.demobatch.component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.batch.item.ItemReader;
import org.springframework.stereotype.Component;

@Component
public class SimpleReader implements ItemReader<String> {

    // 流すデータ
    private List<String> dataList = new ArrayList<>(Arrays.asList("Data01", "Data02", "Data03"));

    @Override
    public String read() {
        // nullが返ったら読み込みが終了する
        if (!dataList.isEmpty()) {
            String s = dataList.remove(0);
            System.out.println("Read : " + s);
            return s;
        }
        return null;
    }
}
