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
package com.kingcmaioa.base.model.dictionarydata;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据字典数据模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-06-11
 */
@Data
public class DictionaryDataExportModel implements Serializable {
    
    /**
     * 主键
     */
    private String id;
    
    /**
     * 上级
     */
    private String parentId;
    
    /**
     * 名称
     */
    private String fullName;
    
    /**
     * 编码
     */
    private String enCode;
    
    /**
     * 拼音
     */
    private String simpleSpelling;
    
    /**
     * 默认
     */
    private Integer isDefault;
    
    /**
     * 描述
     */
    private String description;
    
    /**
     * 排序码
     */
    private Long sortCode;
    
    /**
     * 有效标志
     */
    private Integer enabledMark;
    
    /**
     * 创建时间
     */
    private Date creatorTime;
    
    /**
     * 创建用户
     */
    private String creatorUserId;
    
    /**
     * 修改时间
     */
    private Date lastModifyTime;
    
    /**
     * 修改用户
     */
    private String lastModifyUserId;
    
    /**
     * 删除标志
     */
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    private Date deleteTime;
    
    /**
     * 删除用户
     */
    private String deleteUserId;
    
    /**
     * 类别主键
     */
    private String dictionaryTypeId;
}
