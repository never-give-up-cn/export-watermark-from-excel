package com.xudongbase.common.poi.util;

import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * POI 通用工具类（Word、Excel）
 *
 * @author xudongmaster
 */
@Slf4j
public class POICommonUtil {
    private static final String name = "file/NotoSerifSC-VariableFont_wght.ttf";

    public static InputStream getFontInputStream() {
        // 通过当前类的类加载器获取字体文件的输入流
        InputStream inputStream = POICommonUtil.class.getClassLoader().getResourceAsStream(name);
        if (inputStream == null) {
            throw new RuntimeException("无法找到字体文件");
        }
        return inputStream;
    }
    /**
     * 将输入流转换为临时文件并返回临时文件对象
     *
     * @param inputStream 要转换的输入流，例如字体文件的输入流
     * @param prefix      临时文件名称的前缀，用于生成临时文件名
     * @param suffix      临时文件名称的后缀，用于匹配文件扩展名等
     * @return 生成的临时文件对象，如果转换过程出现错误则返回 null
     */
    public static File inputStreamToFile(InputStream inputStream, String prefix, String suffix) {
        try {
            // 创建临时文件，这里使用系统默认的临时文件目录，你也可以指定具体的目录
            File tempFile = File.createTempFile(prefix, suffix);
            Path tempFilePath = Paths.get(tempFile.getAbsolutePath());

            // 将输入流中的内容复制到临时文件中
            Files.copy(inputStream, tempFilePath, StandardCopyOption.REPLACE_EXISTING);

            return tempFile;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                // 关闭输入流，释放资源
                if (inputStream!= null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    /**
     * 生成水印
     *
     * @param content 水印内容
     * @param width   宽度
     * @param height  高度
     * @param color   字体颜色
     * @return byte数字
     * @throws IOException 异常
     */
    public static byte[] createWaterMark(String content, int width, int height, java.awt.Color color) throws Exception {
        log.info("开始生成水印");
        InputStream fontInputStream = POICommonUtil.getFontInputStream();
        File fontFile = inputStreamToFile(fontInputStream, "temp_font", ".ttf");
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, 20); // 你可以根据需要调整字体样式和大小
        // 获取bufferedImage对象
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        // 获取Graphics2d对象
        Graphics2D g2d = image.createGraphics();
        image = g2d.getDeviceConfiguration().createCompatibleImage(width, height, Transparency.TRANSLUCENT);
        g2d.dispose();
        g2d = image.createGraphics();
        //设置字体颜色
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(1));
        // 设置字体
        g2d.setFont(font);
        //设置倾斜度
        g2d.rotate(-0.5, (double) image.getWidth() / 2, (double) image.getHeight() / 2);
        FontRenderContext context = g2d.getFontRenderContext();
        Rectangle2D bounds = font.getStringBounds(content, context);
        double x = (width - bounds.getWidth()) / 2;
        double y = (height - bounds.getHeight()) / 2;
        double ascent = -bounds.getY();
        double baseY = y + ascent;
        // 写入水印文字原定高度过小，所以累计写水印，增加高度
        g2d.drawString(content, (int) x, (int) baseY);
        // 设置透明度
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER));
        // 释放对象
        g2d.dispose();
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(image, "png", os);
        log.info("水印生成完毕");
        return os.toByteArray();
    }
}
