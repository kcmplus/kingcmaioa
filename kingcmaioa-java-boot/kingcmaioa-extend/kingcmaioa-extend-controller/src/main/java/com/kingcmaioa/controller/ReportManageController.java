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
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.model.ReportManageModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.PinYinUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 专业报表
 *
 * @author KINGCMAIOA开发平台组
 * @version 版 本：V3.0.0
 * @copyright 高玥贸易有限公司
 * @date 日 期：2020.01.30
 */
@Tag(name = "专业报表", description = "获取专业报表列表")
@RestController
@RequestMapping("/api/extend/ReportManage")
public class ReportManageController {
    
    /**
     * 列表
     *
     */
    @Operation(summary = "获取专业报表列表")
    @GetMapping
    public ActionResult<Object> list() {
        List<ReportManageModel> data = new ArrayList<>();
        int num = 1000000000;
        for (int i = 0; i < fullNameList().length; i++) {
            ReportManageModel model = new ReportManageModel();
            model.setId(String.valueOf(num + i + 1));
            model.setFullName(fullNameList()[i]);
            model.setUrlAddress(PinYinUtil.getFullSpell(fullNameList()[i]));
            if (i < 8) {
                model.setCategory(categoryList()[0]);
            } else if (i >= 8 && i <= 12) {
                model.setCategory(categoryList()[1]);
            } else if (i >= 13 && i <= 14) {
                model.setCategory(categoryList()[2]);
            } else if (i >= 15 && i <= 17) {
                model.setCategory(categoryList()[3]);
            } else if (i >= 18 && i <= 20) {
                model.setCategory(categoryList()[4]);
            } else if (i >= 21 && i <= 23) {
                model.setCategory(categoryList()[5]);
            } else if (i > 23) {
                model.setCategory(categoryList()[6]);
            }
            data.add(model);
        }
        return ActionResult.success(JsonUtil.listToJsonField(data));
    }
    
    private String[] categoryList() {
        return new String[] {"报表示例", "Excel表格类", "Word文档类", "分栏与分组", "报表套打", "图表类", "其他示例"};
    }
    
    private String[] fullNameList() {
        return new String[] {"房地产驾驶舱", "数字化营销", "市场营销", "SMT车间看板", "学校综合业绩表",
                "热线机器人数据分析", "渠道零售", "承包方调查表", "多维透视表", "复杂交叉表", "煤矿三量基础表",
                "土地资源", "小学课程表", "销售合同模板", "干部任免审批表", "单级分组", "多级分组", "分栏报表",
                "国航机票", "客户订单套打", "快递单套打", "常规图表", "人员离职分析", "销售分析趋势", "标签打印",
                "报表水印", "文档目录"};
    }
    
}
