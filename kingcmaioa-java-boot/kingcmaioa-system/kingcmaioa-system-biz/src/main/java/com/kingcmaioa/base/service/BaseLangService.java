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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.BaseLangEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.model.language.BaseLangForm;
import com.kingcmaioa.base.model.language.BaseLangListVO;
import com.kingcmaioa.base.model.language.BaseLangPage;

import java.util.List;
import java.util.Locale;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/4/28 16:05:49
 */
public interface BaseLangService extends SuperService<BaseLangEntity> {
    
    /**
     * 标记翻译列表（管理页面）
     *
     */
    BaseLangListVO list(BaseLangPage pagination);
    
    void create(BaseLangForm form);
    
    void update(BaseLangForm form);
    
    BaseLangForm getInfo(String groupId);
    
    void delete(String groupId);
    
    /**
     * 存在则更新，不存在则新增
     *
     */
    void importSaveOrUpdate(List<BaseLangEntity> list);
    
    /**
     * 获取语种json
     *
     */
    String getLanguageJson(Locale locale);
    
    List<BaseLangEntity> getServerLang(Locale locale);
    
    /**
     * 获取国际化语言字典列表
     */
    List<DictionaryDataEntity> getLangList();
}
