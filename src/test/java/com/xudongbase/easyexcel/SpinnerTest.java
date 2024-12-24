package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.handler.CustomSpinnerHandler;
import com.xudongbase.easyexcel.model.SpinnerModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class SpinnerTest {
    /**
     * 测试绑定下拉框
     */
    @Test
    public void testSpinner() {
        try {
            File file = new File("D:/easyexcel/testSpinner.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头1", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));
            List<SpinnerModel> spinnerList = new ArrayList<>();
            //下拉框数据
            String[] spinnerData2 = new String[]{"是", "否"};
            int dataCount = 128;
            String[] spinnerData = new String[dataCount];
            for (int i = 0; i < dataCount; i++) {
                spinnerData[i] = i + "页";
            }
            String sheetName = "模板";
            spinnerList.add(SpinnerModel.createSpinnerModel(sheetName, 1, 1, spinnerData2));
            spinnerList.add(SpinnerModel.createSpinnerModel(sheetName, 3, 2, spinnerData));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomSpinnerHandler(spinnerList))
                    .build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();

            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
