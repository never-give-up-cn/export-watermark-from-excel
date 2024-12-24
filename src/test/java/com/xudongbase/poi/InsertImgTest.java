package com.xudongbase.poi;

import cn.hutool.http.HttpUtil;
import com.xudongbase.common.poi.util.POIExcelUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class InsertImgTest {
    /**
     * 测试插入网络图片
     */
    @Test
    public void testInsertUrlImg() {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet();
            File file = new File("D:/poi/testInsertUrlImg.xlsx");
            FileUtil.createNewFile(file);
            String imgUrl = "https://profile.csdnimg.cn/9/5/B/1_qq_38974638";
            //插入图片
            POIExcelUtil.insertUrlImg(workbook, sheet, imgUrl, 0, 3, 0, 1);
            byte[] bytes = HttpUtil.downloadBytes(imgUrl);
            POIExcelUtil.insertImg(workbook, sheet, bytes, 4, 6, 0, 1, Workbook.PICTURE_TYPE_PNG);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 测试插入本地图片
     */
    @Test
    public void testInsertFileImg() {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet();
            File file = new File("D:/easyexcel/testInsertFileImg.xlsx");
            FileUtil.createNewFile(file);
            String imgUrl = "C:\\Users\\22185\\Desktop\\875dc98183344af3843c7ac619154c6f_qq_38974638.jpg";
            //插入图片
            POIExcelUtil.insertFileImg(workbook, sheet, imgUrl, 0, 3, 0, 1);
            workbook.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
