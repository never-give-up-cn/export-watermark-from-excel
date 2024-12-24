package com.xudongbase.poi;

import com.xudongbase.common.poi.util.POIWordUtil;
import com.xudongbase.common.util.FileUtil;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.FileOutputStream;

@SpringBootTest
public class SetCellTextTest {
    /**
     * 测试设置单元格内容（保留样式）
     */
    @Test
    public void testSetCellText(){
        try {
            //读文件
            ClassPathResource cpr = new ClassPathResource("/doc/word/setCellTextTemplate.docx");
            XWPFDocument document = new XWPFDocument(cpr.getInputStream());
            POIWordUtil.setCellText(document.getTableArray(0).getRow(1).getCell(0), "123班");
            File file = new File("D:/easyexcel/testSetCellText.docx");
            FileUtil.createNewFile(file);
            document.write(new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
