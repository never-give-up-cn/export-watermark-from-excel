package com.xudongbase.easyexcel.model.common;

import lombok.Getter;

/**
 * sheet页范围信息
 *
 * @author xudongmaster
 */
@Getter
public class SheetRangeModel extends SheetModel {
    /**
     * 开始行号
     */
    protected int startRowIndex;
    /**
     * 开始列号
     */
    protected int startColumnIndex;
    /**
     * 结束行号
     */
    protected int endRowIndex;
    /**
     * 结束列号
     */
    protected int endColumnIndex;
}
