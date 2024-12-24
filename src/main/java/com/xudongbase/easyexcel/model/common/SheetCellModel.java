package com.xudongbase.easyexcel.model.common;

import com.xudongbase.easyexcel.model.builder.CellModelBuilder;
import lombok.Getter;

/**
 * 单元格信息
 *
 * @author xudongmaster
 */
@Getter
public class SheetCellModel extends SheetModel {
    /**
     * 列索引
     */
     protected int colIndex;
    /**
     * 行索引
     */
     protected int rowIndex;

    public SheetCellModel(CellModelBuilder cellModelBuilder) {
        super(cellModelBuilder);
        this.rowIndex = cellModelBuilder.getRowIndex();
        this.colIndex = cellModelBuilder.getColIndex();
    }
    protected SheetCellModel(){
    }
}
