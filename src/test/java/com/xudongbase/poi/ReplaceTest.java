package com.xudongbase.poi;

import cn.hutool.core.io.resource.ClassPathResource;
import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
public class ReplaceTest {
    @Test
    public void testReplace() {
        try {
            //读文件
            ClassPathResource classPathResource = new ClassPathResource("/doc/excel/replaceTemplate.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(classPathResource.getFile());
            Sheet sheet = workbook.getSheetAt(0);
            File file = new File("D:/easyexcel/testReplace.xlsx");
            FileUtil.createNewFile(file);
            Map<String, Object> replaceMap = new HashMap<>();
            replaceMap.put("test1", "测试1");
            replaceMap.put("test2", "测试2");
            //替换内容
            POIExcelUtil.replaceSheet(replaceMap, workbook, sheet, null);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
