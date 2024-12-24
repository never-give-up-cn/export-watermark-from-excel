package com.xudongbase.easyexcel.model.builder;

import com.xudongbase.easyexcel.model.common.SheetModel;
import lombok.Getter;

/**
 * sheet页信息构建器
 *
 * @author xudongmaster
 **/
@Getter
public abstract class  SheetModelBuilder {
    /**
     * sheet名称
     */
    protected final String sheetName;
    protected SheetModelBuilder(String sheetName) {
        this.sheetName = sheetName;
    }

    /**
     * 具体构建方法
     * @return
     */
    abstract protected SheetModel build() ;
}
