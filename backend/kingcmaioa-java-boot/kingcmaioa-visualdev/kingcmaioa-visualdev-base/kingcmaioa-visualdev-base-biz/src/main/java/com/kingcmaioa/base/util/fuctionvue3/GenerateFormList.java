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
package com.kingcmaioa.base.util.fuctionvue3;

import com.kingcmaioa.base.util.common.GenerateInterface;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/5/31
 */
public class GenerateFormList implements GenerateInterface {
    
    /**
     * 界面的模板
     *
     */
    @Override
    public List<String> getTemplates(String templatePath, int type, boolean hasImport) {
        List<String> templates = new ArrayList<>();
        //前端页面
        if (type == 4) {
            templates.add(templatePath + File.separator + "html" + File.separator + "indexEdit.vue.vm");
            templates.add(templatePath + File.separator + "html" + File.separator + "ExtraForm.vue.vm");
        } else {
            templates.add(templatePath + File.separator + "html" + File.separator + "index.vue.vm");
            templates.add(templatePath + File.separator + "html" + File.separator + "Form.vue.vm");
        }
        templates.add(templatePath + File.separator + "html" + File.separator + "Detail.vue.vm");
        //api接口
        templates.add(File.separator + "helper" + File.separator + "api.ts.vm");
        //后端
        templates.add(File.separator + "java" + File.separator + "Form.java.vm");
        if (hasImport) {
            templates.add(File.separator + "java" + File.separator + "ExcelVO.java.vm");
            templates.add(File.separator + "java" + File.separator + "ExcelErrorVO.java.vm");
        }
        templates.add(File.separator + "java" + File.separator + "Pagination.java.vm");
        templates.add(File.separator + "java" + File.separator + "Constant.java.vm");
        return templates;
    }
    
    @Override
    public List<String> getChildTemps(boolean isChild) {
        List<String> templates = new ArrayList<>();
        if (isChild) {
            templates.add(File.separator + "java" + File.separator + "Model.java.vm");
            templates.add(File.separator + "java" + File.separator + "ExcelVO.java.vm");
        }
        return templates;
    }
}
