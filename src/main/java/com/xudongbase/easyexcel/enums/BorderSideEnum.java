package com.xudongbase.easyexcel.enums;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

/**
 * 边框方向枚举类
 *
 * @author xudongmaster
 */
@AllArgsConstructor
@Getter
public enum BorderSideEnum {
    /**
     * 上边框
     */
    TOP("setBorderTop", "setTopBorderColor"),
    /**
     * 右边框
     */
    RIGHT("setBorderRight", "setRightBorderColor"),
    /**
     * 下边框
     */
    BOTTOM("setBorderBottom", "setBottomBorderColor"),
    /**
     * 左边框
     */
    LEFT("setBorderLeft", "setLeftBorderColor"),
    ;
    /**
     * 线条类型方法名
     */
    private String borderStyleMethodName;
    /**
     * 线条颜色方法名
     */
    private String borderColorMethodName;
}
