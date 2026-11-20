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
package com.kingcmaioa.constant;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import lombok.Data;
import org.springframework.boot.SpringBootVersion;

import java.util.List;
import java.util.Map;

/**
 * 功能中所用常量
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司
 * @date 2023/6/6 15:08:10
 */
@Data
public class KingcmaioaConst {
    
    /**
     * 被过滤的系统菜单常量
     */
    public static final String MAIN_SYSTEM_CODE = "mainSystem";
    
    /**
     * 业务平台编码
     */
    public static final String WORK_SYSTEM_CODE = "workSystem";
    
    /**
     * 流程中心
     */
    public static final String WORK_FLOW_CODE = "workFlow";
    
    /**
     * 协作模块
     */
    public static final String TEAMWORK_CODE = "teamwork";
    
    /**
     * 应用设置
     */
    public static final String APP_BACKEND = "appBackend";
    
    /**
     * 应用设置
     */
    public static final String APP_CONFIG_CODE = "appConfig";
    
    /**
     * 在线开发
     */
    public static final String ONLINE_DEV_CODE = "onlineDev";
    
    //发起流程
    public static final String WORK_FLOWQUICKLAUNCH = "workFlow.flowQuickLaunch";
    
    //我发起的
    public static final String WORK_FLOWLAUNCH = "workFlow.flowLaunch";
    
    //我的待签
    public static final String WORK_FLOWSIGN = "workFlow.flowToSign";
    
    //我的待办
    public static final String WORK_FLOWTODO = "workFlow.flowTodo";
    
    //我的在办
    public static final String WORK_FLOWDOING = "workFlow.flowDoing";
    
    //我的已办
    public static final String WORK_FLOWDONE = "workFlow.flowDone";
    
    //抄送我的
    public static final String WORK_FLOWCIRCULATE = "workFlow.flowCirculate";
    
    /**
     * 被过滤的系统菜单常量
     */
    public static final List<String> MODULE_CODE = ImmutableList.of(WORK_FLOW_CODE, WORK_FLOWQUICKLAUNCH,
            WORK_FLOWLAUNCH, WORK_FLOWSIGN, WORK_FLOWTODO, WORK_FLOWDOING, WORK_FLOWDONE, WORK_FLOWCIRCULATE);
    
    //日程安排
    public static final String TEAMWORK_SCHEDULE = "teamwork.schedule";
    
    //打印文件
    public static final String TEAMWORK_PRINTTEMPLATE = "teamwork.printTemplate";
    
    //文档中心
    public static final String TEAMWORK_DOCUMENT = "teamwork.document";
    
    //身份管理菜单编码
    public static final String PERMISSION_IDENTITY = "permission.identity";
    
    /**
     * 协作模块菜单列表
     */
    public static final List<String> TEAMWORK_MODULE = ImmutableList.of(TEAMWORK_CODE, TEAMWORK_SCHEDULE,
            TEAMWORK_PRINTTEMPLATE, TEAMWORK_DOCUMENT);
    
    /**
     * 应用设置模块菜单列表
     */
    public static final List<String> APP_CONFIG_MODULE = ImmutableList.of(APP_CONFIG_CODE, "appConfig.baseConfig",
            "appConfig.appMenu", "appConfig.appResource", "appConfig.appAuth", "appConfig.appShare");
    
    /**
     * 在线开发模块菜单列表
     */
    public static final List<String> ONLINE_DEV_MODULE = ImmutableList.of(ONLINE_DEV_CODE, "onlineDev.formDesign",
            "onlineDev.visualPortal", "onlineDev.report", "onlineDev.dataReport", "onlineDev.printDev",
            "onlineDev.dataScreen", "onlineDev.flowEngine", "onlineDev.sysForm");
    
    /**
     * AI菜单列表
     */
    public static final List<String> AI_MODULE = ImmutableList.of("aiCenter", "aiCenter.aiModel",
            "aiCenter.defaultModel", "aiCenter.aiAgent", "aiCenter.aiAgentService", "aiCenter.aiModelEnhance",
            "aiCenter.aiKnowledge", "aiCenter.aiMcp", "aiCenter.aiTool", "aiCenter.aiSkills");
    
    /**
     * 当前组织
     */
    public static final String CURRENT_ORG = "@currentOrg";
    
    public static final String CURRENT_ORG_TYPE = "@currentOrg--system";
    
    /**
     * 当前组织及子组织
     */
    public static final String CURRENT_ORG_SUB = "@currentOrgAndSubOrg";
    
    public static final String CURRENT_ORG_SUB_TYPE = "@currentOrgAndSubOrg--system";
    
    /**
     * 当前分管组织
     */
    public static final String CURRENT_GRADE = "@currentGradeOrg";
    
    public static final String CURRENT_GRADE_TYPE = "@currentGradeOrg--system";
    
    /**
     * 高级控件系统参数
     */
    public static final Map<String, String> SYSTEM_PARAM = ImmutableMap.of(CURRENT_ORG, "当前组织", CURRENT_ORG_SUB,
            "当前组织及子组织", CURRENT_GRADE, "当前分管组织", CURRENT_ORG_TYPE, "当前组织", CURRENT_ORG_SUB_TYPE,
            "当前组织及子组织", CURRENT_GRADE_TYPE, "当前分管组织");
    
    /**
     * 在线开发数据日志事件key
     */
    public static final String VSLOG_EVENT_KEY = "vslogEventKey";
    
    public static final String FIELD_SUFFIX_KINGCMAIOAID = "_kingcmaioaId";
    
    /**
     * pc端
     */
    public static final String WEB = "Web";
    
    /**
     * 手机端
     */
    public static final String APP = "App";
    
    /**
     * 副表标记
     */
    public static final String SIDE_MARK = "_kingcmaioa_";
    
    /**
     * 副表标记
     */
    public static final String SIDE_MARK_PRE = "kingcmaioa_";
    
    /**
     * 副表正则
     */
    public static final String SIDE_REGULAR = "^[kingcmaioa_]\\S*_kingcmaioa\\S*";
    
    public static final String CREAT_DEP = "create_department";
    
    public static final String UPDATE_DEP = "update_department";
    
    public static final String DELETE_DEP = "delete_department";
    
    public static final String SOCIALS_CONFIG = "SocialsConfig";
    
    public static final String QYH_DEPARTMENT = "qyhDepartment";
    
    public static final String DING_DEPARTMENT = "dingDepartment";
    
    /**
     * 置顶类型：home首页
     */
    public static final String SYS_HOME = "home";
    
    /**
     * 置顶类型：appCenter应用中心
     */
    public static final String SYS_APP_CENTER = "appCenter";
    
    /**
     * 国际化字典编码
     */
    public static final String BASE_LANGUAGE = "Language";
    
    /**
     * 是否旧版AI
     */
    public static final Boolean IS_OLD_AI = SpringBootVersion.getVersion().startsWith("2");
    
    private KingcmaioaConst() {
    }
}
