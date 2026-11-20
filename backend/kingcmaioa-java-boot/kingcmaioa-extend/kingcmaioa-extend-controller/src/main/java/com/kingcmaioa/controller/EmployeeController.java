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

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.TemplateExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import com.alibaba.fastjson2.JSON;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.FileTypeConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.EmployeeEntity;
import com.kingcmaioa.entity.FileParameter;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.ImportException;
import com.kingcmaioa.model.EmployeeModel;
import com.kingcmaioa.model.employee.EmployeeCrForm;
import com.kingcmaioa.model.employee.EmployeeExportVO;
import com.kingcmaioa.model.employee.EmployeeImportVO;
import com.kingcmaioa.model.employee.EmployeeInfoVO;
import com.kingcmaioa.model.employee.EmployeeListVO;
import com.kingcmaioa.model.employee.EmployeeUpForm;
import com.kingcmaioa.model.employee.PaginationEmployee;
import com.kingcmaioa.service.EmployeeService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.ExcelUtil;
import com.kingcmaioa.util.FileUploadUtils;
import com.kingcmaioa.util.FileUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UpUtil;
import com.kingcmaioa.util.UploaderUtil;
import com.kingcmaioa.util.WordUtil;
import com.kingcmaioa.util.XSSEscape;
import lombok.Cleanup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.dromara.x.file.storage.core.FileInfo;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 职员信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Slf4j
@Tag(name = "职员信息", description = "Employee")
@RestController
@RequestMapping("/api/extend/Employee")
@RequiredArgsConstructor
public class EmployeeController extends SuperController<EmployeeService, EmployeeEntity> {
    
    private static final String BIRTHDAY = "birthday";
    
    private static final String GRADUATION_ACADEMY = "graduationAcademy";
    
    private static final String EDUCATION = "education";
    
    private static final String XLSX = ".xlsx";
    
    private static final String FULL_NAME = "fullName";
    
    private static final String GENDER = "gender";
    
    private static final String DEPARTMENT_NAME = "departmentName";
    
    private static final String POSITION_NAME = "positionName";
    
    private static final String WORKING_NATURE = "workingNature";
    
    private static final String ID_NUMBER = "idNumber";
    
    private static final String TELEPHONE = "telephone";
    
    private static final String MAJOR = "major";
    
    private static final String ATTEND_WORK_TIME = "attendWorkTime";
    
    private static final String GRADUATION_TIME = "graduationTime";
    
    private static final String TIME = "yyyyMMdd";
    
    private static final String YYYY_MM_DD = "yyyy-MM-dd";
    
    private static final String MESSAGE = "信息导出Excel错误:{}";
    
    private static final String EN_CODE = "enCode";
    
    private final EmployeeService employeeService;
    
    private final ConfigValueUtil configValueUtil;
    
    private static void logExcelFail(Exception e) {
        log.error(MESSAGE, e.getMessage());
    }
    
    /**
     * 列表(忽略验证Token)
     *
     * @param paginationEmployee 分页模型
     */
    @Operation(summary = "获取职员列表")
    @GetMapping
    public ActionResult<PageListVO<EmployeeListVO>> getList(PaginationEmployee paginationEmployee) {
        List<EmployeeEntity> data = employeeService.getList(paginationEmployee);
        List<EmployeeListVO> list = JsonUtil.getJsonToList(data, EmployeeListVO.class);
        PaginationVO paginationVO = JsonUtil.getJsonToBean(paginationEmployee, PaginationVO.class);
        return ActionResult.page(list, paginationVO);
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取职员信息")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<EmployeeInfoVO> info(@PathVariable("id") String id) throws DataException {
        EmployeeEntity entity = employeeService.getInfo(id);
        EmployeeInfoVO vo = JsonUtil.getJsonToBeanEx(entity, EmployeeInfoVO.class);
        return ActionResult.success(vo);
    }
    
    /**
     * 新建
     *
     * @param employeeCrForm 职工模型
     */
    @Operation(summary = "app添加职员信息")
    @PostMapping
    @Parameter(name = "employeeCrForm", description = "职工模型", required = true)
    public ActionResult<Object> create(@RequestBody @Valid EmployeeCrForm employeeCrForm) {
        EmployeeEntity entity = JsonUtil.getJsonToBean(employeeCrForm, EmployeeEntity.class);
        employeeService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新
     *
     * @param id             主键
     * @param employeeUpForm 职工模型
     */
    @Operation(summary = "app修改职员信息")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "employeeUpForm", description = "职工模型", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid EmployeeUpForm employeeUpForm) {
        EmployeeEntity entity = JsonUtil.getJsonToBean(employeeUpForm, EmployeeEntity.class);
        employeeService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 主键
     */
    @Operation(summary = "删除职员信息")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        EmployeeEntity entity = employeeService.getInfo(id);
        if (entity != null) {
            employeeService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    /**
     * 模板下载
     *
     */
    @Operation(summary = "模板下载")
    @GetMapping("/TemplateDownload")
    public ActionResult<DownloadVO> templateDownload() {
        String fileName = "职员信息.xlsx";
        DownloadVO vo = DownloadVO.builder().build();
        try {
            vo.setName(fileName);
            vo.setUrl(UploaderUtil.uploaderFile(fileName + "#" + FileTypeConstant.TEMPLATEFILE) + "&name=" + fileName);
        } catch (Exception e) {
            logExcelFail(e);
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 导出Excel
     *
     */
    @Operation(summary = "导出Excel")
    @GetMapping("/ExportExcel")
    public ActionResult<DownloadVO> exportExcel() {
        List<EmployeeEntity> entityList = employeeService.getList();
        List<EmployeeExportVO> list = JsonUtil.listToJsonField(
                JsonUtil.getJsonToList(JsonUtil.getObjectToStringDateFormat(entityList, YYYY_MM_DD),
                        EmployeeExportVO.class));
        List<ExcelExportEntity> entitys = new ArrayList<>();
        entitys.add(new ExcelExportEntity("工号", EDUCATION));
        entitys.add(new ExcelExportEntity("姓名", FULL_NAME));
        entitys.add(new ExcelExportEntity("性别", GENDER));
        entitys.add(new ExcelExportEntity("部门", DEPARTMENT_NAME));
        entitys.add(new ExcelExportEntity("职务", POSITION_NAME, 25));
        entitys.add(new ExcelExportEntity("用工性质", WORKING_NATURE));
        entitys.add(new ExcelExportEntity("身份证号", ID_NUMBER, 25));
        entitys.add(new ExcelExportEntity("联系电话", TELEPHONE, 20));
        
        entitys.add(new ExcelExportEntity("出生年月", BIRTHDAY, 20));
        entitys.add(new ExcelExportEntity("参加工作", WORKING_NATURE, 20));
        
        entitys.add(new ExcelExportEntity("最高学历", FULL_NAME));
        entitys.add(new ExcelExportEntity("所学专业", MAJOR));
        
        entitys.add(new ExcelExportEntity("毕业院校", GRADUATION_ACADEMY));
        entitys.add(new ExcelExportEntity("毕业时间", GRADUATION_TIME, 20));
        ExportParams exportParams = new ExportParams(null, "职员信息");
        exportParams.setType(ExcelType.XSSF);
        DownloadVO vo = DownloadVO.builder().build();
        try {
            @Cleanup Workbook workbook = ExcelExportUtil.exportExcel(exportParams, entitys, list);
            String name = "职员信息" + DateUtil.dateNow(TIME) + "_" + RandomUtil.uuId() + XLSX;
            String fileName = configValueUtil.getTemporaryFilePath() + name;
            @Cleanup FileOutputStream output = new FileOutputStream(XSSEscape.escapePath(fileName));
            workbook.write(output);
            vo.setName(name);
            vo.setUrl(UploaderUtil.uploaderFile(name + "#" + "Temporary"));
        } catch (Exception e) {
            logExcelFail(e);
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 导出Word
     *
     */
    @Operation(summary = "导出Word")
    @GetMapping("/ExportWord")
    public ActionResult<DownloadVO> exportWord() {
        List<EmployeeEntity> list = employeeService.getList();
        //模板文件地址
        String inputUrl = configValueUtil.getTemplateFilePath() + "employee_export_template.docx";
        //新生产的模板文件
        String name = "职员信息" + DateUtil.dateNow(TIME) + "_" + RandomUtil.uuId() + ".docx";
        String outputUrl = configValueUtil.getTemporaryFilePath() + name;
        List<String[]> testList = new ArrayList<>();
        Map<String, String> testMap = new HashMap<>();
        for (EmployeeEntity employeeEntity : list) {
            String[] employee = new String[13];
            employee[0] = employeeEntity.getFullName();
            employee[1] = employeeEntity.getGender();
            employee[2] = employeeEntity.getDepartmentName();
            employee[3] = employeeEntity.getPositionName();
            employee[4] = employeeEntity.getWorkingNature();
            employee[5] = employeeEntity.getIdNumber();
            employee[6] = employeeEntity.getTelephone();
            employee[7] = employeeEntity.getBirthday() != null ? DateUtil.daFormat(employeeEntity.getBirthday()) : "";
            employee[8] =
                    employeeEntity.getAttendWorkTime() != null ? DateUtil.daFormat(employeeEntity.getAttendWorkTime())
                            : "";
            employee[9] = employeeEntity.getEducation();
            employee[10] = employeeEntity.getMajor();
            employee[11] = employeeEntity.getGraduationAcademy();
            employee[12] =
                    employeeEntity.getGraduationTime() != null ? DateUtil.daFormat(employeeEntity.getGraduationTime())
                            : "";
            testList.add(employee);
        }
        WordUtil.changWord(inputUrl, outputUrl, testMap, testList);
        if (FileUtil.fileIsFile(outputUrl)) {
            DownloadVO vo = DownloadVO.builder()
                    .name(name)
                    .url(UploaderUtil.uploaderFile(name + "#" + "Temporary"))
                    .build();
            return ActionResult.success(vo);
        }
        return ActionResult.success(MsgCode.ETD109.get());
    }
    
    /**
     * 导出pdf
     *
     */
    @Operation(summary = "导出pdf")
    @GetMapping("/ExportPdf")
    public ActionResult<DownloadVO> exportPdf() {
        String name = "职员信息" + DateUtil.dateNow(TIME) + "_" + RandomUtil.uuId() + ".pdf";
        String outputUrl = FileUploadUtils.getLocalBasePath() + configValueUtil.getTemporaryFilePath() + name;
        employeeService.exportPdf(employeeService.getList(), outputUrl);
        if (FileUtil.fileIsFile(outputUrl)) {
            DownloadVO vo = DownloadVO.builder()
                    .name(name)
                    .url(UploaderUtil.uploaderFile(name + "#" + "Temporary"))
                    .build();
            return ActionResult.success(vo);
        }
        return ActionResult.success(MsgCode.ETD109.get());
    }
    
    /**
     * 导出Excel
     *
     */
    @Operation(summary = "导出Excel(备用)")
    @GetMapping("/Excel")
    public void excel() {
        Map<String, Object> map = new HashMap<>();
        List<EmployeeEntity> list = employeeService.getList();
        TemplateExportParams param = new TemplateExportParams(
                configValueUtil.getTemplateFilePath() + "employee_import_template.xlsx", true);
        map.put("Employee", JSON.parse(JSON.toJSONString(list, YYYY_MM_DD)));
        Workbook workbook = ExcelExportUtil.exportExcel(param, map);
        ExcelUtil.dowloadExcel(workbook, "职员信息.xlsx");
    }
    
    /**
     * 上传文件(excel)
     *
     */
    @Operation(summary = "上传文件")
    @PostMapping("/Uploader")
    public ActionResult<DownloadVO> uploader() {
        List<MultipartFile> list = UpUtil.getFileAll();
        MultipartFile file = list.get(0);
        if (!file.isEmpty()) {
            String originalFilename = file.getOriginalFilename();
            if (StringUtil.isNotEmpty(originalFilename)) {
                String fileName = RandomUtil.uuId() + "." + UpUtil.getFileType(file);
                fileName = XSSEscape.escape(fileName);
                //上传文件
                FileInfo fileInfo = FileUploadUtils.uploadFile(new FileParameter(FileTypeConstant.TEMPORARY, fileName),
                        file);
                DownloadVO vo = DownloadVO.builder().build();
                vo.setName(fileInfo.getFilename());
                return ActionResult.success(vo);
            }
        }
        return ActionResult.fail(MsgCode.ETD110.get());
        
    }
    
    /**
     * 导入预览
     *
     * @param fileName 文件名称
     */
    @Operation(summary = "导入预览")
    @GetMapping("/ImportPreview")
    @Parameter(name = "fileName", description = "文件名称")
    public ActionResult<Object> importPreview(@RequestParam("fileName") String fileName) throws ImportException {
        AtomicReference<Map<String, Object>> map = new AtomicReference<>(new HashMap<>());
        try {
            FileUploadUtils.downloadFile(new FileParameter(FileTypeConstant.TEMPORARY, fileName), inputStream -> {
                // 得到数据
                List<EmployeeModel> personList = null;
                
                try {
                    personList = ExcelUtil.importExcelByInputStream(inputStream, 0, 1, EmployeeModel.class);
                } catch (Exception e) {
                    throw new IllegalArgumentException(e);
                }
                
                //预览数据
                map.set(employeeService.importPreview(personList));
            });
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new ImportException(e.getMessage());
        }
        return ActionResult.success(map.get());
    }
    
    /**
     * 导入数据
     *
     * @param data 职工模型
     */
    @Operation(summary = "导入数据")
    @PostMapping("/ImportData")
    @Parameter(name = "data", description = "职工模型")
    public ActionResult<EmployeeImportVO> importData(@RequestBody EmployeeModel data) throws ImportException {
        List<EmployeeModel> dataList = new ArrayList<>();
        if (data.isType()) {
            ActionResult<Object> result = importPreview(data.getFileName());
            if (result == null) {
                throw new IllegalArgumentException(MsgCode.FA018.get());
            }
            if (result.getCode() != 200) {
                throw new IllegalArgumentException(result.getMsg());
            }
            if (result.getData() instanceof Map) {
                Map<String, Object> dataMap = (Map<String, Object>) result.getData();
                dataList = JsonUtil.getJsonToList(dataMap.get("dataRow"), EmployeeModel.class);
            }
        } else {
            dataList = data.getList();
        }
        //导入数据
        EmployeeImportVO result = employeeService.importData(dataList);
        return ActionResult.success(result);
    }
    
    /**
     * 导出Excel(可选字段)
     *
     * @param paginationEmployee 分页模型
     */
    @Operation(summary = "导出Excel（可选字段）")
    @GetMapping("/ExportData")
    public ActionResult<DownloadVO> exportExcelData(PaginationEmployee paginationEmployee) {
        String dataType = paginationEmployee.getDataType();
        String selectKey = paginationEmployee.getSelectKey();
        List<EmployeeEntity> entityList = new ArrayList<>();
        if ("0".equals(dataType)) {
            entityList = employeeService.getList(paginationEmployee);
        } else if ("1".equals(dataType)) {
            entityList = employeeService.getList();
        }
        List<EmployeeModel> modeList = new ArrayList<>();
        for (EmployeeEntity employeeEntity : entityList) {
            EmployeeModel mode = new EmployeeModel();
            mode.setEnCode(employeeEntity.getEnCode());
            mode.setFullName(employeeEntity.getFullName());
            mode.setGender(employeeEntity.getGender());
            mode.setDepartmentName(employeeEntity.getDepartmentName());
            mode.setPositionName(employeeEntity.getPositionName());
            mode.setWorkingNature(employeeEntity.getWorkingNature());
            mode.setIdNumber(employeeEntity.getIdNumber());
            mode.setTelephone(employeeEntity.getTelephone());
            SimpleDateFormat sf = new SimpleDateFormat(YYYY_MM_DD);
            if (employeeEntity.getBirthday() != null) {
                String birthday = sf.format(employeeEntity.getBirthday());
                mode.setBirthday(birthday);
            }
            if (employeeEntity.getAttendWorkTime() != null) {
                String attendWorkTime = sf.format(employeeEntity.getAttendWorkTime());
                mode.setAttendWorkTime(attendWorkTime);
            }
            mode.setEducation(employeeEntity.getEducation());
            mode.setMajor(employeeEntity.getMajor());
            mode.setGraduationAcademy(employeeEntity.getGraduationAcademy());
            if (employeeEntity.getGraduationTime() != null) {
                String graduationTime = sf.format(employeeEntity.getGraduationTime());
                mode.setGraduationTime(graduationTime);
            }
            SimpleDateFormat sf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            if (employeeEntity.getCreatorTime() != null) {
                String creatorTime = sf1.format(employeeEntity.getCreatorTime());
                mode.setCreatorTime(creatorTime);
            }
            modeList.add(mode);
        }
        List<EmployeeExportVO> list = JsonUtil.listToJsonField(
                JsonUtil.getJsonToList(modeList, EmployeeExportVO.class));
        List<ExcelExportEntity> entitys = new ArrayList<>();
        String[] splitData = selectKey.split(",");
        for (String splitDatum : splitData) {
            if (EN_CODE.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("工号", EN_CODE));
            }
            if (FULL_NAME.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("姓名", FULL_NAME));
            }
            if (GENDER.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("性别", GENDER));
            }
            if (DEPARTMENT_NAME.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("部门", DEPARTMENT_NAME));
            }
            if (POSITION_NAME.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("职务", POSITION_NAME, 25));
            }
            if (WORKING_NATURE.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("用工性质", WORKING_NATURE));
            }
            if (ID_NUMBER.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("身份证号", ID_NUMBER, 25));
            }
            if (TELEPHONE.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("联系电话", TELEPHONE, 20));
            }
            if (BIRTHDAY.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("出生年月", BIRTHDAY, 20));
            }
            if (ATTEND_WORK_TIME.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("参加工作", ATTEND_WORK_TIME, 20));
            }
            if (EDUCATION.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("最高学历", EDUCATION));
            }
            if (MAJOR.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("所学专业", MAJOR));
            }
            if (GRADUATION_ACADEMY.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("毕业院校", GRADUATION_ACADEMY));
            }
            if (GRADUATION_TIME.equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("毕业时间", GRADUATION_TIME, 20));
            }
            if ("creatorTime".equals(splitDatum)) {
                entitys.add(new ExcelExportEntity("创建时间", "creatorTime"));
            }
        }
        if (!entitys.isEmpty()) {
            ExportParams exportParams = new ExportParams(null, "职员信息");
            exportParams.setType(ExcelType.XSSF);
            DownloadVO vo = DownloadVO.builder().build();
            try (Workbook workbook = ExcelExportUtil.exportExcel(exportParams, entitys, list)) {
                String name = "职员信息" + DateUtil.dateNow(TIME) + "_" + RandomUtil.uuId() + XLSX;
                //上传文件
                MultipartFile multipartFile = ExcelUtil.workbookToCommonsMultipartFile(workbook, name);
                FileInfo fileInfo = FileUploadUtils.uploadFile(new FileParameter(FileTypeConstant.TEMPORARY, name),
                        multipartFile);
                vo.setName(fileInfo.getFilename());
                vo.setUrl(
                        UploaderUtil.uploaderFile(fileInfo.getFilename() + "#" + FileTypeConstant.TEMPORARY) + "&name="
                                + name);
            } catch (Exception e) {
                logExcelFail(e);
            }
            return ActionResult.success(vo);
        }
        return ActionResult.fail(MsgCode.IMP011.get());
    }
    
}
