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

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.google.common.collect.Lists;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.PrintDevEntity;
import com.kingcmaioa.base.entity.PrintVersionEntity;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.model.export.PrintExportVo;
import com.kingcmaioa.base.model.print.GlobalConfig;
import com.kingcmaioa.base.model.print.PaginationPrint;
import com.kingcmaioa.base.model.print.PrintDevFormDTO;
import com.kingcmaioa.base.model.print.PrintDevInfoVO;
import com.kingcmaioa.base.model.print.PrintDevUpForm;
import com.kingcmaioa.base.model.print.PrintOption;
import com.kingcmaioa.base.model.print.PrintVersionListVO;
import com.kingcmaioa.base.model.print.SliceConfig;
import com.kingcmaioa.base.model.query.PrintDevDataQuery;
import com.kingcmaioa.base.model.query.PrintDevParam;
import com.kingcmaioa.base.model.vo.PrintDevListVO;
import com.kingcmaioa.base.model.vo.PrintDevVO;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.PrintDevService;
import com.kingcmaioa.base.service.PrintVersionService;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.CodeConst;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.CodeNumService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.FileExport;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.context.RequestContext;
import com.kingcmaioa.util.enums.DictionaryDataEnum;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 打印模板 -控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@Tag(name = "打印模板", description = "print")
@RestController
@RequestMapping("/api/system/printDev")
@RequiredArgsConstructor
public class PrintDevController {
    
    public static final String SYSTEM_SLICE_PAGE_NO = "systemSlicePageNo";
    
    public static final String PRINT_DATA = "printData";
    
    private final PrintDevService printDevService;
    
    private final PrintVersionService versionService;
    
    private final FileExport fileExport;
    
    private final DictionaryDataService dictionaryDataService;
    
    private final UserService userService;
    
    private final CodeNumService codeNumService;
    
    private final SystemService systemService;
    
    /**
     * 多联打印配置
     *
     */
    private static void duoLianDaYin(Map<String, Object> dataMap, ArrayList<Object> list) {
        Map<String, Object> thisData = new HashMap<>(dataMap);
        Map<String, Object> printData = (Map<String, Object>) thisData.get(PRINT_DATA);
        
        GlobalConfig globalConfig = JsonUtil.getJsonToBean(dataMap.get("globalConfig").toString(), GlobalConfig.class);
        List<SliceConfig> sliceConfigList = globalConfig.getSliceConfig();
        List<SliceConfig> newSliceConfigList = sliceConfigList.stream()
                .filter(t -> StringUtil.isNotEmpty(t.getDataSet()) && t.getLimit() != null && t.getLimit() > 0)
                .collect(Collectors.toList());
        //无效配置不处理
        if (CollectionUtils.isEmpty(newSliceConfigList)) {
            list.add(dataMap);
            return;
        }
        if (newSliceConfigList.size() == 1) {
            SliceConfig sliceConfig = newSliceConfigList.get(0);
            List<Object> listOne = (List<Object>) printData.get(sliceConfig.getDataSet());
            if (CollectionUtils.isNotEmpty(listOne)) {
                oneList(list, listOne, sliceConfig, thisData, printData);
            } else {
                printData.put(SYSTEM_SLICE_PAGE_NO, "1-1");
                list.add(dataMap);
            }
        }
        if (newSliceConfigList.size() == 2) {
            SliceConfig sliceConfig1 = newSliceConfigList.get(0);
            SliceConfig sliceConfig2 = newSliceConfigList.get(1);
            List<Object> listOne = (List<Object>) printData.get(sliceConfig1.getDataSet());
            List<Object> listTwo = (List<Object>) printData.get(sliceConfig2.getDataSet());
            if (CollectionUtils.isNotEmpty(listOne) && CollectionUtils.isNotEmpty(listTwo)) {
                twoList(list, listOne, sliceConfig1, listTwo, sliceConfig2, thisData, printData);
            } else if (CollectionUtils.isNotEmpty(listOne)) {
                oneList(list, listOne, sliceConfig1, thisData, printData);
            } else if (CollectionUtils.isNotEmpty(listTwo)) {
                oneList(list, listTwo, sliceConfig2, thisData, printData);
            } else {
                printData.put(SYSTEM_SLICE_PAGE_NO, "1-1");
                list.add(dataMap);
            }
        }
    }
    
    /*============模板增删改==============*/
    
    private static void oneList(ArrayList<Object> list, List<Object> listOne, SliceConfig sliceConfig,
            Map<String, Object> thisData, Map<String, Object> printData) {
        List<List<Object>> lists = Lists.partition(listOne, sliceConfig.getLimit());
        int num = 1;
        for (List<Object> m : lists) {
            Map<String, Object> thisMap = new HashMap<>(thisData);
            Map<String, Object> thisPrintData = new HashMap<>(printData);
            thisPrintData.put(sliceConfig.getDataSet(), m);
            thisPrintData.put(SYSTEM_SLICE_PAGE_NO, num + "-1");
            thisMap.put(PRINT_DATA, thisPrintData);
            list.add(thisMap);
            num++;
        }
    }
    
    private static void twoList(ArrayList<Object> list, List<Object> listOne, SliceConfig sliceConfig1,
            List<Object> listTwo, SliceConfig sliceConfig2, Map<String, Object> thisData,
            Map<String, Object> printData) {
        List<List<Object>> lists1 = Lists.partition(listOne, sliceConfig1.getLimit());
        List<List<Object>> lists2 = Lists.partition(listTwo, sliceConfig2.getLimit());
        int l = 1;
        for (List<Object> m : lists1) {
            if (!lists2.isEmpty()) {
                int num = 1;
                for (int n = 0; n < lists2.size(); n++) {
                    List<Object> nObject = lists2.get(n);
                    Map<String, Object> thisMap = new HashMap<>(thisData);
                    Map<String, Object> thisPrintData = new HashMap<>(printData);
                    thisPrintData.put(sliceConfig1.getDataSet(), m);
                    thisPrintData.put(sliceConfig2.getDataSet(), nObject);
                    thisPrintData.put(SYSTEM_SLICE_PAGE_NO, num + "-" + lists2.size());
                    thisMap.put(PRINT_DATA, thisPrintData);
                    list.add(thisMap);
                    num++;
                }
            } else {
                Map<String, Object> thisMap = new HashMap<>(thisData);
                Map<String, Object> thisPrintData = new HashMap<>(printData);
                thisPrintData.put(sliceConfig1.getDataSet(), m);
                thisPrintData.put(SYSTEM_SLICE_PAGE_NO, l + "-1");
                thisMap.put(PRINT_DATA, thisPrintData);
                list.add(thisMap);
                l++;
            }
        }
    }
    
    @Operation(summary = "列表")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping
    public ActionResult<PageListVO<PrintDevListVO>> list(PaginationPrint paginationPrint) {
        SystemEntity systemEntity = systemService.getInfoByEnCode(RequestContext.getAppCode());
        paginationPrint.setSystemId(systemEntity.getId());
        List<PrintDevEntity> list = printDevService.getList(paginationPrint);
        List<String> userId = list.stream().map(SuperEntity::getCreatorUserId).collect(Collectors.toList());
        List<String> lastUserId = list.stream().map(SuperEntity::getLastModifyUserId).collect(Collectors.toList());
        lastUserId.removeAll(Collections.singleton(null));
        List<UserEntity> userEntities = userService.getUserName(userId);
        List<UserEntity> lastUserIdEntities = userService.getUserName(lastUserId);
        List<DictionaryDataEntity> typeList = dictionaryDataService.getListByTypeDataCode(
                DictionaryDataEnum.BUSINESSTYPE.getDictionaryTypeId());
        List<PrintDevListVO> listVOS = new ArrayList<>();
        for (PrintDevEntity entity : list) {
            PrintDevListVO vo = JsonUtil.getJsonToBean(entity, PrintDevListVO.class);
            DictionaryDataEntity dataEntity = typeList.stream()
                    .filter(t -> t.getId().equals(entity.getCategory()))
                    .findFirst()
                    .orElse(null);
            if (dataEntity != null) {
                vo.setCategory(dataEntity.getFullName());
            } else {
                vo.setCategory("");
            }
            //创建者
            UserEntity creatorUser = userEntities.stream()
                    .filter(t -> t.getId().equals(entity.getCreatorUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setCreatorUser(creatorUser != null ? creatorUser.getRealName() + "/" + creatorUser.getAccount()
                    : entity.getCreatorUserId());
            //修改人
            UserEntity lastModifyUser = lastUserIdEntities.stream()
                    .filter(t -> t.getId().equals(entity.getLastModifyUserId()))
                    .findFirst()
                    .orElse(null);
            vo.setLastModifyUser(
                    lastModifyUser != null ? lastModifyUser.getRealName() + "/" + lastModifyUser.getAccount()
                            : entity.getLastModifyUserId());
            listVOS.add(vo);
        }
        PaginationVO paginationVO = JsonUtil.getJsonToBean(paginationPrint, PaginationVO.class);
        return ActionResult.page(listVOS, paginationVO);
    }
    
    @Operation(summary = "新增")
    @Parameter(name = "printDevForm", description = "打印模板数据传输对象")
    @SaCheckPermission("onlineDev.printDev")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid PrintDevFormDTO printDevForm) {
        SystemEntity systemEntity = systemService.getInfoByEnCode(RequestContext.getAppCode());
        printDevForm.setSystemId(systemEntity.getId());
        printDevService.create(printDevForm);
        return ActionResult.success(MsgCode.SU001.get(), printDevForm.getId());
    }
    
    @Operation(summary = "详情")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping("/{id}")
    public ActionResult<PrintDevInfoVO> info(@PathVariable("id") String id) {
        PrintDevEntity byId = printDevService.getById(id);
        PrintDevInfoVO vo = JsonUtil.getJsonToBean(byId, PrintDevInfoVO.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "form", description = "流程模型", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid PrintDevFormDTO printDevForm) {
        PrintDevEntity printDevEntity = JsonUtil.getJsonToBean(printDevForm, PrintDevEntity.class);
        PrintDevEntity originEntity = printDevService.getById(id);
        printDevService.creUpdateCheck(printDevEntity, !originEntity.getFullName().equals(printDevForm.getFullName()),
                !originEntity.getEnCode().equals(printDevForm.getEnCode()));
        printDevEntity.setId(id);
        if (StringUtil.isEmpty(printDevEntity.getEnCode())) {
            printDevEntity.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.DY),
                    code -> printDevService.isExistByEnCode(code, id)));
        }
        printDevEntity.setLastModifyTime(DateUtil.getNowDate());
        printDevEntity.setLastModifyUserId(UserProvider.getUser().getUserId());
        printDevService.updateById(printDevEntity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @DeleteMapping("/{id}")
    public ActionResult<PrintDevFormDTO> delete(@PathVariable String id) {
        //对象存在判断
        if (printDevService.getById(id) != null) {
            printDevService.removeById(id);
            versionService.removeByTemplateId(id);
            return ActionResult.success(MsgCode.SU003.get());
        } else {
            return ActionResult.fail(MsgCode.FA003.get());
        }
    }
    
    /*============版本增删改==============*/
    @Operation(summary = "版本详情")
    @Parameter(name = "versionId", description = "打印版本id")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping("/Info/{versionId}")
    public ActionResult<PrintDevInfoVO> versionInfo(@PathVariable String versionId) {
        PrintDevInfoVO info = printDevService.getVersionInfo(versionId);
        return ActionResult.success(info);
    }
    
    @Operation(summary = "版本新增")
    @Parameter(name = "versionId", description = "打印版本id")
    @SaCheckPermission("onlineDev.printDev")
    @PostMapping("/Info/{versionId}")
    public ActionResult<Object> copyVersion(@PathVariable String versionId) {
        String newVersionId = versionService.copyVersion(versionId);
        return ActionResult.success(MsgCode.SU005.get(), newVersionId);
    }
    
    @Operation(summary = "版本删除")
    @Parameter(name = "versionId", description = "打印版本id")
    @SaCheckPermission("onlineDev.printDev")
    @DeleteMapping("/Info/{versionId}")
    public ActionResult<Object> deleteVersion(@PathVariable String versionId) {
        PrintVersionEntity byId = versionService.getById(versionId);
        if (byId != null) {
            List<PrintVersionEntity> list = versionService.getList(byId.getTemplateId());
            if (list.size() == 1) {
                return ActionResult.fail(MsgCode.SYS043.get());
            }
            if (Objects.equals(byId.getState(), 1)) {
                return ActionResult.fail(MsgCode.SYS044.get());
            }
            if (Objects.equals(byId.getState(), 2)) {
                return ActionResult.fail(MsgCode.SYS045.get());
            }
            versionService.removeById(versionId);
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    @Operation(summary = "版本列表")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping("/Version/{id}")
    public ActionResult<List<PrintVersionListVO>> versionList(@PathVariable String id) {
        List<PrintVersionEntity> list = versionService.getList(id);
        List<PrintVersionListVO> listVO = new ArrayList<>();
        for (PrintVersionEntity jsonEntity : list) {
            PrintVersionListVO vo = JsonUtil.getJsonToBean(jsonEntity, PrintVersionListVO.class);
            vo.setFullName("打印版本V" + vo.getVersion());
            listVO.add(vo);
        }
        return ActionResult.success(listVO);
    }
    
    //***********************************动作start
    @Operation(summary = "保存或者发布")
    @Parameter(name = "printDevForm", description = "打印模板数据传输对象")
    @SaCheckPermission("onlineDev.printDev")
    @PostMapping("/Save")
    public ActionResult<Object> saveOrRelease(@RequestBody @Valid PrintDevUpForm form) {
        printDevService.saveOrRelease(form);
        if (Objects.equals(form.getType(), 1)) {
            return ActionResult.success(MsgCode.SU011.get());
        }
        return ActionResult.success(MsgCode.SU002.get());
    }
    //***********************************动作end
    
    @Operation(summary = "复制")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<PageListVO<PrintDevEntity>> copy(@PathVariable String id) {
        printDevService.copyPrintdev(id);
        return ActionResult.success(MsgCode.SU007.get());
    }
    
    @Operation(summary = "导出")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping("/{id}/Actions/Export")
    public ActionResult<DownloadVO> export(@PathVariable String id) {
        PrintDevEntity entity = printDevService.getById(id);
        List<PrintVersionEntity> list = versionService.getList(id);
        if (CollectionUtils.isEmpty(list)) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        PrintDevInfoVO info = printDevService.getVersionInfo(list.get(0).getId());
        info.setSystemId(entity.getSystemId());
        PrintExportVo vo = JsonUtil.getJsonToBean(info, PrintExportVo.class);
        //导出文件
        DownloadVO downloadVO = fileExport.exportFile(vo, FileTypeConstant.TEMPORARY, entity.getFullName(),
                ModuleTypeEnum.SYSTEM_PRINT.getTableName());
        return ActionResult.success(downloadVO);
    }
    
    @Operation(summary = "导入")
    @SaCheckPermission("onlineDev.printDev")
    @PostMapping(value = "/Actions/Import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ActionResult<PageListVO<PrintDevEntity>> importData(@RequestPart("file") MultipartFile multipartFile,
            @RequestParam("type") Integer type) throws DataException {
        SystemEntity sysInfo = systemService.getInfoByEnCode(RequestContext.getAppCode());
        if (sysInfo == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        //判断是否为.json结尾
        if (FileUtil.existsSuffix(multipartFile, ModuleTypeEnum.SYSTEM_PRINT.getTableName())) {
            return ActionResult.fail(MsgCode.IMP002.get());
        }
        //读取文件内容
        String fileContent = FileUtil.getFileContent(multipartFile);
        PrintExportVo infVo = JsonUtil.getJsonToBean(fileContent, PrintExportVo.class);
        
        if (!sysInfo.getId().equals(infVo.getSystemId())) {
            infVo.setId(RandomUtil.uuId());
            infVo.setEnCode(codeNumService.getCodeFunction(() -> codeNumService.getCodeOnce(CodeConst.DY),
                    code -> printDevService.isExistByEnCode(code, null)));
            infVo.setSystemId(sysInfo.getId());
        }
        String str = printDevService.importData(infVo, type);
        if (StringUtil.isNotEmpty(str)) {
            return ActionResult.fail(str);
        }
        return ActionResult.success(MsgCode.IMP001.get());
    }
    
    /**
     * 下拉列表
     *
     * @return 返回列表数据
     */
    @Operation(summary = "下拉列表")
    @GetMapping("/Selector")
    public ActionResult<ListVO<PrintDevVO>> selectorList(String category) {
        ListVO<PrintDevVO> vo = new ListVO<>();
        vo.setList(printDevService.getTreeModel(category));
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "Sql数据获取")
    @PostMapping("/BatchData")
    public ActionResult<Object> getBatchData(@RequestBody PrintDevDataQuery query) {
        String id = XSSEscape.escape(query.getId());
        PrintDevEntity entity = printDevService.getById(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.PRI001.get());
        }
        ArrayList<Object> list = new ArrayList<>();
        if (query.getFormInfo() != null && !query.getFormInfo().isEmpty()) {
            List<PrintDevParam> flowTaskInfo = query.getFormInfo();
            for (PrintDevParam rid : flowTaskInfo) {
                String oneId = "";
                String flowTaskId = "";
                if (Objects.nonNull(rid.getFormId())) {
                    oneId = XSSEscape.escape(rid.getFormId());
                }
                if (Objects.nonNull(rid.getFlowTaskId())) {
                    flowTaskId = XSSEscape.escape(rid.getFlowTaskId());
                }
                Map<String, Object> dataMap = printDevService.getDataMap(id, oneId, flowTaskId, query.getMap());
                dataMap.put("fullName", entity.getFullName());
                
                //打印全局配置
                if (Objects.nonNull(dataMap.get("globalConfig"))) {
                    duoLianDaYin(dataMap, list);
                } else {
                    list.add(dataMap);
                }
            }
            return ActionResult.success(list);
        }
        return ActionResult.success(list);
    }
    
    /**
     * 查询打印列表
     *
     */
    @Operation(summary = "查询打印列表")
    @Parameter(name = "ids", description = "主键集合")
    @PostMapping("getListById")
    public List<PrintOption> getListById(@RequestBody List<String> ids) {
        return printDevService.getPrintTemplateOptions(ids);
    }
    
    @Operation(summary = "查询打印列表")
    @Parameter(name = "data", description = "打印模板-数查询对象")
    @PostMapping("getListOptions")
    public ActionResult<Object> getListOptions(@RequestBody PrintDevDataQuery data) {
        List<String> ids = data.getIds();
        QueryWrapper<PrintDevEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().in(PrintDevEntity::getId, ids);
        List<PrintDevEntity> list = printDevService.getBaseMapper().selectList(wrapper);
        List<PrintOption> options = JsonUtil.getJsonToList(list, PrintOption.class);
        return ActionResult.success(options);
    }
    
    //新增
    
    @Operation(summary = "列表预览")
    @Parameter(name = "id", description = "打印模板id")
    @SaCheckPermission("onlineDev.printDev")
    @GetMapping("/{id}/Actions/Preview")
    public ActionResult<PrintDevInfoVO> previewInfo(@PathVariable("id") String id) {
        List<PrintVersionEntity> list = versionService.getList(id);
        if (CollectionUtils.isEmpty(list)) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        PrintDevInfoVO info = printDevService.getVersionInfo(list.get(0).getId());
        PrintDevInfoVO vo = JsonUtil.getJsonToBean(info, PrintDevInfoVO.class);
        return ActionResult.success(vo);
    }
    
    @Operation(summary = "打印模板业务列表")
    @GetMapping("/WorkSelector")
    public ActionResult<PageListVO<PrintDevListVO>> getWorkSelector(PaginationPrint pagination) {
        List<PrintDevEntity> list = printDevService.getWorkSelector(pagination);
        List<String> collect = systemService.getList().stream().map(SystemEntity::getId).collect(Collectors.toList());
        list = list.stream().filter(t -> collect.contains(t.getSystemId())).collect(Collectors.toList());
        List<PrintDevListVO> listVO = JsonUtil.getJsonToList(list, PrintDevListVO.class);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(listVO, paginationVO);
    }
    
}
