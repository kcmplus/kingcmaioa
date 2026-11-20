/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.message.service.impl;

import com.kingcmaioa.message.util.FeishuFlowCardSender;
import com.kingcmaioa.workflow.service.FeishuCardSettleApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeishuCardSettleApiImpl implements FeishuCardSettleApi {

    private final FeishuFlowCardSender feishuFlowCardSender;

    @Override
    public void settle(String operatorId, String statusText) {
        feishuFlowCardSender.settleCard(operatorId, statusText);
    }
}
