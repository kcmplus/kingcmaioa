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
package com.kingcmaioa.flowable.model.operator;

import com.kingcmaioa.flowable.model.util.FlowNature;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 加签参数
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/30 10:33
 */
@Data
public class AddSignModel implements Serializable {
    
    /**
     * 加签人
     */
    private List<String> addSignUserIdList = new ArrayList<>();
    
    /**
     * 加签类型 1.前 2 后
     */
    private Integer addSignType = FlowNature.BEFORE;
    
    /**
     * 审批类型（0：或签 1：会签  2：依次审批）
     */
    private Integer counterSign = FlowNature.FIXED_APPROVER;
    
    /**
     * 会签比例
     */
    private Integer auditRatio = 100;
    
    /**
     * 加签层级
     */
    private Integer level = 1;
}
