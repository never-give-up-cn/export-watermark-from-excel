package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.xudongbase.easyexcel.handler.CustomRowHeightColWidthHandler;
import com.xudongbase.easyexcel.model.RowHeightColWidthModel;
import com.xudongbase.common.util.FileUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class RowHeightColWidthTest {
    /**
     * 测试行高列宽、隐藏行和列
     */
    @Test
    public void testRowHeightColWidth() {
        try {
            File file = new File("D:/easyexcel/testRowHeightColWidth.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头17777777777", "表头2", "表头3", "表头4444"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));

            List<RowHeightColWidthModel> rowHeightColWidthList = new ArrayList<>();
            String sheetName="模板";
            //设置行高
            rowHeightColWidthList.add(RowHeightColWidthModel.createRowHeightModel(sheetName, 0, 20f));
            //隐藏行
            rowHeightColWidthList.add(RowHeightColWidthModel.createHideRowModel(sheetName, 2));
            //设置列宽
            rowHeightColWidthList.add(RowHeightColWidthModel.createColWidthModel(sheetName, 0, 20));
            //隐藏列
            rowHeightColWidthList.add(RowHeightColWidthModel.createHideColModel("模板", 2));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomRowHeightColWidthHandler(rowHeightColWidthList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();
            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
