package com.xudongbase.poi;

import cn.hutool.core.io.resource.ClassPathResource;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class ShiftRowTest {
    /**
     * 测试移动行
     */
    @Test
    public void testShiftRow() {
        try {
            //读文件
            ClassPathResource classPathResource = new ClassPathResource("/doc/excel/copyRowTemplate.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(classPathResource.getFile());
            Sheet sheet = workbook.getSheetAt(0);
            File file = new File("D:/easyexcel/testShiftRow.xlsx");
            FileUtil.createNewFile(file);
            int startRow = 20;
            if (startRow <= sheet.getLastRowNum()) {
                sheet.shiftRows(startRow, sheet.getLastRowNum(), 1, true, false);
            }
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
