package com.xudongbase.easyexcel;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.WriteTable;
import com.google.common.collect.Lists;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.excelbean.UserExcelBean;
import com.xudongbase.easyexcel.handler.CustomCellStyleHandler;
import com.xudongbase.easyexcel.model.CellStyleModel;
import com.xudongbase.easyexcel.model.StyleModel;
import com.xudongbase.easyexcel.model.common.BorderModel;
import com.xudongbase.easyexcel.model.common.CellShadingModel;
import com.xudongbase.easyexcel.model.common.FontModel;
import org.apache.poi.ss.usermodel.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@SpringBootTest
public class CellStyleTest {
    /**
     * 测试设置自定义单元格样式（支持字体样式、底纹信息、边框样式、对齐方式、自动换行、旋转文字、竖向文字、数据格式、自动收缩）
     */
    @Test
    public void testCellStyle() {
        try {
            File file = new File("D:/easyexcel/testCellStyle.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头17777777777", "表头2", "表头3", "表头4444"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{11.111, 11.111, "11.111", "表头4444444444444444"})));
            //导出文件
            List<CellStyleModel> cellStyleList = new ArrayList<>();
            //设置单元格字体（黑体）,单元格大小 18号,字体颜色红色,加粗,斜体，下划线,上标,删除线
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 2, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontModel("黑体", 18D, IndexedColors.RED
                            , true, true, Font.U_SINGLE, Font.SS_SUPER, true))));
            //设置单元格背景颜色
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 1
                    , StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(null, IndexedColors.BLUE, null))));
            //设置单元格底纹
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 3
                    , StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(FillPatternType.THICK_HORZ_BANDS, IndexedColors.RED, IndexedColors.BLUE))));
            //设置单元格边框类型和边框颜色
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 2
                    , StyleModel.createBorderStyleModel(BorderModel.createBorderModel(BorderStyle.DOUBLE, IndexedColors.RED))));
            //设置对齐方式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 3
                    , StyleModel.createAlignmentStyleModel(HorizontalAlignment.RIGHT, VerticalAlignment.TOP)));
            //设置自动换行
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 0
                    , StyleModel.createWrapTextStyleModel(true)));
            //设置旋转角度
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 0
                    , StyleModel.createRotationStyleModel((short) 90)));
            //设置旋转角度
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 0
                    , StyleModel.createRotationStyleModel((short) -90)));
            //设置竖向文字
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 2, 1
                    , StyleModel.createVerticalTextStyleModel()));
            //设置数据格式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 3, 0
                    , StyleModel.createDataFormatStyleModel("00")));
            //设置数据格式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 3, 1
                    , StyleModel.createDataFormatStyleModel("00.00")));
            //设置数据格式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 3, 2
                    , StyleModel.createDataFormatStyleModel("00.00")));
            //设置自动收缩
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 3, 3
                    , StyleModel.createShrinkToFitStyleModel(true)));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomCellStyleHandler(cellStyleList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<UserExcelBean> getUserExcelBeanList() {
        List<UserExcelBean> userExcelBeanList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            UserExcelBean userExcelBean = new UserExcelBean();
            userExcelBean.setUsername("test" + i);
            userExcelBean.setPickname("测试" + i);
            userExcelBeanList.add(userExcelBean);
        }
        return userExcelBeanList;
    }

    /**
     * 测试设置自定义单元格样式（实体类）
     */
    @Test
    public void testCellStyleByBean() {
        try {
            File file = new File("D:/easyexcel/testCellStyleByBean.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<UserExcelBean> userExcelBeanList = getUserExcelBeanList();
            WriteTable writeTable = new WriteTable();
            writeTable.setClazz(UserExcelBean.class);
            //导出文件
            List<CellStyleModel> cellStyleList = new ArrayList<>();
            //设置单元格字体（黑体）,单元格大小 18号,字体颜色红色,加粗,斜体，下划线,上标,删除线
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontModel("黑体", 18D, IndexedColors.RED
                            , true, true, Font.U_SINGLE, Font.SS_SUPER, true))));
            //设置单元格背景颜色
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 1
                    , StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(null, IndexedColors.BLUE, null))));
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 1
                    , StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(null, IndexedColors.BLUE, null))));
            //设置单元格边框类型和边框颜色
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 2
                    , StyleModel.createBorderStyleModel(BorderModel.createBorderModel(BorderStyle.DOUBLE, IndexedColors.RED))));
            //设置对齐方式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 3
                    , StyleModel.createAlignmentStyleModel(HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM)));
            //设置自动换行
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 0, StyleModel.createWrapTextStyleModel(true)));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomCellStyleHandler(cellStyleList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
            excelWriter.write(userExcelBeanList, writeSheet, writeTable);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * 测试设置字体样式，支持设置字体、字体大小、字体颜色、字体加粗、字体斜体、字体下划线、字体上标下标、字体删除线
     */
    @Test
    public void testFontStyle() {
        try {
            File file = new File("D:/easyexcel/testFontStyle.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头17777777777", "表头2", "表头3", "表头4444"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));
            //导出文件
            List<CellStyleModel> cellStyleList = new ArrayList<>();
            //第一种一次性设置字体样式
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 2, 2
                    , StyleModel.createFontStyleModel(FontModel.createFontModel("微软雅黑", 20D, IndexedColors.BLUE
                            , true, true, Font.U_SINGLE, Font.SS_NONE, true))));

            //第二种分别设置字体样式
            //设置单元格字体（黑体）
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontNameFontModel("黑体"))));
            //设置单元格大小 18号
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 1
                    , StyleModel.createFontStyleModel(FontModel.createFontHeightFontModel(18D))));
            //设置单元格字体颜色
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 2
                    , StyleModel.createFontStyleModel(FontModel.createFontColorFontModel(IndexedColors.RED))));
            //设置单元格字体加粗
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 0, 3
                    , StyleModel.createFontStyleModel(FontModel.createFontBoldFontModel(true))));
            //设置单元格字体斜体
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontItalicFontModel(true))));
            //设置单元格字体单下划线
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 1
                    , StyleModel.createFontStyleModel(FontModel.createFontUnderLineFontModel(Font.U_SINGLE))));
            //设置单元格字体双下划线
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 2
                    , StyleModel.createFontStyleModel(FontModel.createFontUnderLineFontModel(Font.U_DOUBLE))));
            //设置单元格字体上标
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 1, 3
                    , StyleModel.createFontStyleModel(FontModel.createFontTypeOffsetFontModel(Font.SS_SUPER))));
            //设置单元格字体下标
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 2, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontTypeOffsetFontModel(Font.SS_SUB))));
            //设置单元格字体删除线
            cellStyleList.add(CellStyleModel.createCellStyleModel("模板", 2, 1
                    , StyleModel.createFontStyleModel(FontModel.createFontStrikeoutFontModel(true))));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomCellStyleHandler(cellStyleList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet("模板").build();
            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 测试设置自定义单元格样式（上万行）
     */
    @Test
    public void testCellStyleMore() {
        try {
            Date startDate = new Date();
            File file = new File("D:/easyexcel/testCellStyleMore.xlsx");
            FileUtil.createNewFile(file);
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            List<CellStyleModel> cellStyleList = new ArrayList<>();
            List<Object> rowList;
            String sheetName = "模板";
            StyleModel styleModel = StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(null, IndexedColors.BLUE, null), false);
            for (int i = 0; i < 2000; i++) {
                rowList = Lists.newLinkedList();
                for (int j = 0; j <= 30; j++) {
                    rowList.add("测试" + i + "-" + j);
                    cellStyleList.add(CellStyleModel.createCellStyleModel(sheetName, i, j, styleModel));
                }
                dataList.add(rowList);
            }
            cellStyleList.add(CellStyleModel.createCellStyleModel(sheetName, 0, 0
                    , StyleModel.createFontStyleModel(FontModel.createFontColorFontModel(IndexedColors.RED))));
            //导出文件
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream)
                    .registerWriteHandler(new CustomCellStyleHandler(cellStyleList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();
            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
            Date endDate = new Date();
            System.out.println("6万单元格样式耗时" + (DateUtil.between(startDate, endDate, DateUnit.MS) * 1.0 / 1000) + "秒");
            //6万单元格样式耗时17.292秒(最初效果）
            //6万单元格样式耗时8.744秒（按sheetName、rowIndex分组效果）
            //6万单元格样式耗时1.313秒（按sheetName、rowIndex分组效果）StyleModel
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
