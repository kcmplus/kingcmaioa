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
package com.kingcmaioa.model.visualjson;

import com.alibaba.fastjson2.annotation.JSONField;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.model.visualjson.options.ColumnOptionModel;
import com.kingcmaioa.model.visualjson.props.PropsModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
@Data
public class FieLdsModel {
    
    @JSONField(name = "config", alternateNames = {"__config__"})
    private ConfigModel config;
    
    private String placeholder;
    
    private Object style;
    
    private Boolean clearable;
    
    private String prefixIcon;
    
    private Integer precision;
    
    private String suffixIcon;
    
    private String maxlength;
    
    private Boolean showWordLimit;
    
    private Boolean readonly;
    
    private Boolean disabled;
    
    /**
     * 设置默认值为空字符串
     */
    @JSONField(name = "vModel", alternateNames = {"__vModel__"})
    private String vModel = "";
    
    private String label;
    
    /**
     * 列表拼接字段接收
     */
    private String id = "";
    
    private String field;
    
    /**
     * 是否启用调用签名
     */
    private Boolean isInvoke;
    
    /**
     * 关联表单id
     */
    private String modelId = "";
    
    /**
     * 子表表单
     */
    private List<FooterBtnsModel> footerBtnsList = new ArrayList<>();
    
    private List<FooterBtnsModel> columnBtnsList = new ArrayList<>();
    
    /**
     * 关联表单 二维码 条形码 字段
     */
    private String relationField;
    
    private String relationFieldSource;
    
    private Boolean relationChild = false;
    
    private String relationModel;
    
    private Boolean hasPage;
    
    private Integer pageSize;
    
    private String type;
    
    private Object autoSize;
    
    private Integer step;
    
    private Boolean stepstrictly;
    
    private Object textStyle;
    
    private Integer lineHeight;
    
    private Integer fontSize;
    
    private Boolean showChinese;
    
    private Boolean showPassword;
    
    private String tipLabel;
    
    /**
     * 链接
     */
    private String target;
    
    private String href;
    
    /**
     * 大小
     */
    private String size;
    
    private Boolean filterable;
    
    /**
     * 关联表单属性
     */
    private String showField;
    
    /**
     * 多选
     */
    private Boolean multiple = false;

    /**
     * 用户选择：新增数据时是否提醒被选用户（默认开启，null 视为 true）。
     * 设计器 JSON 字段名为 isRemind。
     */
    @JSONField(name = "isRemind")
    private Boolean remind;
    
    private Boolean searchMultiple = false;
    
    private Object value;
    
    /**
     * 待定
     */
    private PropsModel props;
    
    /**
     * 待定
     */
    private Boolean showAllLevels;
    
    private String separator;
    
    private Boolean isrange;
    
    private String rangeseparator;
    
    private String startplaceholder;
    
    private String endplaceholder;
    
    private String format;
    
    private String valueformat;
    
    private Object pickeroptions;
    
    /**
     * v2评分-最大值
     */
    private Integer max;
    
    /**
     * 评分-允许半选
     */
    private Boolean allowhalf;
    
    /**
     * v3评分-最大值
     */
    private Integer count;
    
    private Boolean showText;
    
    private Boolean showScore;
    
    private Boolean showAlpha;
    
    private String colorformat;
    
    private String activecolor;
    
    private String inactivecolor;
    
    private String activeValue;
    
    private String inactiveValue;
    
    private Integer min;
    
    private Boolean showStops;
    
    private Boolean range;
    
    private String content;
    
    private String header;
    
    private Boolean accordion;
    
    private String tabPosition;
    
    /**
     * 未找到
     */
    private String accept;
    
    private Boolean showTip;
    
    private Integer fileSize;
    
    private String sizeUnit;
    
    private Integer limit;
    
    private String contentPosition;
    
    /**
     * 标题提示
     */
    private String helpMessage;
    
    private String buttonText;
    
    private Integer level;
    
    private String options;
    
    private String shadow;
    
    private String name;
    
    private String title;
    
    /**
     * 文件路径类型 默认路径：defaultPath 自定义路径：selfPath
     */
    private String pathType;
    
    /**
     * 时间格式
     */
    private String timeFormat;
    
    /**
     * 路径生成规则
     */
    private List<String> sortRule;
    
    /**
     * 文件夹名，子级文件用“/”隔开，如：文件1/文件1-1
     */
    private String folder;
    
    /**
     * 查询方式 1.eq 2.like 3.between
     */
    private Integer searchType;
    
    private String interfaceId;
    
    private List<ColumnOptionModel> columnOptions;
    
    private List<ColumnOptionModel> extraOptions;
    
    /**
     * 存储字段（弹窗和关联表单）
     */
    private String propsValue;
    
    /**
     * 开关 值
     */
    private String activeTxt;
    
    private String inactiveTxt;
    
    /**
     * 条形码 条码颜色
     */
    private String lineColor;
    
    /**
     * 条形码 背景色
     */
    private String background;
    
    /**
     * 条形码 宽高
     */
    private Integer width;
    
    private Integer height;
    
    /**
     * 条形码 二维码 固定值
     */
    private String staticText;
    
    private String templateJson = "[]";
    
    /**
     * 条形码 二维码 类型 （静态,或者组件,当前表单路径） static relation form
     */
    private String dataType = "";
    
    /**
     * 二维码 条码颜色
     */
    private String colorDark;
    
    /**
     * 二维码 背景色
     */
    private String colorLight;
    
    /**
     * 按钮(居中,右,左)
     */
    private String align;
    
    /**
     * 子表是否合计
     */
    private Boolean showSummary;
    
    /**
     * 子表合计字段
     */
    private String summaryField;
    
    /**
     * 所属部门展示内容
     */
    private String showLevel;
    
    /**
     * 弹窗 样式属性
     */
    private String popupType;
    
    private String popupTitle;
    
    private String popupWidth;
    
    private boolean closable;
    
    private boolean showIcon;
    
    private String selectType;
    
    //自定义
    private String ableDepIds;
    
    private String ableOrgIds;
    
    private String ablePosIds;
    
    private String ableUserIds;
    
    private String ableRoleIds;
    
    private String ableGroupIds;
    
    private String ableIds;
    
    /**
     * 导入子表字段数量
     */
    private Integer childrenSize;
    
    /**
     * 是否是需要导入的字段
     */
    private boolean needImport;
    
    private String relationTableForeign;
    
    private String mainTableId;
    
    private String childMainKey;
    
    /**
     * 0主表 1 副表 2子表
     */
    private Integer tableType;
    
    private String beforeVmodel;
    
    private String description;
    
    private String closeText;
    
    private String tipText;
    
    private String direction;
    
    private String addonAfter;
    
    private String addonBefore;
    
    private Boolean isAmountChinese;
    
    /**
     * 数字输入-是否有加减按键
     */
    private String controls;
    
    private String startTime;
    
    private String endTime;
    
    private String optionType;
    
    /**
     * 下拉补全展示条数
     */
    private Integer total;
    
    /**
     * 单选框按键风格
     */
    private String buttonStyle;
    
    /**
     * 千分位开关
     */
    private boolean thousands = false;
    
    /**
     * 千分位字段列表
     */
    private List<String> thousandsField = new ArrayList<>();
    
    /**
     * 展示 存储数据  0-不存储，1-存储
     */
    private Integer isStorage;
    
    //高级搜索
    private String fieldValue;
    
    private Object fieldValueOne;
    
    private Object fieldValueTwo;
    
    private List<String> dataList = new ArrayList<>();
    
    private String fieldValueType;
    
    private String symbol;
    
    /**
     * 地图属性
     */
    private boolean autoLocation = false;
    
    private boolean enableLocationScope = false;
    
    private int adjustmentScope;
    
    private boolean enableDesktopLocation = false;
    
    private List<Object> locationScope;
    
    /**
     * 列表字段是否关键词
     */
    private Boolean isKeyword = false;
    
    private Boolean sortable = false;
    
    /**
     * 是否选中数据及子信息(只针对视图) isIncludeSubordinate修改成selectRange 值boolean修改成string：1-选中值 2-选中值及子数据 3-选中值及子孙数据
     */
    private String selectRange = "1";
    
    private Boolean useScan = false;
    
    private Boolean useMask = false;
    
    private Object maskConfig;
    
    /**
     * iframe属性 borderType 边框  ，borderColor  边框颜色 ， borderWidth边框宽度
     */
    private String borderType;
    
    private String borderColor;
    
    private Integer borderWidth;
    
    /**
     * 单行输入控件和多行输入控件,总字数
     */
    private Boolean showCount;
    
    //针对命名规范添加的字段
    
    /**
     * 表别名
     */
    private String tableAlias;
    
    /**
     * 字段别名
     */
    private String fieldAlias;
    
    /**
     * 计算公式表达式
     */
    private String expression;
    
    private String layoutType;
    
    private Boolean defaultExpandAll;
    
    /**
     * 步骤条：风格
     */
    private Boolean simple;
    
    /**
     * 步骤条：当前状态
     */
    private String processStatus;
    
    /**
     * 步骤条：图标
     */
    private String icon;
    
    /**
     * 多语言字段
     */
    private String placeholderI18nCode;
    
    private String contentI18nCode;
    
    private String helpMessageI18nCode;
    
    private String buttonTextI18nCode;
    
    private String titleI18nCode;
    
    private String descriptionI18nCode;
    
    private String closeTextI18nCode;
    
    private String labelI18nCode;
    
    private String tipLabelI18nCode;
    
    private String headerI18nCode;
    
    /**
     * 关联表单：0-简易查询，1-全部查询
     */
    private Integer queryType;
    
    /**
     * 列表查询：true-隐藏，false-显示
     */
    private Boolean noShow = false;
    
    /**
     * 列表查询：1-四舍五入，2-截断舍入，3-向上取整，4-向下取整
     */
    private Integer roundType;
    
    /**
     * 图片上传类型：card-卡片,button-按钮,dragger-拖拽
     */
    private String showType;
    
    private Integer numLimit = 0;
    
    private Boolean isNumLimit = false;
    
    /**
     * 2、自定义，4、系统变量
     */
    private Integer sourceType;
    
    /**
     * 轮播图控件添加字段
     */
    private boolean autoplay = false;
    
    private Integer interval = 3000;
    
    private String indicatorPosition;
    
    private String arrow;
    
    private String imageFillStyle;
    
    private List<Object> imgList;
}
