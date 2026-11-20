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
package com.kingcmaioa.base.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.mapper.CommonVariateMapper;
import com.kingcmaioa.base.model.variate.CommonVariateCrModel;
import com.kingcmaioa.base.model.variate.CommonVariateUpModel;
import com.kingcmaioa.base.model.variate.CommonVariateVO;
import com.kingcmaioa.base.model.variate.FuncTreeVo;
import com.kingcmaioa.base.model.variate.FunctionCategory;
import com.kingcmaioa.base.model.variate.FunctionSelectModel;
import com.kingcmaioa.base.model.variate.FunctionTypeEnum;
import com.kingcmaioa.base.model.variate.FunctionTypeVo;
import com.kingcmaioa.base.model.variate.PaginationVariate;
import com.kingcmaioa.base.model.variate.SystemVariateEnum;
import com.kingcmaioa.base.model.variate.SystemVariateListVo;
import com.kingcmaioa.base.service.CommonVariateService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.util.ComputeUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommonVariateServiceImpl extends SuperServiceImpl<CommonVariateMapper, CommonVariate>
        implements CommonVariateService {
    
    private static final String REGEX = "^[A-Za-z][A-Za-z0-9_]*$";
    
    private static final Pattern PATTERN = Pattern.compile(REGEX);
    
    private final UserService userService;
    
    private static String parse(Map<String, Object> map, String content) {
        if (content == null) {
            return null;
        }
        //解析内容
        Pattern pattern = Pattern.compile("\\{([^}]*)\\}");
        Matcher matcher = pattern.matcher(content);
        ArrayList<String> strings = new ArrayList<>();
        while (matcher.find()) {
            strings.add(matcher.group(1));
        }
        if (strings.isEmpty()) {
            return content;
        }
        List<String> collect = strings.stream().distinct().collect(Collectors.toList());
        
        Set<String> keySet = map.keySet();
        Map<String, String> hashMap = new HashMap<>();
        for (String s : collect) {
            if (keySet.contains(s)) {
                Object object = map.get(s);
                if (Objects.nonNull(object)) {
                    String string = map.get(s).toString();
                    String parse = parse(map, string);
                    hashMap.put(s, parse);
                } else {
                    hashMap.put(s, "''");
                }
                
            }
        }
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            content = content.replace("{" + key + "}", entry.getValue());
        }
        return content;
    }
    
    @Override
    public List<CommonVariate> getList(PaginationVariate paginationVariate) {
        
        QueryWrapper<CommonVariate> wrapper = new QueryWrapper<>();
        if (paginationVariate == null) {
            return baseMapper.selectList(wrapper);
        }
        
        if (null != paginationVariate.getType()) {
            wrapper.lambda().eq(CommonVariate::getType, paginationVariate.getType());
        }
        
        if (null != paginationVariate.getKeyword()) {
            wrapper.lambda()
                    .and(t -> t.like(CommonVariate::getField, paginationVariate.getKeyword())
                            .or()
                            .like(CommonVariate::getDescription, paginationVariate.getKeyword()));
        }
        
        wrapper.lambda().orderByDesc(CommonVariate::getCreatorTime);
        Page<CommonVariate> page = this.page(paginationVariate.getPage(), wrapper);
        paginationVariate.setTotal(page.getTotal());
        
        return page.getRecords();
    }
    
    @Override
    public boolean create(CommonVariateCrModel model) {
        boolean b = checkName(model.getField(), null);
        if (b) {
            return false;
        }
        CommonVariate jsonToBean = JsonUtil.getJsonToBean(model, CommonVariate.class);
        baseMapper.insert(jsonToBean);
        return true;
    }
    
    @Override
    public boolean updateByModel(CommonVariateUpModel model) {
        if (model.getId() == null) {
            throw new DataException("更新失败");
        }
        
        boolean b = checkName(model.getField(), model.getId());
        if (b) {
            return false;
        }
        String id = model.getId();
        CommonVariate byId = this.getById(id);
        BeanUtil.copyProperties(model, byId, CopyOptions.create().setIgnoreNullValue(true));
        baseMapper.updateById(byId);
        return true;
    }
    
    private boolean checkName(String field, String id) {
        
        if (field == null || field.isEmpty()) {
            throw new DataException("变量名不能为空");
        }
        
        if (!PATTERN.matcher(field).matches()) {
            throw new DataException("只能用字母、数字、下划线且字母开头");
        }
        
        QueryWrapper<CommonVariate> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(CommonVariate::getField, field);
        if (null != id && !id.isEmpty()) {
            wrapper.lambda().ne(CommonVariate::getId, id);
        }
        return baseMapper.selectCount(wrapper) > 0;
    }
    
    @Override
    public void deleteById(String id) {
        this.removeById(id);
    }
    
    @Override
    public CommonVariateVO getInfoById(String id) {
        
        CommonVariate byId = this.getById(id);
        
        return BeanUtil.copyProperties(byId, CommonVariateVO.class);
    }
    
    @Override
    public List<FunctionTypeVo> getFunctionList(FunctionSelectModel model) {
        
        if (model == null || model.getCategory() == null) {
            return Collections.emptyList();
        }
        String functionType = model.getCategory();
        String keyword = model.getKeyword();
        FunctionCategory functionCategory = FunctionCategory.getCategoryByName(functionType);
        if (BeanUtil.isEmpty(functionCategory)) {
            return Collections.emptyList();
        }
        
        List<FunctionTypeVo> collect = FunctionTypeEnum.getByCategory(functionCategory.getCategoryName())
                .stream()
                .map(FunctionTypeVo::new)
                .collect(Collectors.toList());
        if (keyword == null) {
            return collect;
        }
        return collect.stream().filter(t -> {
            if (StringUtils.isNotEmpty(t.getDescription()) && t.getDescription()
                    .toUpperCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))) {
                return true;
            }
            
            return t.getField().toUpperCase(Locale.ROOT).contains(keyword.toUpperCase(Locale.ROOT));
        }).distinct().collect(Collectors.toList());
        
    }
    
    @Override
    public FunctionCategory[] getFunctionCategoryList() {
        
        return FunctionCategory.getAllCategoryNames();
    }
    
    @Override
    public List<SystemVariateListVo> getSystemVariateList(String keyword) {
        SystemVariateEnum[] values = SystemVariateEnum.values();
        List<SystemVariateListVo> collect = Arrays.stream(values).map(t -> {
            SystemVariateListVo systemVariateListVo = new SystemVariateListVo();
            systemVariateListVo.setDescription(t.getDescription());
            systemVariateListVo.setField(t.getName());
            return systemVariateListVo;
        }).collect(Collectors.toList());
        if (keyword == null || keyword.isEmpty()) {
            return collect;
        }
        return collect.stream().filter(t -> {
            if (StringUtils.isNotEmpty(t.getDescription()) && t.getDescription()
                    .toUpperCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))) {
                return true;
            }
            
            return t.getField().toUpperCase(Locale.ROOT).contains(keyword.toUpperCase(Locale.ROOT));
        }).distinct().collect(Collectors.toList());
    }
    
    @Override
    public String compute(String content, Map<String, Object> data) {
        
        List<CommonVariate> list = list();
        Map<String, Object> map = new HashMap<>(list.size());
        for (CommonVariate commonVariate : list) {
            if (StringUtils.isNotEmpty(commonVariate.getValue())) {
                map.put(commonVariate.getField() + "|5", commonVariate.getValue());
            } else {
                map.put(commonVariate.getField() + "|5", commonVariate.getExpression());
            }
        }
        List<SystemVariateEnum> collect = Arrays.stream(SystemVariateEnum.values()).collect(Collectors.toList());
        for (SystemVariateEnum systemVariateEnum : collect) {
            String name = systemVariateEnum.getName();
            Map<String, String> systemFieldValue = userService.getSystemFieldValue(new SystemParamModel());
            String s = systemFieldValue.get(name);
            
            map.put(systemVariateEnum.getName() + "|3", s != null ? s : systemVariateEnum.getDescription());
        }
        map.putAll(data);
        String result = parse(map, content);
        
        return ComputeUtil.compute(result);
    }
    
    @Override
    public List<FuncTreeVo> getTree(String keyword) {
        List<FunctionCategory> allCategoryNamesString = Arrays.stream(FunctionCategory.getAllCategoryNames())
                .filter(t -> !"全部函数".equals(t.getCategoryName()))
                .collect(Collectors.toList());
        
        return allCategoryNamesString.stream().map(t -> {
            String categoryName = t.getCategoryName();
            String name = t.name();
            FuncTreeVo funcTreeVo = new FuncTreeVo();
            funcTreeVo.setId(name);
            funcTreeVo.setParentId("0");
            funcTreeVo.setField(name);
            funcTreeVo.setDescription(categoryName);
            List<FunctionTypeEnum> byCategory = FunctionTypeEnum.getByCategory(categoryName);
            if (CollUtil.isNotEmpty(byCategory)) {
                List<FunctionTypeEnum> collect = byCategory;
                if (keyword != null) {
                    collect = byCategory.stream()
                            .filter(m -> m.getFunctionName().contains(keyword))
                            .collect(Collectors.toList());
                    if (CollUtil.isEmpty(collect)) {
                        return null;
                    }
                }
                funcTreeVo.setHasChildren(true);
                List<FuncTreeVo> treeVoList = collect.stream().map(m -> {
                    FuncTreeVo child = new FuncTreeVo();
                    child.setId(m.getFunctionName());
                    child.setField(m.getFunctionName());
                    child.setParentId(funcTreeVo.getId());
                    child.setDescription(m.getDescription());
                    child.setExpression(m.getFunctionName());
                    return child;
                }).collect(Collectors.toList());
                funcTreeVo.setChildren(treeVoList);
            } else {
                return null;
            }
            
            return funcTreeVo;
        }).filter(Objects::nonNull).collect(Collectors.toList());
    }
    
    @Override
    public List<CommonVariate> getAllList() {
        
        return baseMapper.getList(true);
    }
    
    @Override
    public List<CommonVariate> getByEnCode(List<String> enCodeList) {
        
        return baseMapper.getByEnCode(enCodeList);
    }
    
    @Override
    public List<CommonVariate> getByIds(List<String> ids) {
        return baseMapper.getByIds(ids);
    }
    
    @Override
    public Map<String, String> getValueByEnCode(Map<String, String> map) {
        List<String> collect = new ArrayList<>(map.keySet());
        List<CommonVariate> byEnCode = baseMapper.getByEnCode(collect);
        return byEnCode.stream()
                .collect(Collectors.toMap(CommonVariate::getField, CommonVariate::getValue, (v1, v2) -> v1));
    }
    
    @Override
    public Map<String, String> getExpressionByEnCode(Map<String, String> map) {
        List<String> collect = new ArrayList<>(map.keySet());
        List<CommonVariate> byEnCode = baseMapper.getByEnCode(collect);
        return byEnCode.stream()
                .collect(Collectors.toMap(CommonVariate::getField, CommonVariate::getExpression, (v1, v2) -> v1));
    }
    
    @Override
    public Map<String, String> getResultByEnCode(Map<String, String> map) {
        Map<String, String> hashMap = new HashMap<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String compute = this.compute(value, Collections.emptyMap());
            hashMap.put(key, compute);
        }
        return hashMap;
    }
    
    @Override
    public List<String> getResult(List<String> list) {
        
        List<String> results = new ArrayList<>();
        for (String s : list) {
            String compute = this.compute(s, Collections.emptyMap());
            results.add(compute);
        }
        
        return results;
    }
    
    @Override
    public List<CommonVariate> getRealTimeResult(List<CommonVariate> list, Map<String, Object> data) {
        
        for (CommonVariate commonVariate : list) {
            String value = commonVariate.getValue();
            String expression = commonVariate.getExpression();
            String compute = this.compute(StringUtils.isNotEmpty(value) ? value : expression, data);
            commonVariate.setValue(compute);
        }
        
        return list;
    }
    
    @Override
    public void saveValueByMap(Map<String, String> map) {
        List<String> enCodeList = new ArrayList<>(map.keySet());
        
        List<CommonVariate> byEnCode = baseMapper.getByEnCode(enCodeList);
        byEnCode.forEach(t -> t.setValue(map.get(t.getField())));
        baseMapper.insertOrUpdate(byEnCode);
        
    }
    
}
