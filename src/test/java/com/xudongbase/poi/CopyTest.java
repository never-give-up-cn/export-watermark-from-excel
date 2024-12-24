package com.xudongbase.poi;

import cn.hutool.core.io.resource.ClassPathResource;
import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.poi.util.POIWordUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class CopyTest {
    /**
     * 测试复制Excel行（样式、合并单元格、形状）
     */
    @Test
    public void testCopyRowExcel() {
        try {
            //读文件
            ClassPathResource classPathResource = new ClassPathResource("/doc/excel/copyRowTemplate.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(classPathResource.getFile());
            Sheet sheet = workbook.getSheetAt(0);
            File file = new File("D:/easyexcel/testCopyRowExcel.xlsx");
            FileUtil.createNewFile(file);
            //复制前两行
            POIExcelUtil.copyRow(workbook, sheet, 0, 6, 2, true, null);
            //复制第四行
            POIExcelUtil.copyRow(workbook, sheet, 3, 4, 1, true, null);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 测试行合并
     */
    @Test
    public void testCopyRowWord() {
        try {
            //读文件
            org.springframework.core.io.ClassPathResource cpr = new org.springframework.core.io.ClassPathResource("/doc/word/setCellTextTemplate.docx");
            XWPFDocument document = new XWPFDocument(cpr.getInputStream());
            XWPFTable table = document.getTableArray(0);
            XWPFTableRow twoRow = table.getRow(1);
            POIWordUtil.setCellText(twoRow.getCell(0), "第二行");
            //创建第三行
            XWPFTableRow threeRow = table.insertNewTableRow(2);
            //将第二行复制到第三行
            POIWordUtil.createCellsAndCopyStyles(threeRow, twoRow);
            POIWordUtil.setCellText(threeRow.getCell(0), "第三行");
            File file = new File("D:/easyexcel/testCopyRowWord.docx");
            FileUtil.createNewFile(file);
            document.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
