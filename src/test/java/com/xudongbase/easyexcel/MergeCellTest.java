package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.google.common.collect.Lists;
import com.xudongbase.easyexcel.handler.CustomCellStyleHandler;
import com.xudongbase.easyexcel.handler.CustomMergeCellHandler;
import com.xudongbase.easyexcel.model.CellStyleModel;
import com.xudongbase.easyexcel.model.MergeCellModel;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.model.StyleModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class MergeCellTest {
    /**
     * 测试合并单元格
     */
    @Test
    public void testMergeCell() {
        try {
            File file = new File("D:/easyexcel/testMergeCell.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(Lists.newArrayList("表头11", "表头2", "表头3", "表头4"));
            dataList.add(Lists.newArrayList("表头1", "表头2", "表头3", "表头4"));
            dataList.add(Lists.newArrayList("表头31", "表头2", "表头3", "表头4"));

            //生成合并单元格信息
            List<MergeCellModel> mergeCellList = new ArrayList<>();
            String sheetName = "模板";
            mergeCellList.add(MergeCellModel.createMergeCellModel(sheetName, 0, 1, 0, 1));
            mergeCellList.add(MergeCellModel.createMergeColumnCellModel(sheetName, 0, 2, 3));
            mergeCellList.add(MergeCellModel.createMergeRowCellModel(sheetName, 1, 2, 2));

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream).registerWriteHandler(new CustomMergeCellHandler(mergeCellList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
            excelWriter.write(dataList, writeSheet);
            // 千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 测试合并单元格和自动换行
     */
    @Test
    public void testMergeCellAndWrapText() {
        try {
            File file = new File("D:/easyexcel/testMergeCellAndWrapText.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = Lists.newLinkedList();
            dataList.add(Lists.newArrayList("巡检计划名称\nhgghghghg"));
            dataList.add(Lists.newArrayList(""));
            //生成合并单元格信息
            List<MergeCellModel> mergeCellList = Lists.newLinkedList();
            String sheetName = "模板";
            mergeCellList.add(MergeCellModel.createMergeCellModel(sheetName, 0, 1, 0, 7));
            List<CellStyleModel> cellStyleListList = Lists.newLinkedList();
            cellStyleListList.add(CellStyleModel.createCellStyleModel(sheetName, 0, 0, StyleModel.createWrapTextStyleModel(true)));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomMergeCellHandler(mergeCellList))
                    .registerWriteHandler(new CustomCellStyleHandler(cellStyleListList))
                    .build();
            WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
            excelWriter.write(dataList, writeSheet);
            // 千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
