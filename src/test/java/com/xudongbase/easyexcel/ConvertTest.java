package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.xudongbase.easyexcel.convert.LocalDateConverter;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.convert.LocalDateTimeConverter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ConvertTest {
    @Resource
    private LocalDateConverter localDateConverter;
    @Test
    public void testLocalDateConvert() throws Exception {
        List<List<Object>> sheetDataList = new ArrayList<>();
        List<Object> rowList = new ArrayList<>();
        rowList.add(LocalDate.parse("2021-07-30", DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        sheetDataList.add(rowList);
        File file = new File("D:/easyexcel/testLocalDateConvert.xlsx");
        FileUtil.createNewFile(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                //加载类型转换器
                .registerConverter(localDateConverter).build();
        WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
        excelWriter.write(sheetDataList, writeSheet);
        //千万别忘记finish 会帮忙关闭流
        excelWriter.finish();
    }
    @Test
    public void testLocalDateTimeConvert() throws Exception {
        List<List<Object>> sheetDataList = new ArrayList<>();
        List<Object> rowList = new ArrayList<>();
        rowList.add(LocalDateTime.now());
        sheetDataList.add(rowList);
        File file = new File("D:/easyexcel/testLocalDateTimeConvert.xlsx");
        FileUtil.createNewFile(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                //加载类型转换器
                .registerConverter(new LocalDateTimeConverter()).build();
        WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
        excelWriter.write(sheetDataList, writeSheet);
        //千万别忘记finish 会帮忙关闭流
        excelWriter.finish();
    }
}
