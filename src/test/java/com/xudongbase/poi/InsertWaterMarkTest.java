package com.xudongbase.poi;

import com.xudongbase.common.poi.util.POICommonUtil;
import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class InsertWaterMarkTest {
    /**
     * 测试插入水印
     */
    @Test
    public void testInsertWaterMark() {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet();
            File file = new File("D:/poi/testInsertWaterMark.xlsx");
            FileUtil.createNewFile(file);
            //生成水印
            byte[] waterMarkBytes = POICommonUtil.createWaterMark("旭东怪YYDS", 200, 150, new Color(255, 0, 0, 100)
                   );
            //插入水印
            POIExcelUtil.insertWaterRemark(sheet, waterMarkBytes);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
