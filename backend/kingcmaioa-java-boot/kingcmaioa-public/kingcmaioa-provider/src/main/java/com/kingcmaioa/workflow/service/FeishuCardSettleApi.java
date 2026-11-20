/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.workflow.service;

/**
 * 飞书流程卡片办结回写。
 */
public interface FeishuCardSettleApi {

    void settle(String operatorId, String statusText);
}
