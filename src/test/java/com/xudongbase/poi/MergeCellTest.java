package com.xudongbase.poi;

import cn.hutool.core.collection.CollUtil;
import com.xudongbase.common.poi.util.POIWordUtil;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.common.util.ScopeUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootTest
public class MergeCellTest {
    /**
     * 测试合并单元格
     */
    @Test
    public void testMergeCell() {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet();
            File file = new File("D:/easyexcel/testMergeCell.xlsx");
            FileUtil.createNewFile(file);
            CellRangeAddress cellRangeAddress = new CellRangeAddress(0, 2, 0, 2);
            sheet.addMergedRegionUnsafe(cellRangeAddress);
            int startRowIndex = 0;
            int endRowIndex = 1;
            int startColIndex = 0;
            int endColIndex = 1;
            List<CellRangeAddress> cellRangeAddressList = sheet.getMergedRegions();
            List<CellRangeAddress> haveCellRangeAddressList = CollUtil.isNotEmpty(cellRangeAddressList) ? cellRangeAddressList.stream().filter(x ->
                    ScopeUtil.isIntersection(x.getFirstColumn(), x.getLastColumn(), startColIndex, endColIndex)
                            && ScopeUtil.isIntersection(x.getFirstRow(), x.getLastRow(), startRowIndex, endRowIndex)).collect(Collectors.toList()) : new ArrayList<>();
            if (CollUtil.isEmpty(haveCellRangeAddressList)) {
                sheet.addMergedRegion(new CellRangeAddress(startRowIndex, endRowIndex, startColIndex, endColIndex));
            }
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 测试行合并
     */
    @Test
    public void testRowMerge() {
        try {
            //读文件
            ClassPathResource cpr = new ClassPathResource("/doc/word/setCellTextTemplate.docx");
            XWPFDocument document = new XWPFDocument(cpr.getInputStream());
            POIWordUtil.rowMerge(document.getTableArray(0), 0, 1, 0);
            File file = new File("D:/easyexcel/testRowMerge.docx");
            FileUtil.createNewFile(file);
            document.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
