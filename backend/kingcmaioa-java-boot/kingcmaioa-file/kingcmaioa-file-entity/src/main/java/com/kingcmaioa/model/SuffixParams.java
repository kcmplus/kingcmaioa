/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 预览文件相关参数
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/6
 */
@Data
public class SuffixParams {
    
    /**
     * 是否强制重新转换（忽略缓存）,true为强制重新转换，false为不强制重新转换。
     */
    @Schema(description = "是否强制重新转换")
    private Boolean noCache;
    
    /**
     * 针对单文档设置水印内容。
     */
    @Schema(description = "设置水印内容")
    private String watermark;
    
    /**
     * 0否1是，默认为0。针对单文档设置是否防复制
     */
    @Schema(description = "是否防复制")
    private Integer isCopy;
    
    /**
     * 试读功能（转换页数的起始页和转换页数的终止页，拥有对应权限的域名才能调用）
     */
    @Schema(description = "开始")
    private Integer pageStart;
    
    @Schema(description = "结束")
    private Integer pageEnd;
    
    /**
     * 用于无文件后缀链接，指定预览文件后缀名
     */
    @Schema(description = "文件后缀链接")
    private String type;
    
}
