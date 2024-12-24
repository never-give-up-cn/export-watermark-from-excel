package com.xudongbase.poi;

import cn.hutool.core.io.resource.ClassPathResource;
import com.xudongbase.common.poi.constant.POIExcelConstant;
import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class SpinnerTest {
    /**
     * 测试下拉框
    */
    @Test
    public void testSpinner(){
        try {
            //读文件
            XSSFWorkbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet();
            File file = new File("D:/poi/testSpinner.xlsx");
            FileUtil.createNewFile(file);
            String[] spinnerData1 = new String[]{"是", "否"};
            int dataCount = 128;
            String[] spinnerData2 = new String[dataCount];
            for (int i = 0; i < dataCount; i++) {
                spinnerData2[i] = i + "页";
            }
            POIExcelUtil.setSpinnerData(workbook,sheet,1, POIExcelConstant.ROW_INDEX_MAX,1,1,spinnerData1);
            POIExcelUtil.setSpinnerData(workbook,sheet,1, POIExcelConstant.ROW_INDEX_MAX,2,2,spinnerData2);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
