package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.handler.CustomFreezeRowColHandler;
import com.xudongbase.easyexcel.model.FreezeRowColModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class FreezeRowColTest {
    /**
     * 测试冻结行和列
     */
    @Test
    public void testFreezeRowCol() {
        try {
            File file = new File("D:/easyexcel/testFreezeRowCol.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头1", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));

            List<FreezeRowColModel> freezeList = new ArrayList<>();
            //导出文件
            String fileName = new String("文件名称.xls".getBytes(), "UTF-8");
            String sheet1Name = "模板";
            String sheet2Name = "模板2";
            String sheet3Name = "模板3";
            freezeList.add(FreezeRowColModel.createFreezeRowColModel(sheet1Name, 1, 2));
            freezeList.add(FreezeRowColModel.createFreezeRowColModel(sheet1Name, 1, 2,0,0));
            freezeList.add(FreezeRowColModel.createFreezeRowModel(sheet2Name, 1));
            freezeList.add(FreezeRowColModel.createFreezeColModel(sheet3Name, 1));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream).registerWriteHandler(new CustomFreezeRowColHandler(freezeList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheet1Name).build();
            excelWriter.write(dataList, writeSheet);
            WriteSheet writeSheet2 = EasyExcel.writerSheet(sheet2Name).build();
            excelWriter.write(dataList, writeSheet2);
            WriteSheet writeSheet3 = EasyExcel.writerSheet(sheet3Name).build();
            excelWriter.write(dataList, writeSheet3);
            // 千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
