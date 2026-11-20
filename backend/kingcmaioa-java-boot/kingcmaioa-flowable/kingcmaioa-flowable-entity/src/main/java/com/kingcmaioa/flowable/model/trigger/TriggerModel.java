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
package com.kingcmaioa.flowable.model.trigger;

import com.kingcmaioa.base.UserInfo;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 15:36
 */
@Data
public class TriggerModel {
    
    /**
     * 表单id、消息id、流程版本id
     */
    private String id;
    
    /**
     * 触发表单事件 1-新增 2-修改 3-删除
     */
    private Integer triggerFormEvent = 0;
    
    /**
     * 事件、定时、消息、webhook
     */
    private Integer triggerType = 0;
    
    /**
     * 数据
     */
    private List<TriggerDataModel> dataList = new ArrayList<>();
    
    /**
     * 用户信息
     */
    private UserInfo userInfo;
    
}
