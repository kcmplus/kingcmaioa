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
package com.kingcmaioa.base.controller;

import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.ocr.OcrForm;
import com.kingcmaioa.base.model.ocr.OcrModel;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * ocr解析
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025/7/29 16:58:47
 */
@Slf4j
@Tag(name = "ocr解析", description = "ocr")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/visualdev/ocr")
public class OcrController {
    
    private final ConfigValueUtil configValueUtil;
    
    @Operation(summary = "ocr解析")
    @PostMapping
    public ActionResult<OcrModel> form(@RequestBody OcrForm form) {
        String url = form.getUrl();
        String substring = url.substring(url.lastIndexOf("/") + 1);
        File file = FileUploadUtils.downloadFileToLocal(new FileParameter(FileTypeConstant.ANNEXPIC, substring));
        try (FileInputStream ins = new FileInputStream(file)) {
            byte[] byteArray = IOUtils.toByteArray(ins);
            String str = Base64.getEncoder().encodeToString(byteArray);
            JSONObject body = new JSONObject();
            List<String> list = new ArrayList<>();
            list.add(str);
            body.put("images", list);
            String ocrUrl = configValueUtil.getOcrUrl();
            if (StringUtil.isEmpty(ocrUrl)) {
                return ActionResult.fail(MsgCode.SYS183.get());
            }
            if (ocrUrl.endsWith("/")) {
                ocrUrl = ocrUrl.substring(0, ocrUrl.length() - 1);
            }
            OcrModel ocrModel = OcrModel.get(form.getType());
            ocrModel.extract(ocrUrl, body);
            return ActionResult.success(ocrModel);
        } catch (DataException e) {
            log.error(e.getMessage(), e);
            return ActionResult.fail(e.getMessage());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return ActionResult.fail(MsgCode.FA104.get());
    }
}
