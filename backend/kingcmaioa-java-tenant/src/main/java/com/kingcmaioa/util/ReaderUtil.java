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
package com.kingcmaioa.util;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.util.model.RuleModel;
import lombok.Cleanup;
import org.apache.commons.io.IOUtils;
import org.apache.ibatis.io.Resources;

import java.io.InputStream;

public class ReaderUtil {

    /**
     * 读取JSON得到自定义规则
     */
    public static RuleModel readerFile() throws Exception {
        @Cleanup InputStream inputStream = Resources.getResourceAsStream("rule.json");
        JSONObject json = JSONObject.parseObject(IOUtils.toString(inputStream, "UTF-8"));
        RuleModel ruleModel = JsonUtil.getJsonToBean(json, RuleModel.class);
        
        return JsonUtil.getJsonToBean(json, RuleModel.class);
    }

}
