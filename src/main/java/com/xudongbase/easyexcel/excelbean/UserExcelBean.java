package com.xudongbase.easyexcel.excelbean;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 用户导出Bean类
 */
@Data
public class UserExcelBean {
    @ExcelProperty("用户名")
    private String username;
    @ExcelProperty("用户昵称")
    private String pickname;
}
