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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
@TableName("report_version")
public class ReportVersionEntity  extends SuperExtendEntity.SuperExtendDEEntity<String> {

    /**
     * 主版本
     */
    @TableField("f_template_id")
    private String templateId;

    /**
     * 版本
     */
    @TableField("f_version")
    private Integer version;

    /**
     * 状态(0.设计中,1.启用中,2.已归档)
     */
    @TableField("f_state")
    private Integer state;

    /**
     * 模板json
     */
    @TableField("f_snapshot")
    private String snapshot;

    /**
     * 模板json
     */
    @TableField("f_cells")
    private String cells;

    /**
     * 模板json
     */
    @TableField("f_query_list")
    private String queryList;

    /**
     * 模板json
     */
    @TableField("f_convert_config")
    private String convertConfig;

    /**
     * 模板json
     */
    @TableField("F_COLUMN_LIST")
    private String columnList;

    /**
     * 模板json
     */
    @TableField("f_sort_list")
    private String sortList;

    /**
     * 分栏json
     */
    @TableField("f_fence_list")
    private String fenceList;

}
