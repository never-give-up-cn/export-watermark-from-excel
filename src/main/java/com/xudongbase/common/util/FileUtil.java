package com.xudongbase.common.util;

import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;

/**
 * 文件工具类
 *
 * @author xudongmaster
 */
@Slf4j
public class FileUtil {
    /**
     * 生成新文件
     *
     * @param file 文件
     * @throws IOException 异常
     */
    public static void createNewFile(File file) throws IOException {
        //文件不存在
        if (!file.exists()) {
            log.info("文件不存在，开始创建文件");
            //文件所在目录不存在
            if (!file.getParentFile().exists()) {
                log.info("文件所在目录不存在，开始创建文件所在目录");
                //创建文件所在目录
                file.getParentFile().mkdirs();
            }
            //创建文件
            log.info("创建文件");
            file.createNewFile();
        }
    }
}
