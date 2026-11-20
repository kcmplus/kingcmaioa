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
package com.kingcmaioa.model;

import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
public class SystemParamModel {
    
    public static final Set<String> MARKERS = Collections.unmodifiableSet(new HashSet<>(
            Arrays.asList(DataInterfaceVarConst.CURRENTTIME, DataInterfaceVarConst.ORGANDSUB,
                    DataInterfaceVarConst.ORGANIZEANDPROGENY, DataInterfaceVarConst.USERANDSUB,
                    DataInterfaceVarConst.USERANDPROGENY, DataInterfaceVarConst.POSITIONANDSUB,
                    DataInterfaceVarConst.POSITIONANDPROGENY, DataInterfaceVarConst.USER,
                    DataInterfaceVarConst.POSITIONID, DataInterfaceVarConst.ORG)));
    
    private String str;
    
    private List<String> list;
    
    /**
     * 全量系统参数查询
     */
    public SystemParamModel() {
        this.list = new ArrayList<>(MARKERS);
    }
    
    /**
     * 字符串过滤查询
     *
     * @param str 字符串
     */
    public SystemParamModel(String str) {
        this.list = StringUtil.isNotEmpty(str) ? MARKERS.stream().filter(str::contains).collect(Collectors.toList())
                : new ArrayList<>();
    }
    
    /**
     * 集合过滤查询
     *
     * @param list 字符串集合
     */
    public SystemParamModel(List<String> list) {
        List<String> needList = new ArrayList<>();
        for (String string : list) {
            needList.addAll(MARKERS.stream().filter(string::contains).collect(Collectors.toList()));
        }
        this.list = needList.stream().distinct().collect(Collectors.toList());
    }
    
}
