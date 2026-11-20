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
package com.kingcmaioa.exception;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.exception.SaTokenException;
import cn.dev33.satoken.exception.SameTokenInvalidException;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.util.NotTenantPluginHolder;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.entity.LogEntity;
import com.kingcmaioa.service.LogService;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.ReflectionUtil;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.TenantProvider;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.dromara.x.file.storage.core.exception.FileStorageRuntimeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ErrorProperties;
import org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController;
import org.springframework.boot.web.servlet.error.DefaultErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:10
 */
@Slf4j
@RestController
@RestControllerAdvice
public class ResultExceptionHand extends BasicErrorController {
    
    private LogService logService;
    
    private ConfigValueUtil configValueUtil;
    
    public ResultExceptionHand() {
        super(new DefaultErrorAttributes(), new ErrorProperties());
    }
    
    @Autowired
    public void setLogService(LogService logService) {
        this.logService = logService;
    }
    
    @Autowired
    public void setConfigValueUtil(ConfigValueUtil configValueUtil) {
        this.configValueUtil = configValueUtil;
    }
    
    /*==================  通用异常处理  ==================*/
    
    /**
     * 简单异常处理, 返回错误消息
     */
    @ExceptionHandler(value = {ImportException.class, DataException.class, EncryptFailException.class})
    public ActionResult<Object> simpleException(Exception e) {
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), e.getMessage());
    }
    
    /**
     * 简单异常处理, 返回错误消息, 记录日志
     */
    //    @ExceptionHandler(value = {})
    public ActionResult<Object> simpleException2(Exception e) {
        printLog(e, null, 4);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), e.getMessage());
    }
    
    /**
     * 简单异常处理, 返回错误消息, 控制台输出简单日志
     */
    //    @ExceptionHandler(value = {})
    public ActionResult<Object> simpleException3(Exception e) {
        printLogLocal(e, null, false);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), e.getMessage());
    }
    
    /**
     * 简单异常处理, 返回错误消息, 记录日志, 控制台输出简单日志
     */
    //    @ExceptionHandler(value = {})
    public ActionResult<Object> simpleException4(Exception e) {
        printLogLocal(e, null, false);
        printLog(e, null, 4);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), e.getMessage());
    }
    
    /**
     * 简单异常处理, 隐藏错误消息
     */
    //    @ExceptionHandler(value = {})
    public ActionResult<Object> simpleException11(Exception e) {
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), MsgCode.AD102.get());
    }
    
    /**
     * 简单异常处理, 隐藏错误消息, 记录日志
     */
    //    @ExceptionHandler(value = {})
    public ActionResult<Object> simpleException12(Exception e) {
        printLog(e, null, 4);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), MsgCode.AD102.get());
    }
    
    /**
     * 简单异常处理, 隐藏错误消息, 控制台输出简单日志
     */
    @ExceptionHandler(value = {MethodArgumentNotValidException.class, FileStorageRuntimeException.class})
    public ActionResult<Object> simpleException13(Exception e) {
        printLogLocal(e, null, false);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), MsgCode.AD102.get());
    }
    
    /**
     * 简单异常处理, 隐藏错误消息, 记录日志, 控制台输出简单日志
     */
    @ExceptionHandler(value = {ServletException.class, WxErrorException.class})
    public ActionResult<Object> simpleException14(Exception e) {
        printLogLocal(e, null, false);
        printLog(e, null, 4);
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), MsgCode.AD102.get());
    }
    
    /*==================  通用异常处理  ==================*/
    
    @ExceptionHandler(value = LoginException.class)
    public ActionResult<Object> loginException(LoginException e) {
        String msg = e.getMessage();
        if ("租户不存在".equals(msg)) {
            msg = MsgCode.LOG101.get();
        }
        ActionResult<Object> result = ActionResult.fail(ActionResultCode.FAIL.getCode(), msg);
        result.setData(e.getData());
        return result;
    }
    
    /**
     * 租户数据库异常
     *
     */
    @ExceptionHandler(value = {TenantDatabaseException.class, TenantInvalidException.class})
    public ActionResult<String> tenantDatabaseException(TenantInvalidException e) {
        String msg;
        if (e.getMessage() == null) {
            if (configValueUtil.getMultiTenancyUrl().contains("https")) {
                // https 官网提示
                msg = MsgCode.LOG109.get();
            } else {
                msg = MsgCode.LOG110.get();
            }
        } else {
            msg = e.getMessage();
        }
        if (e.getLogMsg() != null) {
            log.error(e.getLogMsg());
        }
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), msg);
    }
    
    @ExceptionHandler(value = WorkFlowException.class)
    public ActionResult<Object> workFlowException(WorkFlowException e) {
        if (e.getCode() == 200) {
            Map<String, Object> map = JsonUtil.stringToMap(e.getMessage());
            return ActionResult.success(map);
        } else {
            if (e.getSuppressed() != null) {
                printLog(e, "系统异常", 4);
            }
            return ActionResult.fail(e.getMessage());
        }
    }
    
    @ExceptionHandler(value = Exception.class)
    public ActionResult<Object> exception(Exception e) {
        log.error("系统异常:{}", e.getMessage(), e);
        printLog(e, "系统异常", 4);
        if (e instanceof ConnectDatabaseException || e.getCause() instanceof ConnectDatabaseException) {
            Throwable t = e;
            if (e.getCause() instanceof ConnectDatabaseException) {
                t = e.getCause();
            }
            return ActionResult.fail(ActionResultCode.FAIL.getCode(), t.getMessage());
        }
        return ActionResult.fail(ActionResultCode.FAIL.getCode(), MsgCode.AD102.get());
    }
    
    /**
     * 权限异常、角色异常
     */
    @ExceptionHandler(value = {NotPermissionException.class, NotRoleException.class})
    public ActionResult<Void> handleNotPermissionException(SaTokenException e) {
        return ActionResult.fail(ActionResultCode.PEIMISSIONEXP.getCode(), MsgCode.AD104.get());
    }
    
    /**
     * 权限异常
     *
     */
    @ExceptionHandler(value = NoPermiLoginException.class)
    public ActionResult<Object> noPermiLoginException(NoPermiLoginException e) {
        ActionResult<Object> result = ActionResult.fail(ActionResultCode.PEIMISSIONEXP.getCode(), e.getMessage());
        result.setData(e.getData());
        return result;
    }
    
    /**
     * 未登录
     */
    @ExceptionHandler(NotLoginException.class)
    public ActionResult<Void> handleNotLoginException(NotLoginException e) {
        return ActionResult.fail(ActionResultCode.SESSIONOVERDUE.getCode(), MsgCode.AD105.get());
    }
    
    /**
     * 无效认证
     */
    @ExceptionHandler(SameTokenInvalidException.class)
    public ActionResult<Void> handleIdTokenInvalidException(SameTokenInvalidException e) {
        return ActionResult.fail(ActionResultCode.SESSIONOVERDUE.getCode(), MsgCode.AD106.get());
    }
    
    private void printLog(Exception e, String msg, int type) {
        try {
            UserInfo userInfo = UserProvider.getUser();
            if (userInfo.getId() == null) {
                log.error(e.getMessage());
                return;
            }
            //接口错误将不会进入数据库切源拦截器需要手动设置
            if (configValueUtil.isMultiTenancy() && TenantHolder.getDatasourceId() == null) {
                try {
                    TenantDataSourceUtil.switchTenant(userInfo.getTenantId());
                } catch (Exception exception) {
                    log.error(e.getMessage());
                    return;
                }
            }
            LogEntity entity = new LogEntity();
            entity.setId(RandomUtil.uuId());
            entity.setUserId(userInfo.getUserId());
            entity.setUserName(userInfo.getUserName() + "/" + userInfo.getUserAccount());
            
            entity.setDescription(msg);
            
            StringBuilder sb = new StringBuilder();
            sb.append(e.toString()).append("\n");
            StackTraceElement[] stackArray = e.getStackTrace();
            for (StackTraceElement element : stackArray) {
                sb.append(element.toString()).append("\n");
            }
            entity.setJsons(sb.toString());
            entity.setRequestUrl(ServletUtil.getRequest().getServletPath());
            entity.setRequestMethod(ServletUtil.getRequest().getMethod());
            entity.setType(type);
            entity.setUserId(userInfo.getUserId());
            // ip
            String ipAddr = IpUtil.getIpAddr();
            entity.setIpAddress(ipAddr);
            entity.setIpAddressName(IpUtil.getIpCity(ipAddr));
            entity.setCreatorTime(new Date());
            UserAgent userAgent = UserAgentUtil.parse(ServletUtil.getUserAgent());
            if (userAgent != null) {
                entity.setPlatForm(userAgent.getPlatform().getName() + " " + userAgent.getOsVersion());
                entity.setBrowser(userAgent.getBrowser().getName() + " " + userAgent.getVersion());
            }
            if (configValueUtil.isMultiTenancy() && StringUtil.isEmpty(TenantHolder.getDatasourceId())) {
                log.error("请求异常， 无登陆租户：{}", ReflectionUtil.toString(entity), e);
            } else {
                logService.save(entity);
            }
        } catch (Exception exception) {
            log.error(exception.getMessage());
        } finally {
            UserProvider.clearLocalUser();
            TenantProvider.clearBaseSystemIfo();
            TenantDataSourceUtil.clearLocalTenantInfo();
            NotTenantPluginHolder.clearNotSwitchFlag();
        }
    }
    
    private void printLogLocal(Exception e, String msg, boolean showDetail) {
        StringBuilder logStr = new StringBuilder("请求错误：");
        List<Object> params = new ArrayList<>();
        UserInfo userInfo = UserProvider.getUser();
        if (userInfo.getUserId() != null) {
            String userName = userInfo.getUserId() + "/" + userInfo.getUserName();
            logStr.append("U[{}]");
            params.add(userName);
        }
        String tenantId = TenantHolder.getDatasourceId();
        if (tenantId != null) {
            logStr.append(", T[{}]");
            params.add(tenantId);
        }
        try {
            String url = SaHolder.getRequest().getRequestPath();
            logStr.append(", L[{}]");
            params.add(url);
        } catch (Exception ex) {
            // 忽略错误
        }
        if (msg != null) {
            logStr.append(", M[{}]");
            params.add(msg);
        }
        Object showError = e;
        if (e != null) {
            if (!showDetail) {
                showError = e.getMessage();
            }
            logStr.append(", E[{}]");
            params.add(showError);
        }
        log.error(logStr.toString(), params.toArray());
        // #region agent log
        try {
            String errMsg = e == null ? "" : String.valueOf(e.getMessage());
            String path = "";
            try {
                path = SaHolder.getRequest().getRequestPath();
            } catch (Exception ignore) {
            }
            if ((errMsg != null && errMsg.contains("No static resource"))
                    || (path != null && path.contains("/api/example/Kcg"))) {
                boolean classPresent = false;
                try {
                    Class.forName("com.kingcmaioa.controller.KcgProductController");
                    classPresent = true;
                } catch (Throwable ignore) {
                }
                String cp = System.getProperty("java.class.path", "");
                boolean exampleOnCp = cp.contains("kingcmaioa-example");
                String payload = "{\"sessionId\":\"7c8548\",\"runId\":\"pre-fix\",\"hypothesisId\":\"A\","
                        + "\"location\":\"ResultExceptionHand.printLogLocal\","
                        + "\"message\":\"KCG No-static-resource diagnostic\","
                        + "\"data\":{\"path\":\"" + String.valueOf(path).replace("\"", "'")
                        + "\",\"errMsg\":\"" + String.valueOf(errMsg).replace("\"", "'")
                        + "\",\"classPresent\":" + classPresent
                        + ",\"exampleOnCp\":" + exampleOnCp
                        + ",\"exType\":\"" + (e == null ? "null" : e.getClass().getName())
                        + "\"},\"timestamp\":" + System.currentTimeMillis() + "}\n";
                java.nio.file.Files.write(
                        java.nio.file.Paths.get("d:\\AI\\kingcmaioa_java_boot_v7.0.0\\kingcmaioa_java_boot_v7.0.0\\debug-7c8548.log"),
                        payload.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                        java.nio.file.StandardOpenOption.CREATE,
                        java.nio.file.StandardOpenOption.APPEND);
            }
        } catch (Throwable ignore) {
        }
        // #endregion
    }
    
    /**
     * 覆盖默认的JSON响应
     */
    @Override
    @RequestMapping
    public ResponseEntity<Map<String, Object>> error(HttpServletRequest request) {
        HttpStatus status = getStatus(request);
        
        if (status == HttpStatus.NOT_FOUND) {
            return new ResponseEntity<>(status);
        }
        return super.error(request);
    }
    
}
