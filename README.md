# xudongbase — Excel 水印导出与 POI/EasyExcel 工具库

一个基于 Spring Boot 的 Java 工具库，提供丰富的 Excel 文档处理能力，包括 **水印导出**（核心功能）、批量样式设置、批注、合并单元格、图片插入、下拉框绑定等，同时封装了通用的工具类、序列化配置和 AOP 日志功能。

## 核心功能

### 1. 水印导出（特色功能）

同时支持 **POI** 和 **EasyExcel** 两种方式为 Excel 文档添加水印，仅支持 `.xlsx`（07版 Excel）格式。

| 方式 | 类 | 说明 |
|------|-----|------|
| **POI** | `POIExcelUtil.insertWaterRemark()` | 直接操作 XSSFSheet，将水印图片设置为 sheet 背景 |
| **EasyExcel** | `CustomWaterMarkHandler` | EasyExcel 写入处理器，在 sheet 创建后自动插入水印 |

**使用示例：**

```java
// 1. 生成水印图片数据
byte[] waterMarkBytes = POICommonUtil.createWaterMark("旭东怪YYDS", 200, 150, new Color(255, 0, 0, 100));

// 2. EasyExcel 方式
List<WaterMarkModel> waterMarkList = new ArrayList<>();
waterMarkList.add(WaterMarkModel.createWaterMarkModel("Sheet1", waterMarkBytes));
EasyExcel.write(outputStream)
    .inMemory(Boolean.TRUE)
    .registerWriteHandler(new CustomWaterMarkHandler(waterMarkList))
    .build();

// 3. POI 方式
POIExcelUtil.insertWaterRemark(sheet, waterMarkBytes);
```

### 2. EasyExcel 处理器

| 处理器 | 功能 |
|--------|------|
| `CustomCellStyleHandler` | 批量设置样式（字体、底纹、边框、对齐、旋转文字、竖向文字、数据格式、自动收缩） |
| `CustomCommentWriteHandler` | 批量添加批注 |
| `CustomMergeCellHandler` | 批量合并单元格 |
| `CustomFreezeRowColHandler` | 冻结行和列 |
| `CustomRowHeightColWidthHandler` | 行高列宽，隐藏行/列 |
| `CustomSpinnerHandler` | 下拉框数据绑定（不限字符长度） |
| `CustomWaterMarkHandler` | 设置水印 |
| `CustomPictureHandler` | 插入图片 |

### 3. POI 工具类

| 工具 | 功能 |
|------|------|
| `POIExcelUtil` | 水印、图片、形状/线条、行复制、下拉框、内容替换 |
| `POIWordUtil` | Word 单元格填充、行合并、样式复制 |
| `POICommonUtil` | 水印图片生成（可设置宽高、字体、颜色） |
| `POIConvertUtil` | XWPFDocument/Workbook 转 MultipartFile |

### 4. 通用工具类

| 工具 | 功能 |
|------|------|
| `FileUtil` | 文件创建 |
| `EqualsUtil` | 包装类型相等判断 |
| `ScopeUtil` | 范围判断（int、LocalDate） |
| `ConvertUtil` | 数组转 List |
| `MatchUtil` | 中文字符匹配/计数 |
| `DefaultUtil` | 默认值获取 |

### 5. 全局配置

- **JsonConfig**：Jackson + Fastjson 序列化配置（支持 long、Long、Date、DateTime）
- **AsyncConfig**：多线程异步配置
- **LogAspect**：AOP 日志切面

## 软件架构

- **基础框架**：Spring Boot 2.6.4
- **Excel 处理**：EasyExcel 2.2.8 / Apache POI / EasyPoi 4.4.0
- **工具包**：Hutool 5.5.7
- **序列化**：Fastjson 1.2.76 / Jackson / Gson
- **日志**：Log4j2
- **其他**：Lombok、Guava

## 快速开始

```bash
git clone https://github.com/never-give-up-cn/export-watermark-from-excel.git
```

导入 IntelliJ IDEA 或 Eclipse，Maven 自动下载依赖后即可运行。

## 版本历史

详见 [easyexcel_verson.md](easyexcel_verson.md)

## 子分支

| 分支 | 说明 |
|------|------|
| `minio` | MinIO 文件操作（上传、下载、删除） |
| `wechat` | 企业微信通知与信息获取 |
| `poi` | POI 基础操作（Word、Excel） |
| `easyexcel` | EasyExcel 批量样式、批注、合并、冻结、下拉框 |
| `minio_poi` | POI 生成文件上传至 MinIO |
| `design_pattern` | 23 种设计模式 |
| `proxy` | 代理模式（静态/动态：JDK、CGLIB） |

## 许可

本项目基于 [Apache License 2.0](LICENSE) 开源。

## 交流

- 博客：[https://blog.csdn.net/qq_38974638](https://blog.csdn.net/qq_38974638)
- QQ 交流群：644094294

## 仓库地址

- GitHub：[https://github.com/never-give-up-cn/export-watermark-from-excel](https://github.com/never-give-up-cn/export-watermark-from-excel)
- Gitee：[https://gitee.com/xudong_master/xudongbase](https://gitee.com/xudong_master/xudongbase)
