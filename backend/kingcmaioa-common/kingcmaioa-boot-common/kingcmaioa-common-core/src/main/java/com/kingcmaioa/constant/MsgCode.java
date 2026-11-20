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

import com.kingcmaioa.constant.model.MCode;

/**
 * 常用提示信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/20
 */
public interface MsgCode {
    /**
     * 编码和提示语正则提取 MCode\s+[\w\d]+\s+=\s+[\w\d]+[(]"([\w\d]+)"\s*,\s*"(.+)"[)];
     */
    
    /**
     * 执行成功：SU（success）
     */
    MCode SU000 = msg("SU000", "Success");
    MCode SU001 = msg("SU001", "新建成功");
    MCode SU002 = msg("SU002", "保存成功");
    MCode SU003 = msg("SU003", "删除成功");
    MCode SU004 = msg("SU004", "更新成功");
    MCode SU005 = msg("SU005", "操作成功");
    MCode SU006 = msg("SU006", "提交成功，请耐心等待");
    MCode SU007 = msg("SU007", "复制成功");
    MCode SU008 = msg("SU008", "停止成功");
    MCode SU009 = msg("SU009", "终止成功");
    MCode SU010 = msg("SU010", "还原成功");
    MCode SU011 = msg("SU011", "发布成功");
    MCode SU012 = msg("SU012", "发送成功");
    MCode SU013 = msg("SU013", "接口修改成功");
    MCode SU014 = msg("SU014", "更新接口状态成功");
    MCode SU015 = msg("SU015", "上传成功");
    MCode SU016 = msg("SU016", "设置成功");
    MCode SU017 = msg("SU017", "验证成功");
    MCode SU018 = msg("SU018", "添加成功");
    MCode SU019 = msg("SU019", "获取成功");
    MCode SU020 = msg("SU020", "回滚成功");
    MCode SU021 = msg("SU021", "移除成功");
    MCode SU022 = msg("SU022", "查询成功");
    MCode SU023 = msg("SU023", "修改成功");
    MCode SU024 = msg("SU024", "部分修改成功");
    
    /**
     * 执行失败：FA（fail）
     */
    MCode FA001 = msg("FA001", "数据不存在");
    MCode FA002 = msg("FA002", "更新失败，数据不存在");
    MCode FA003 = msg("FA003", "删除失败，数据不存在");
    MCode FA004 = msg("FA004", "复制失败，数据不存在");
    MCode FA005 = msg("FA005", "发送失败，数据不存在");
    MCode FA006 = msg("FA006", "下载失败，数据不存在");
    MCode FA007 = msg("FA007", "操作失败，数据不存在");
    MCode FA008 = msg("FA008", "停止失败，数据不存在");
    MCode FA009 = msg("FA009", "终止失败，数据不存在");
    MCode FA010 = msg("FA010", "还原失败，数据不存在");
    MCode FA011 = msg("FA011", "发布失败，数据不存在");
    MCode FA012 = msg("FA012", "获取失败，数据不存在");
    MCode FA013 = msg("FA013", "接口修改失败，数据不存在");
    MCode FA014 = msg("FA014", "更新接口状态失败，数据不存在");
    MCode FA015 = msg("FA015", "预览失败，数据不存在");
    MCode FA016 = msg("FA016", "删除失败，该文件夹存在数据");
    MCode FA017 = msg("FA017", "文件格式不正确");
    MCode FA018 = msg("FA018", "文件不存在");
    MCode FA019 = msg("FA019", "已失效");
    MCode FA020 = msg("FA020", "未查到信息");
    MCode FA021 = msg("FA021", "操作失败！您没有权限操作");
    MCode FA022 = msg("FA022", "更新失败！您没有权限操作 (角色只有超级管理员才能够操作)");
    MCode FA023 = msg("FA023", "更新失败！已绑定用户，无法切换组织");
    MCode FA024 = msg("FA024", "删除失败！已绑定用户");
    MCode FA025 = msg("FA025", "该组织内权限为空，组织切换失败！");
    MCode FA026 = msg("FA026", "更新失败，关联组织不存在，请重新登录，或者刷新页面");
    MCode FA027 = msg("FA027", "该系统下菜单为空，系统切换失败");
    MCode FA028 = msg("FA028", "新增数据失败");
    MCode FA029 = msg("FA029", "修改数据失败");
    MCode FA030 = msg("FA030", "更新失败！已绑定用户，无法修改状态");
    MCode FA032 = msg("FA032", "上传文件不能为空");
    MCode FA033 = msg("FA033", "文件上传失败！");
    MCode FA034 = msg("FA034", "非法请求, 缺少认证信息");
    MCode FA035 = msg("FA035", "未获取到租户指定数据源信息");
    MCode FA036 = msg("FA036", "常用数据已存在");
    MCode FA037 = msg("FA037", "接口请求失败");
    MCode FA038 = msg("FA038", "文件存储路径错误");
    MCode FA039 = msg("FA039", "链接已失效");
    MCode FA040 = msg("FA040", "预览失败,请检查文件类型是否规范");
    MCode FA041 = msg("FA041", "预览失败,请重新上传文件");
    MCode FA042 = msg("FA042", "请输入正确的文件格式");
    MCode FA043 = msg("FA043", "存在同名文件！");
    MCode FA044 = msg("FA044", "不存在该文件");
    MCode FA045 = msg("FA045", "删除文件:{0}失败");
    MCode FA046 = msg("FA046", "文件读取失败");
    MCode FA047 = msg("FA047", "未发现文件");
    MCode FA048 = msg("FA048", "微信公众号原始id不能重复");
    MCode FA049 = msg("FA049", "此记录与“消息发送配置”关联引用，不允许被禁用");
    MCode FA050 = msg("FA050", "此记录与“消息发送配置”关联引用，不允许被删除");
    MCode FA051 = msg("FA051", "接口已配置加密, 数据解密失败.");
    MCode FA052 = msg("FA052", "该身份未分配权限");
    MCode FA053 = msg("FA053", "上传失败, 文件中包含不安全内容");
    MCode FA054 = msg("FA054", "修改失败");
    MCode FA055 = msg("FA055", "修改失败，{0}存在约束冲突");
    MCode FA056 = msg("FA056", "当前存储不支持列出文件列表");
    MCode FA057 = msg("FA057", "请选择组织");
    MCode FA058 = msg("FA058", "导入失败");
    MCode FA059 = msg("FA059", "复制失败");
    MCode FA060 = msg("FA060", "供应商被关联引用,不允许被禁用");
    MCode FA061 = msg("FA061", "供应商被关联引用,不允许被删除");
    MCode FA062 = msg("FA062", "默认数据无法删除");
    MCode FA063 = msg("FA063", "暂无短信配置数据，请先进行供应商配置");
    MCode FA064 = msg("FA064", "暂无邮件配置数据，请先进行供应商配置");
    MCode FA065 = msg("FA065", "暂无公众号配置数据，请先进行供应商配置");
    MCode FA066 = msg("FA066", "邮件");
    MCode FA067 = msg("FA067", "短信");
    MCode FA068 = msg("FA068", "公众号");
    MCode FA069 = msg("FA069", "群机器人");
    MCode FA070 = msg("FA070", "找不到{0}发信账号，请检查供应商配置");
    MCode FA071 = msg("FA071", "{0}所有组织信息同步到本系统失败");
    MCode FA072 = msg("FA072", "{0}所有用户信息同步到本系统失败");
    MCode FA073 = msg("FA073", "本系统所有组织信息同步到{0}失败");
    MCode FA074 = msg("FA074", "本系统所有用户信息同步到{0}失败");
    MCode FA075 = msg("FA075", "企业微信");
    MCode FA076 = msg("FA076", "钉钉");
    MCode FA077 = msg("FA077", "飞书");
    MCode FA078 = msg("FA078", "文件名称不能重复");
    MCode FA079 = msg("FA079", "创建失败，系统中已存在相同的供应商密钥凭证");
    MCode FA080 = msg("FA080", "启用失败，系统中已存在相同的供应商密钥凭证");
    
    /*======1 短语======*/
    
    MCode FA101 = msg("FA101", "保存失败");
    MCode FA102 = msg("FA102", "更新失败");
    MCode FA103 = msg("FA103", "删除失败");
    MCode FA104 = msg("FA104", "获取失败");
    MCode FA105 = msg("FA105", "预览失败,请先保存在预览数据");
    MCode FA106 = msg("FA106", "预览失败,单元格配置出现死循环");
    MCode FA107 = msg("FA107", "报表导出报错");
    
    /**
     * 重名判断
     */
    MCode EXIST001 = msg("EXIST001", "名称不能重复");
    MCode EXIST002 = msg("EXIST002", "编码不能重复");
    MCode EXIST003 = msg("EXIST003", "模板名已存在");
    MCode EXIST004 = msg("EXIST004", "文件夹名称不能重复");
    MCode EXIST005 = msg("EXIST005", "模板名称超过了限制长度");
    MCode EXIST006 = msg("EXIST006", "账户不能重复");
    MCode EXIST101 = msg("EXIST101", "名称重复，请重新输入");
    MCode EXIST102 = msg("EXIST102", "编码重复，请重新输入");
    MCode EXIST103 = msg("EXIST103", "不能重复");
    MCode EXIST104 = msg("EXIST104", "路由地址已存在");
    
    /**
     * 导入导出：IMP（import/export）
     */
    MCode IMP001 = msg("IMP001", "导入成功");
    MCode IMP002 = msg("IMP002", "导入失败，文件格式错误");
    MCode IMP003 = msg("IMP003", "导入失败，数据已存在");
    MCode IMP004 = msg("IMP004", "导入失败，数据有误");
    MCode IMP005 = msg("IMP005", "导出失败");
    MCode IMP006 = msg("IMP006", "导入数据格式不正确");
    MCode IMP007 = msg("IMP007", "重复");
    MCode IMP008 = msg("IMP008", "名称");
    MCode IMP009 = msg("IMP009", "编码");
    MCode IMP010 = msg("IMP010", "导入失败，查询不到上级分类");
    MCode IMP011 = msg("IMP011", "请选择导出字段");
    
    /**
     * 其他
     */
    // 打印模板 (print)
    MCode PRI001 = msg("PRI001", "打印模板不存在");
    MCode PRI002 = msg("PRI002", "数字字典不存在printDev的字典分类");
    MCode PRI003 = msg("PRI003", "第1条SQL语句：查询出多条表头信息");
    MCode PRI004 = msg("PRI004", "第1条SQL语句：未查出表头信息");
    MCode PRI005 = msg("PRI005", "第{0}条SQL语句：");
    MCode PRI006 = msg("PRI006", "已到达该模板复制上限，请复制源模板");
    MCode COD001 = msg("COD001", "集合条件过滤获得目标为空");
    MCode PRI007 = msg("PRI007", "Sql语法错误");
    MCode PRI008 = msg("PRI008", "该报表已删除");
    
    /**
     * 复制
     */
    MCode COPY001 = msg("COPY001", "复制名称长度超过了限制长度");
    
    /**
     * 登录相关
     */
    /*=====0-账号相关====*/
    
    MCode LOG001 = msg("LOG001", "账户异常");
    MCode LOG002 = msg("LOG002", "注销成功");
    MCode LOG004 = msg("LOG004", "账号权限不足");
    MCode LOG005 = msg("LOG005", "账号未被激活");
    MCode LOG006 = msg("LOG006", "账号已被禁用");
    MCode LOG007 = msg("LOG007", "账号已被删除");
    MCode LOG010 = msg("LOG010", "此IP未在白名单中");
    MCode LOG011 = msg("LOG011", "登录失败，用户暂未绑定角色");
    MCode LOG012 = msg("LOG012", "账号已被锁定，请联系管理员解除锁定");
    MCode LOG013 = msg("LOG013", "暂无应用后台访问权限");
    
    /*======1-登录相关======*/
    
    MCode LOG101 = log("LOG101", "账号或密码错误");
    MCode LOG102 = log("LOG102", "账号有误，请重新输入");
    MCode LOG103 = log("LOG103", "请输入验证码");
    MCode LOG104 = log("LOG104", "验证码错误");
    MCode LOG107 = log("LOG107", "验证码已失效");
    MCode LOG105 = log("LOG105", "连接租户服务失败，请稍后再试");
    MCode LOG106 = log("LOG106", "短信验证码错误");
    MCode LOG108 = msg("LOG108", "请等待{0}分钟后再进行登录，或联系管理员解除锁定");
    MCode LOG109 = log("LOG109", "租户登录失败，请用手机验证码登录");
    MCode LOG110 = log("LOG110", "数据库异常，请联系管理员处理");
    MCode LOG111 = log("LOG111", "已开启单点登录, 不支持此登录方式");
    MCode LOG112 = log("LOG112", "不支持此登录方式");
    MCode LOG113 = log("LOG113", "未设置租户信息");
    MCode LOG114 = log("LOG114", "租户编码不允许为空");
    MCode LOG115 = log("LOG115", "租户信息获取失败");
    MCode LOG116 = log("LOG116", "不支持此验证");
    MCode LOG117 = log("LOG117", "短信验证码验证失败：{0}");
    MCode LOG118 = log("LOG118", "租户库名为空");
    MCode LOG119 = log("LOG119", "用户不存在，切换失败");
    
    /*======2-密码修改========*/
    
    MCode LOG201 = log("LOG201", "旧密码错误");
    MCode LOG202 = log("LOG202", "修改成功，请牢记新密码");
    MCode LOG203 = log("LOG203", "修改失败，账号不存在");
    MCode LOG204 = log("LOG204", "修改失败，新建密码不能与旧密码一样");
    MCode LOG205 = log("LOG205", "重置密码成功");
    MCode LOG206 = log("LOG206", "重置密码失败");
    MCode LOG207 = log("LOG207", "当前账号已删除");
    MCode LOG208 = log("LOG208", "当前账号已禁用");
    MCode LOG209 = log("LOG209", "当前账号已锁定");
    
    //oauth
    MCode OA001 = oa("OA001", "用户登录");
    MCode OA002 = oa("OA002", "设备");
    MCode OA003 = oa("OA003", "TOKEN");
    MCode OA004 = oa("OA004", "用户退出");
    MCode OA005 = oa("OA005", "用户踢出");
    MCode OA006 = oa("OA006", "用户顶替");
    MCode OA007 = oa("OA007", "登录异常");
    MCode OA008 = oa("OA008", "登录获取系统配置失败");
    MCode OA009 = oa("OA009", "该用户未分配权限");
    MCode OA010 = oa("OA010", "仅支持pc端访问,APP端不支持");
    MCode OA011 = oa("OA011", "应用不存在");
    MCode OA012 = oa("OA012", "当前应用已被禁用");
    MCode OA013 = oa("OA013", "登录密码解密失败");
    MCode OA014 = oa("OA014", "注销成功");
    MCode OA015 = oa("OA015", "登录成功");
    MCode OA016 = oa("OA016", "登录票据已失效");
    MCode OA017 = oa("OA017", "第三方未绑定账号");
    MCode OA018 = oa("OA018", "不允许访问此登录接口");
    MCode OA019 = oa("OA019", "账号不存在");
    MCode OA020 = oa("OA020", "账户或密码错误，请重新输入");
    MCode OA021 = oa("OA021", "验证成功");
    MCode OA022 = oa("OA022", "限制会话, 不允许访问系统");
    MCode OA023 = oa("OA023", "管理员不能注销");
    MCode OA024 = oa("OA024", "登录失败");
    MCode OA025 = oa("OA025", "超级管理员");
    MCode OA026 = oa("OA026", "普通管理员");
    MCode OA027 = oa("OA027", "普通用户");
    MCode OA028 = oa("OA028", "未知来源");
    MCode OA029 = ps("OA029", "当前组织被逐级审批使用，不可调整层级");
    
    //oauth
    MCode PS001 = ps("PS001", "此记录与[{0}]关联引用，不允许被删除");
    MCode PS003 = ps("PS003", "组织");
    MCode PS004 = ps("PS004", "岗位");
    MCode PS005 = ps("PS005", "用户");
    MCode PS006 = ps("PS006", "角色");
    MCode PS007 = ps("PS007", "账号不能为空");
    MCode PS008 = ps("PS008", "姓名不能为空");
    MCode PS009 = ps("PS009", "用户额度已达到上限");
    MCode PS010 = ps("PS010", "您的权限发生变更，请刷新界面！");
    MCode PS011 = ps("PS011", "密码已变更，请重新登录");
    MCode PS012 = ps("PS012", "类型不能为空");
    MCode PS013 = ps("PS013", "当前机构Id不能与父机构Id相同");
    MCode PS014 = ps("PS014", "该应用已禁用");
    MCode PS015 = ps("PS015", "无法设置当前用户为分级管理员");
    MCode PS016 = ps("PS016", "无法设置超管为分级管理员");
    MCode PS017 = ps("PS017", "无法设置当前用户操作权限");
    MCode PS018 = ps("PS018", "解绑失败");
    MCode PS019 = ps("PS019", "第三方登录未配置");
    MCode PS020 = ps("PS020", "性别不能为空");
    MCode PS021 = ps("PS021", "无法禁用管理员用户");
    MCode PS022 = ps("PS022", "管理员只能修改自己，不能修改其他管理员");
    MCode PS023 = ps("PS023", "无法修改管理员账户");
    MCode PS024 = ps("PS024", "直属主管不能是自己");
    MCode PS025 = ps("PS025", "直属主管不能是我的下属用户");
    MCode PS026 = ps("PS026", "无法删除管理员账户");
    MCode PS027 = ps("PS027", "此用户为某部门主管，无法删除");
    MCode PS028 = ps("PS028", "此用户有下属，无法删除");
    MCode PS029 = ps("PS029", "无法修改管理员账户状态");
    MCode PS030 = ps("PS030", "用户信息已变更，请重新登录");
    MCode PS031 = ps("PS031", "该应用已删除");
    MCode PS032 = ps("PS032", "无本应用权限!");
    MCode PS033 = ps("PS033", "工作交接成功!");
    MCode PS034 = ps("PS034", "工作交接无法转移给管理员");
    MCode PS035 = ps("PS035", "工作交接无法转移给本人");
    MCode PS036 = ps("PS036", "该组织限制{0}级，已达上限");
    MCode PS037 = ps("PS037", "下级组织不支持当前选中的组织类型");
    MCode PS038 = ps("PS038", "该岗位限制{0}级，已达上限");
    MCode PS039 = ps("PS039", "无本应用后台权限!");
    MCode PS040 = ps("PS040", "该{0}下存在用户，不可删除");
    MCode PS041 = ps("PS041", "当前岗位被逐级审批使用，不可调整层级");
    MCode PS042 = ps("PS042", "请先选择交接内容");
    MCode PS043 = ps("PS043", "交接人不能为空");
    MCode PS044 = ps("PS044", "应用交接人不能为空");
    
    /**
     * 数据库
     */
    // @formatter:off
    MCode DB001 = db("DB001", "数据类型编码不符合标准（请注意大小写）。MySQL , SQLServer , Oracle , DM , KingbaseES , PostgreSQL");
    // @formatter:on
    MCode DB002 = db("DB002", "请检查 1、连接信息 2、网络通信 3、数据库服务启动状态。 详情：{0}");
    MCode DB003 = db("DB003", "通过url找不到对应数据库");
    MCode DB004 = db("DB004", "查询结果集为空。");
    MCode DB005 = db("DB005", "未找到对应数据库类型:{0}({1})");
    MCode DB006 = db("DB006", "未找到对应数据类型转换");
    MCode DB007 = db("DB007", "导入表名存在重复");
    MCode DB008 = db("DB008", "建表数据与当前操作数据库不匹配: {0} -> {1}");
    MCode DB009 = db("DB009", "未找到表信息: {0}");
    MCode DB010 = db("DB010", "数据库{0}，未找到此表:{1}");
    MCode DB011 = db("DB011", "联合主键类缺少“{0}”字段值");
    MCode DB012 = db("DB012", "表示对应获取数值失败");
    MCode DB013 = db("DB013", "目前还未支持{0}数据类型：{1}");
    MCode DB014 = db("DB014", "表 [{0}]中字段 [{1}] 为主键，不允许数据类型 [{2}]");
    MCode DB015 = db("DB015", "未找到字段SQL语句");
    MCode DB016 = db("DB016", "没有初始字段");
    MCode DB017 = db("DB017", "sql异常：{0}");
    MCode DB018 = db("DB018", "请在数据库中添加对应的数据表");
    MCode DB019 = db("DB019", "添加失败");
    
    MCode DB020 = db("DB020", "数据库类型已存在");
    MCode DB021 = db("DB021", "数据类型已存在");
    MCode DB022 = db("DB022", "请输入合理的数据类型");
    MCode DB023 = db("DB023", "数据类型已被引用，不可删除");
    MCode DB024 = db("DB024", "输入的SQL语法错误");
    MCode DB025 = db("DB025", "描述已存在");
    
    /*== 系统自带表 DB1 ==*/
    
    MCode DB101 = db("DB101", "系统自带表,不允许被删除");
    MCode DB102 = db("DB102", "系统自带表,不允许被编辑");
    
    /*== 表已经被使用 DB2 ==*/
    
    MCode DB201 = db("DB201", "表已经被使用,不允许被删除");
    MCode DB202 = db("DB202", "表已经被使用,不允许被编辑");
    
    /*== 数据库连接问题 ==*/
    
    MCode DB301 = db("DB301", "数据库连接成功");
    MCode DB302 = db("DB302", "数据库连接失败");
    
    /**
     * 工作流相关错误码
     */
    MCode WF001 = wf("WF001", "审核成功");
    MCode WF002 = wf("WF002", "退回成功");
    MCode WF003 = wf("WF003", "转办成功");
    MCode WF004 = wf("WF004", "加签成功");
    MCode WF005 = wf("WF005", "当前流程被退回，无法撤回流程");
    MCode WF006 = wf("WF006", "流程已撤回，不能重复操作");
    MCode WF007 = wf("WF007", "撤回失败,转向数据无法撤回");
    MCode WF008 = wf("WF008", "撤回成功");
    MCode WF009 = wf("WF009", "功能流程不能终止");
    MCode WF010 = wf("WF010", "指派成功");
    MCode WF011 = wf("WF011", "批量操作完成");
    MCode WF012 = wf("WF012", "该流程不能操作");
    MCode WF013 = wf("WF013", "复活成功");
    MCode WF014 = wf("WF014", "变更成功");
    MCode WF015 = wf("WF015", "挂起成功");
    MCode WF016 = wf("WF016", "恢复成功");
    MCode WF017 = wf("WF017", "委托人和被委托人相同，委托失败");
    MCode WF018 = wf("WF018", "操作失败，同一时间内有相同流程的委托");
    MCode WF019 = wf("WF019", "操作失败，同一时间内有相同流程，不能相互委托");
    MCode WF020 = wf("WF020", "功能流程不能删除");
    MCode WF021 = wf("WF021", "不能删除");
    MCode WF022 = wf("WF022", "催办成功");
    MCode WF023 = wf("WF023", "未找到催办人");
    MCode WF024 = wf("WF024", "该功能已被流程引用，请重新选择关联功能");
    MCode WF025 = wf("WF025", "启用失败，流程未设计");
    MCode WF026 = wf("WF026", "启用成功");
    MCode WF027 = wf("WF027", "禁用成功");
    MCode WF028 = wf("WF028", "该版本内有工单任务流转，无法删除");
    MCode WF029 = wf("WF029", "您没有发起该流程的权限");
    MCode WF030 = wf("WF030", "表单未找到");
    MCode WF031 = wf("WF031", "已审核完成");
    MCode WF032 = wf("WF032", "冻结不能操作");
    MCode WF033 = wf("WF033", "转向节点不存在或配置错误");
    MCode WF034 = wf("WF034", "转向失败，转向节点未审批");
    MCode WF035 = wf("WF035", "退回至您的审批，不能再发起退回");
    MCode WF036 = wf("WF036", "流程已处理，无法撤回");
    MCode WF037 = wf("WF037", "当前流程包含子流程，无法撤回");
    MCode WF038 = wf("WF038", "子流程无法撤回");
    MCode WF039 = wf("WF039", "下一节点为选择分支无法批量审批");
    MCode WF040 = wf("WF040", "条件流程包含候选人无法批量通过");
    MCode WF041 = wf("WF041", "该流程工单已终止");
    MCode WF042 = wf("WF042", "该流程工单已撤回");
    MCode WF043 = wf("WF043", "该节点没有数据,无法复活");
    MCode WF044 = wf("WF044", "此流程不支持变更");
    MCode WF045 = wf("WF045", "当前节点有子流程无法变更");
    MCode WF046 = wf("WF046", "退回节点包含子流程，退回失败");
    MCode WF047 = wf("WF047", "当前节点未审批，不能退回");
    MCode WF048 = wf("WF048", "流程处于挂起状态，不可操作");
    MCode WF049 = wf("WF049", "当前流程正在运行不能删除");
    MCode WF050 = wf("WF050", "已被挂起不能删除");
    MCode WF051 = wf("WF051", "没有删除权限");
    MCode WF052 = wf("WF052", "主版本没有内容");
    MCode WF053 = wf("WF053", "流程没有启用");
    MCode WF054 = wf("WF054", "流程编码不能重复");
    MCode WF055 = wf("WF055", "流程表单不一致，请重新选择");
    MCode WF056 = wf("WF056", "该流程由在线开发生成的，无法直接删除，请在功能设计中删除相关功能");
    MCode WF057 = wf("WF057", "该流程内工单任务流转未结束，无法删除");
    MCode WF058 = wf("WF058", "当前流程正在运行不能重复提交");
    MCode WF059 = wf("WF059", "流程自动发起审批失败");
    MCode WF060 = wf("WF060", "驳回节点不能是子流程");
    MCode WF061 = wf("WF061", "下一节点无审批人员请联系管理员");
    MCode WF062 = wf("WF062", "表单已被引用，请重新选择");
    MCode WF063 = wf("WF063", "流程已发起，无法删除");
    MCode WF064 = wf("WF064", "任务不存在,或者已处理");
    MCode WF065 = wf("WF065", "拒绝成功");
    MCode WF066 = wf("WF066", "同意成功");
    MCode WF067 = wf("WF067", "协办成功");
    MCode WF068 = wf("WF068", "协办保存成功");
    MCode WF069 = wf("WF069", "减签成功");
    MCode WF070 = wf("WF070", "撤销成功");
    MCode WF071 = wf("WF071", "最后一条数据不能删除");
    MCode WF072 = wf("WF072", "启用版本不能删除");
    MCode WF073 = wf("WF073", "归档版本不能删除");
    MCode WF074 = wf("WF074", "暂停成功");
    MCode WF075 = wf("WF075", "条件不满足无法流转");
    MCode WF076 = wf("WF076", "节点不存在");
    MCode WF077 = wf("WF077", "流程无法撤回");
    MCode WF078 = wf("WF078", "流程未同意，无法撤销");
    MCode WF079 = wf("WF079", "归档异常");
    MCode WF080 = wf("WF080", "选择的数据不能退签");
    MCode WF081 = wf("WF081", "无法加签");
    MCode WF082 = wf("WF082", "无法减签");
    MCode WF083 = wf("WF083", "无法退回");
    MCode WF084 = wf("WF084", "无法转审");
    MCode WF085 = wf("WF085", "无法协办");
    MCode WF086 = wf("WF086", "无法批量审批");
    MCode WF087 = wf("WF087", "经办未签收");
    MCode WF088 = wf("WF088", "经办未开始办理");
    MCode WF089 = wf("WF089", "流程发布失败");
    MCode WF090 = wf("WF090", "流程发布失败");
    MCode WF091 = wf("WF091", "流程提交失败");
    MCode WF092 = wf("WF092", "获取引擎当前任务失败");
    MCode WF093 = wf("WF093", "流程删除失败");
    MCode WF094 = wf("WF094", "获取出线集合失败");
    MCode WF095 = wf("WF095", "获取线之后的任务节点失败");
    MCode WF096 = wf("WF096", "获取下一级任务节点集合失败");
    MCode WF097 = wf("WF097", "获取上一级任务节点集合失败");
    MCode WF098 = wf("WF098", "任务完成失败");
    MCode WF099 = wf("WF099", "获取流程实例失败");
    MCode WF100 = wf("WF100", "获取未经过的节点失败");
    MCode WF101 = wf("WF101", "获取节点的后续节点失败");
    MCode WF102 = wf("WF102", "获取可回退的节点失败");
    MCode WF103 = wf("WF103", "退回失败");
    MCode WF104 = wf("WF104", "节点跳转失败");
    MCode WF105 = wf("WF105", "补偿失败");
    MCode WF106 = wf("WF106", "不能加签给自己");
    MCode WF107 = wf("WF107", "不能转审给自己");
    MCode WF108 = wf("WF108", "不能协办给自己");
    MCode WF109 = wf("WF109", "必须保留一名加签人员");
    MCode WF110 = wf("WF110", "审批异常无法撤销");
    MCode WF111 = wf("WF111", "所选流程包含条件候选人");
    MCode WF112 = wf("WF112", "选择的数据对应流程已暂停");
    MCode WF113 = wf("WF113", "已被暂停不能删除");
    MCode WF114 = wf("WF114", "流程处于暂停状态，不可操作");
    MCode WF115 = wf("WF115", "流程已受理，无法删除");
    MCode WF116 = wf("WF116", "不能加签给委托人");
    MCode WF117 = wf("WF117", "不能转审给委托人");
    MCode WF118 = wf("WF118", "不能协办给委托人");
    MCode WF119 = wf("WF119", "设置了流转条件，无法批量审批");
    MCode WF120 = wf("WF120", "下一节点审批异常，无法批量审批");
    MCode WF121 = wf("WF121", "子流程自动发起审批失败");
    MCode WF122 = wf("WF122", "流程不存在");
    MCode WF123 = wf("WF123", "流程处于终止状态，不可操作");
    MCode WF124 = wf("WF124", "该流程已发起数据，无法删除!");
    MCode WF125 = wf("WF125", "您没有发起委托流程");
    MCode WF126 = wf("WF126", "撤销流程不能转审");
    MCode WF127 = wf("WF127", "撤销流程不能退回");
    MCode WF128 = wf("WF128", "该用户已审批，请重新打开界面");
    MCode WF129 = wf("WF129", "委托人已无该流程权限");
    MCode WF130 = wf("WF130", "管理员不能新建委托/代理");
    MCode WF131 = wf("WF131", "不能选择admin");
    MCode WF132 = wf("WF132", "已有人接受，不可编辑");
    MCode WF133 = wf("WF133", "流转条件不满足，无法发起审批");
    MCode WF134 = wf("WF134", "第一个审批节点设置候选人，无法发起审批");
    MCode WF135 = wf("WF135", "第一个审批节点异常，无法发起审批");
    MCode WF136 = wf("WF136", "找不到发起人，发起失败");
    MCode WF137 = wf("WF137", "代理人和被代理人相同，代理失败");
    MCode WF138 = wf("WF138", "存在未签收的数据，无法关闭");
    MCode WF139 = wf("WF139", "该流程已触发了任务，无法删除");
    MCode WF140 = wf("WF140", "该流程已下架");
    MCode WF141 = wf("WF141", "存在待办理的数据，无法关闭");
    MCode WF142 = wf("WF142", "流程引擎异常");
    MCode WF143 = wf("WF143", "已到达加签限制层级，无法再加签");
    MCode WF144 = wf("WF144", "操作失败，同一时间内有相同流程的代理");
    MCode WF145 = wf("WF145", "操作失败，同一时间内有相同流程，不能相互代理");
    MCode WF146 = wf("WF146", "该任务流程已下架");
    MCode WF147 = wf("WF147", "发起节点设置了选择分支，无法发起审批");
    MCode WF148 = wf("WF148", "办理成功");
    MCode WF149 = wf("WF149", "不能转办给自己");
    MCode WF150 = wf("WF150", "不能转办给委托人");
    MCode WF151 = wf("WF151", "无法转办");
    MCode WF152 = wf("WF152", "转审成功");
    MCode WF153 = wf("WF153", "未找到上级审批人，请联系管理员");
    MCode WF154 = wf("WF154", "不支持退回至外部节点");
    MCode WF155 = wf("WF155", "该流程无权限操作");
    MCode WF156 = wf("WF156", "同步触发发起流程审批中，无法撤回");
    MCode WF157 = wf("WF157", "为同步触发发起流程不能删除");
    MCode WF158 = wf("WF158", "同步触发发起流程审批中,无法操作");
    MCode WF159 = wf("WF159", "流转条件不满足，触发失败");
    MCode WF160 = wf("WF160", "不支持退回至决策流程");
    /**
     * 在线开发相关错误码
     */
    /*=========1-错误提示=========*/
    
    MCode VS401 = vs("VS401", "该模板内表单内容为空，无法");
    MCode VS402 = vs("VS402", "该模板内列表内容为空，无法");
    MCode VS403 = vs("VS403", "该功能未配置流程不可用");
    MCode VS404 = vs("VS404", "单行输入不能重复");
    MCode VS405 = vs("VS405", "当前表单原数据已被调整，请重新进入该页面编辑并提交数据");
    MCode VS406 = vs("VS406", "该功能配置的流程处于停用");
    MCode VS407 = vs("VS407", "表头名称不可更改，表头行不能删除");
    MCode VS408 = vs("VS408", "请至少选择一个数据表");
    MCode VS409 = vs("VS409", "未找到主表信息");
    MCode VS410 = vs("VS410", "请导入对应功能的json文件");
    MCode VS411 = vs("VS411", "已存在相同功能");
    MCode VS412 = vs("VS412", "该表单已删除");
    MCode VS413 = vs("VS413", "应用不能为空");
    MCode VS414 = vs("VS414", "门户数据信息存在重复");
    MCode VS415 = vs("VS415", "该门户已删除");
    //base
    MCode VS001 = vs("VS001", "同步到流程时，{0}");
    MCode VS002 = vs("VS002", "发布失败，流程未设计！");
    MCode VS003 = vs("VS003", "无表生成有表失败");
    MCode VS004 = vs("VS004", "发布");
    MCode VS005 = vs("VS005", "预览");
    MCode VS006 = vs("VS006", "下载");
    MCode VS007 = vs("VS007", "同步成功");
    MCode VS008 = vs("VS008", "回滚失败,暂无线上版本");
    MCode VS009 = vs("VS009", "参数解析错误！");
    MCode VS010 = vs("VS010", "无效链接");
    MCode VS011 = vs("VS011", "密码错误");
    MCode VS012 = vs("VS012", "未找到该功能表单");
    MCode VS013 = vs("VS013", "未开启表单外链！");
    MCode VS014 = vs("VS014", "下载链接已失效");
    MCode VS015 = vs("VS015", "字段不能为空");
    MCode VS016 = vs("VS016", "路径错误");
    MCode VS017 = vs("VS017", "集成助手被禁用");
    MCode VS018 = vs("VS018", "表规范名称不能重复");
    MCode VS019 = vs("VS019", "规范名称不能使用系统关键字或JAVA关键字");
    MCode VS020 = vs("VS020", "字段规范名称不能重复");
    MCode VS021 = vs("VS021", "“{0}”命名不符合规范");
    MCode VS022 = vs("VS022", "主键策略:[雪花ID],表[ {0} ]主键设置不支持!");
    MCode VS023 = vs("VS023", "主键策略:[自增ID],表[ {0} ]主键设置不支持!");
    MCode VS024 = vs("VS024", "表单不存在或者未发布！");
    MCode VS025 = vs("VS025", "未获取到流程发起人");
    MCode VS026 = vs("VS026", "规范名称前两字母必须小写");
    MCode VS027 = vs("VS027", "自动生成的[{0}]超出长度，提交失败！");
    MCode VS028 = vs("VS028", "视图最多新建5个");
    MCode VS029 = vs("VS029", "设置视图主键后才能正常使用");
    
    MCode VS030 = vs("VS030", "只能由字母、数字、下划线组成，且不能以数字开头");
    MCode VS031 = vs("VS031", "最大长度不超过30个字符");
    MCode VS032 = vs("VS032", "数据库表名已存在");
    MCode VS033 = vs("VS033", "{0}超出条数限制");
    
    /**
     * 网关
     */
    MCode GT101 = gt("GT101", "成功");
    MCode GT102 = gt("GT102", "失败");
    MCode GT103 = gt("GT103", "验证错误");
    MCode GT104 = gt("GT104", "异常");
    MCode GT105 = gt("GT105", "登录过期,请重新登录");
    MCode GT106 = gt("GT106", "您的帐号在其他地方已登录,被强制踢出");
    MCode GT107 = gt("GT107", "Token验证失败");
    MCode GT108 = gt("GT108", "请求超过最大数");
    MCode GT109 = gt("GT109", "权限异常");
    /**
     * 调度
     */
    MCode SC001 = schedule("SC001", "操作失败，任务不存在");
    
    /**
     * admin exception
     */
    MCode AD101 = msg("AD101", "接口无法访问");
    MCode AD102 = msg("AD102", "系统异常");
    MCode AD103 = msg("AD103", "操作过于频繁");
    MCode AD104 = msg("AD104", "没有访问权限，请联系管理员授权");
    MCode AD105 = msg("AD105", "认证失败，无法访问系统资源");
    MCode AD106 = msg("AD106", "无效内部认证，无法访问系统资源");
    
    /**
     * extend
     */
    MCode ETD101 = msg("ETD101", "操作失败，原文件不存在");
    MCode ETD102 = msg("ETD102", "找不到父级");
    MCode ETD103 = msg("ETD103", "不能移动到自己的文件夹");
    MCode ETD104 = msg("ETD104", "未能找到此订单");
    MCode ETD105 = msg("ETD105", "新建成功10000条数据");
    MCode ETD106 = msg("ETD106", "获取失败");
    MCode ETD107 = msg("ETD107", "账户认证错误");
    MCode ETD108 = msg("ETD108", "你还没有设置邮件的帐户");
    MCode ETD109 = msg("ETD109", "文件导出失败");
    MCode ETD110 = msg("ETD110", "文件格式不正确");
    MCode ETD111 = msg("ETD111", "文件找不到");
    MCode ETD112 = msg("ETD112", "此记录被关联引用,不允许被删除");
    MCode ETD113 = msg("ETD113", "防止恶意创建过多数据");
    MCode ETD114 = msg("ETD114", "保存失败，请重新登陆");
    MCode ETD115 = msg("ETD115", "请输入预览的url");
    MCode ETD116 = msg("ETD116", "请选择正确的预览方式");
    MCode ETD117 = msg("ETD117", "数据超过1000条");
    /**
     * form
     */
    MCode FM001 = msg("FM001", "未找到接口");
    MCode FM002 = msg("FM002", "表单信息不存在");
    MCode FM003 = msg("FM003", "子表重复");
    MCode FM004 = msg("FM004", "已到达该模板复制上限，请复制源模板!");
    MCode FM005 = msg("FM005", "该表单已被流程引用，无法删除！");
    MCode FM006 = msg("FM006", "该表单未发布，无法回滚表单内容");
    MCode FM007 = msg("FM007", "该模板内表单内容为空，无法发布");
    MCode FM008 = msg("FM008", "该功能未导入流程表单");
    MCode FM009 = msg("FM009", "流程未设计，请先设计流程！");
    MCode FM010 = msg("FM010", "该功能流程处于停用状态！");
    MCode FM011 = msg("FM011", "表[{0}]无主键!");
    MCode FM012 = msg("FM012", "主键策略:{0}，与表[{1}]主键策略不一致!");
    MCode FM013 = msg("FM013", "表新增错误:{0}");
    MCode FM014 = msg("FM014", "该表单已生成菜单不可删除");
    
    /**
     * message的消息提示
     */
    MCode MSERR101 = msg("MSERR101", "发送失败，失败原因：SMTP服务为空");
    MCode MSERR102 = msg("MSERR102", "发送失败，失败原因：发件人邮箱为空");
    MCode MSERR103 = msg("MSERR103", "发送失败，失败原因：发件人密码为空");
    MCode MSERR104 = msg("MSERR104", "发送失败，失败原因：接收人为空");
    MCode MSERR105 = msg("MSERR105", "发送失败。失败原因：{0}的邮箱账号格式有误！");
    MCode MSERR106 = msg("MSERR106", "发送失败。失败原因：{0}的邮箱账号为空！");
    MCode MSERR107 = msg("MSERR107", "发送失败。失败原因：接收人对应的邮箱全部为空");
    MCode MSERR108 = msg("MSERR108", "发送失败。失败原因：{0}");
    MCode MSERR109 = msg("MSERR109", "连接成功");
    MCode MSERR110 = msg("MSERR110", "连接失败。失败原因：{0}");
    MCode MSERR111 = msg("MSERR111", "已发送");
    MCode MSERR112 = msg("MSERR112", "内容不能包含<符号");
    MCode MSERR113 = msg("MSERR113", "暂无未读消息");
    MCode MSERR114 = msg("MSERR114", "自定义模板编码不能使用系统模板编码规则");
    MCode MSERR115 = msg("MSERR115", "创建失败，存在多个标题参数");
    MCode MSERR116 = msg("MSERR116", "创建失败，不存在标题参数");
    MCode MSERR117 = msg("MSERR117", "更新失败，存在多个标题参数");
    MCode MSERR118 = msg("MSERR118", "更新失败，不存在标题参数");
    MCode MSERR119 = msg("MSERR119", "请先前往集成中心同步设置，配置钉钉账号");
    MCode MSERR120 = msg("MSERR120", "请先前往集成中心同步设置，配置企业微信账号");
    MCode MSERR121 = msg("MSERR121", "配置模板无数据，无法测试");
    MCode MSERR122 = msg("MSERR122", "请先前往集成中心同步设置，配置飞书账号");
    MCode MSERR123 = msg("MSERR123", "消息模板重复，请重新选择");
    
    MCode MSERR124 = msg("MSERR124", "此记录与“{0}通知”关联引用，不允许被禁用");
    MCode MSERR125 = msg("MSERR125", "此记录与“{0}通知”关联引用，不允许被删除");
    MCode MSERR126 = msg("MSERR126", "流程");
    MCode MSERR127 = msg("MSERR127", "日程");
    MCode MSERR128 = msg("MSERR128", "公告");
    
    /********************
     * system
     ********************/
    MCode SYS001 = sys("SYS001", "区域编码不能重复");
    MCode SYS002 = sys("SYS002", "删除失败，当前有子节点数据");
    MCode SYS003 = sys("SYS003", "单据已经被使用,不允许被删除");
    MCode SYS004 = sys("SYS004", "清理成功");
    MCode SYS005 = sys("SYS005", "接口创建成功");
    MCode SYS006 = sys("SYS006", "当前SQL含有敏感字:{0}");
    MCode SYS007 = sys("SYS007", "接口请求成功");
    MCode SYS008 = sys("SYS008", "接口不符合规范");
    MCode SYS009 = sys("SYS009", "变量名不能包含敏感字符");
    MCode SYS010 = sys("SYS010", "变量名已存在");
    MCode SYS011 = sys("SYS011", "数据库连接不能相同");
    MCode SYS012 = sys("SYS012", "请检查，同一数据库下无法同步数据");
    MCode SYS013 = sys("SYS013", "同步失败:{0}");
    MCode SYS014 = sys("SYS014", "字典类型下面有字典值禁止删除");
    MCode SYS015 = sys("SYS015", "模板不存在");
    MCode SYS016 = sys("SYS016", "当前目录存在数据,不能修改类型");
    MCode SYS017 = sys("SYS017", "删除失败，请先删除子菜单");
    MCode SYS018 = sys("SYS018", "当前导入菜单为{0}端菜单，请在对应模块下导入！");
    MCode SYS019 = sys("SYS019", "请在顶级节点下创建目录后再进行菜单导入");
    MCode SYS020 = sys("SYS020", "该字段在方案{0}中已被使用");
    MCode SYS021 = sys("SYS021", "修改失败，该方案不允许编辑");
    MCode SYS022 = sys("SYS022", "编码错误");
    MCode SYS023 = sys("SYS023", "请求发生错误！");
    MCode SYS024 = sys("SYS024", "获取不到数据！");
    MCode SYS025 = sys("SYS025", "获取企业微信access_token失败");
    MCode SYS026 = sys("SYS026", "正在进行同步，请稍后再试");
    MCode SYS027 = sys("SYS027", "请先从企业微信同步部门到本地");
    MCode SYS028 = sys("SYS028", "请先从钉钉同步部门到本地");
    
    MCode SYS029 = sys("SYS029", "验证码位数不能大于6");
    MCode SYS030 = sys("SYS030", "验证码位数不能小于3");
    MCode SYS031 = sys("SYS031", "测试发送消息的连接失败：{0}");
    MCode SYS032 = sys("SYS032", "测试发送消息连接成功");
    MCode SYS033 = sys("SYS033", "测试连接失败：{0}");
    MCode SYS034 = sys("SYS034", "测试组织同步连接成功");
    MCode SYS035 = sys("SYS035", "测试连接类型错误");
    MCode SYS036 = sys("SYS036", "测试钉钉连接失败：");
    MCode SYS037 = sys("SYS037", "测试连接成功");
    MCode SYS038 = sys("SYS038", "表信息抽取异常");
    MCode SYS039 = msg("SYS039", "删除失败，请先删除该应用下的菜单和门户");
    MCode SYS040 = msg("SYS040", "删除失败，请先删除该应用下的菜单");
    MCode SYS041 = msg("SYS041", "删除失败，请先删除该应用下的门户");
    MCode SYS042 = msg("SYS042", "该日程已被删除");
    MCode SYS043 = msg("SYS043", "最后一条数据不能删除");
    MCode SYS044 = msg("SYS044", "启用版本不能删除");
    MCode SYS045 = msg("SYS045", "归档版本不能删除");
    MCode SYS046 = msg("SYS046", "数据集不能重名");
    MCode SYS047 = msg("SYS047", "SQL语句仅支持查询语句");
    MCode SYS048 = msg("SYS048", "SQL语句需带上@formId条件");
    MCode SYS049 = msg("SYS049", "正在进行同步,请稍等");
    MCode SYS050 = msg("SYS050", "只能输入字母、数字、点、横线和下划线，且以字母开头");
    MCode SYS051 = msg("SYS051", "翻译标记不能重复");
    MCode SYS052 = msg("SYS052", "翻译语言至少填写一项");
    MCode SYS053 = sys("SYS053", "获取钉钉access_token失败");
    MCode SYS054 = sys("SYS054", "数据连接不正确");
    
    /**
     * 应用
     */
    MCode SYS101 = sys("SYS101", "更新失败，主系统不允许禁用");
    MCode SYS102 = sys("SYS102", "主系统不允许删除");
    MCode SYS103 = sys("SYS103", "系统在审批常用语中被使用，不允许删除");
    MCode SYS104 = sys("SYS104", "更新失败，主系统不允许修改编码");
    MCode SYS105 = sys("SYS105", "常用语已存在");
    MCode SYS106 = sys("SYS106", "置顶成功");
    MCode SYS107 = sys("SYS107", "取消成功");
    MCode SYS108 = sys("SYS108", "置顶失败，最多置顶3个应用");
    
    /**
     * 数据接口
     */
    MCode SYS121 = sys("SYS121", "接口暂只支持HTTP和HTTPS方式");
    MCode SYS122 = sys("SYS122", "接口请求失败");
    MCode SYS123 = sys("SYS123", "接口请求失败, JS调用失败,错误：{0}");
    MCode SYS124 = sys("SYS124", "验证请求超时");
    MCode SYS125 = sys("SYS125", "appSecret错误");
    MCode SYS126 = sys("SYS126", "appId使用期限已到期");
    MCode SYS127 = sys("SYS127", "appId参数错误");
    
    MCode SYS128 = sys("SYS128", "{0}不能使用系统、开发语言及数据库关键字命名");
    MCode SYS129 = sys("SYS129", "当前数据源不支持全连接");
    
    MCode SYS130 = sys("SYS130", "标题不能为空");
    MCode SYS131 = sys("SYS131", "结束时间必须晚于开始时间");
    MCode SYS132 = sys("SYS132", "结束重复必须晚于开始时间");
    
    MCode SYS133 = sys("SYS133", "请先设置数据接口的字段列表！");
    
    MCode SYS134 = sys("SYS134", "至少选择一个用户");
    MCode SYS135 = sys("SYS135", "该{0}已达用户限制个数");
    MCode SYS136 = sys("SYS136", "该{0}已达权限限制个数");
    MCode SYS137 = sys("SYS137", "用户冲突，互斥修改失败");
    MCode SYS138 = sys("SYS138", "用户冲突，先决修改失败");
    MCode SYS139 = sys("SYS139", "部分添加成功");
    MCode SYS140 = sys("SYS140", "互斥对象不能是自己");
    MCode SYS141 = sys("SYS141", "先决对象不能是自己");
    MCode SYS142 = sys("SYS142", "互斥和先决对象不能是同一个对象");
    MCode SYS143 = sys("SYS143", "先决约束冲突，先决限制1级");
    MCode SYS144 = sys("SYS144", "已达权限上限个数");
    MCode SYS145 = sys("SYS145", "部分添加成功，超出权限基数的未被保存");
    MCode SYS146 = sys("SYS146", "上级{0}不能是自己或下级");
    MCode SYS147 = sys("SYS147", "接口不存在");
    MCode SYS148 = sys("SYS148", "数据服务仅支持POST");
    
    /**
     * AI
     */
    MCode SYS180 = sys("SYS180", "AI功能未配置启用");
    MCode SYS181 = sys("SYS181", "AI结果获取失败, 请稍后再尝试");
    MCode SYS182 = sys("SYS182", "AI请求频率达到限制, 请稍后再尝试");
    MCode SYS183 = sys("SYS183", "OCR路径未配置");
    MCode SYS184 = sys("SYS184", "启用的AI不能删除");
    MCode SYS185 = sys("SYS185", "AI配置错误");
    MCode SYS186 = sys("SYS186", "AI请求异常");
    MCode SYS187 = sys("SYS187", "AI模型连接失败");
    MCode SYS188 = sys("SYS188", "Ai向量存储未配置");
    MCode SYS189 = sys("SYS189", "AI模型向量表名不正确");
    MCode SYS190 = sys("SYS190", "无法AI获取模型向量维度");
    MCode SYS191 = sys("SYS191", "至少需要发送一条消息");
    MCode SYS192 = sys("SYS192", "当前AI平台暂不支持排序接口");
    MCode SYS193 = sys("SYS193", "当前AI平台暂不支持向量接口");
    
    /********************
     * system
     ********************/
    
    static MCode msg(String code, String desc) {
        return new MCode("message", code, desc);
    }
    
    static MCode log(String code, String desc) {
        return new MCode("login", code, desc);
    }
    
    static MCode db(String code, String desc) {
        return new MCode("database", code, desc);
    }
    
    static MCode wf(String code, String desc) {
        return new MCode("workflow", code, desc);
    }
    
    static MCode vs(String code, String desc) {
        return new MCode("visual", code, desc);
    }
    
    static MCode gt(String code, String desc) {
        return new MCode("gateway", code, desc);
    }
    
    static MCode oa(String code, String desc) {
        return new MCode("oauth", code, desc);
    }
    
    static MCode ps(String code, String desc) {
        return new MCode("permission", code, desc);
    }
    
    static MCode schedule(String code, String desc) {
        return new MCode("schedule", code, desc);
    }
    
    static MCode sys(String code, String desc) {
        return new MCode("system", code, desc);
    }
}
