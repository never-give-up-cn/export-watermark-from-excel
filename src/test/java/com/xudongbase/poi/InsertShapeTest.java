package com.xudongbase.poi;

import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class InsertShapeTest {
    /**
     * 测试插入线条
     */
    @Test
    public void testInsertLine(){
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet();
            File file = new File("D:/easyexcel/testInsertLine.xlsx");
            FileUtil.createNewFile(file);
            //插入线条
            POIExcelUtil.insertLine(workbook,sheet,1,2,0,4);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
