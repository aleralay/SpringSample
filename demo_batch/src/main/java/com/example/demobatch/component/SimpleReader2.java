package com.example.demobatch.component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.batch.item.ItemReader;
import org.springframework.stereotype.Component;

@Component
public class SimpleReader2 implements ItemReader<String> {

    private List<String> dataList = new ArrayList<>(Arrays.asList("Data04", "Data05", "Data06"));

    @Override
    public String read() {
        if (!dataList.isEmpty()) {
            String s = dataList.remove(0);
            System.out.println("Read : " + s);
            return s;
        }
        return null;
    }

}