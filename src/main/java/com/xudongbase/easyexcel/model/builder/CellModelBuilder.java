package com.xudongbase.easyexcel.model.builder;

import com.xudongbase.easyexcel.model.common.SheetModel;
import lombok.Getter;

/**
 * 单元格信息构建器
 *
 * @author xudongmaster
 **/
@Getter
public abstract class CellModelBuilder extends SheetModelBuilder {
    /**
     * 列索引
     */
    protected final int colIndex;
    /**
     * 行索引
     */
    protected final int rowIndex;

    protected CellModelBuilder(String sheetName, int rowIndex, int colIndex) {
        super(sheetName);
        this.rowIndex = rowIndex;
        this.colIndex = colIndex;
    }
    /**
     * 具体构建方法
     * @return 单元格信息
     */
    @Override
    abstract protected SheetModel build() ;
}
