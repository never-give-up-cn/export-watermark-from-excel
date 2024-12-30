package com.xudongbase.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.xudongbase.common.model.Result;
import com.xudongbase.common.poi.util.POICommonUtil;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.component.Loggable;
import com.xudongbase.easyexcel.handler.CustomWaterMarkHandler;
import com.xudongbase.easyexcel.model.WaterMarkModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
import java.util.List;

@RestController
@Slf4j
public class TestController {
    @GetMapping("/test")
    public Result test() {
//        create("xudongmaster");
        int i = 1 / 100;
        return Result.success("操作成功");
    }

    private Map<String, Integer> create(String str) {
        Map<String, Integer> map = new HashMap<>();
        map.put(str, 1);
        return map;
    }

    @GetMapping("test2")
    @Loggable(level = "INFO", name = "test2")
    public String test2() throws Exception {
        log.info("开始生成表格");
        File file = new File("/var/www/html/test.xlsx");
        FileUtil.createNewFile(file);
        //生成表格数据
        List<List<Object>> dataList = new ArrayList<>();
        dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
        dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头1", "表头2", "表头3", "表头4"})));
        dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));
        //导出文件
        String sheetName = "模板";
        List<WaterMarkModel> waterMarkList = new ArrayList<>();
        //水印数据
        byte[] waterMarkBytes = POICommonUtil.createWaterMark("旭东怪YYDS", 200, 150, new Color(255, 0, 0, 100)
        );
        waterMarkList.add(WaterMarkModel.createWaterMarkModel(sheetName, waterMarkBytes));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                .inMemory(Boolean.TRUE).registerWriteHandler(new CustomWaterMarkHandler(waterMarkList)).build();
        WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();
        excelWriter.write(dataList, writeSheet);
        //千万别忘记finish 会帮忙关闭流
        excelWriter.finish();
        return "rtest";
    }
}
