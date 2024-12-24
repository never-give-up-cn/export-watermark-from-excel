package com.xudongbase.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.google.common.collect.Maps;
import com.xudongbase.common.util.FileUtil;
import com.xudongbase.easyexcel.handler.CustomCellStyleHandler;
import com.xudongbase.easyexcel.handler.CustomCommentWriteHandler;
import com.xudongbase.easyexcel.model.CellStyleModel;
import com.xudongbase.easyexcel.model.CommentModel;
import com.xudongbase.easyexcel.model.StyleModel;
import com.xudongbase.easyexcel.model.common.CellShadingModel;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@SpringBootTest
public class TemplateTest {
    /**
     * 测试(测试代码，暂未实现)
     */
    @Test
    public void test() {
        try {
            File templateFile = new File("D:/easyexcel/template.xlsx");
            String writeFileName = "D:/easyexcel/testTemplate.xlsx";
            //生成表格数据
            Map<String, String> map = Maps.newHashMap();
            map.put("templateValue1", "xudong");
            map.put("templateValue2", "master");
            //生成表格数据
            List<List<Object>> dataList = new ArrayList<>();
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头11", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头1", "表头2", "表头3", "表头4"})));
            dataList.add(new ArrayList<>(Arrays.asList(new Object[]{"表头31", "表头2", "表头3", "表头4"})));
            //导出文件
            String sheetName = "模板";
            List<CellStyleModel> styleModelList = new ArrayList<>();
            styleModelList.add(CellStyleModel.createCellStyleModel("模板", 0, 1
                    , StyleModel.createCellShadingStyleModel(CellShadingModel.createCellShadingModel(null, IndexedColors.BLUE, null))));
            ExcelWriter excelWriter = EasyExcel.write(writeFileName)
                    .withTemplate(templateFile).registerWriteHandler(new CustomCellStyleHandler(styleModelList)).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();
//            excelWriter.fill(map, writeSheet);
            excelWriter.write(dataList, writeSheet);
            //千万别忘记finish 会帮忙关闭流
            excelWriter.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
