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
package com.kingcmaioa.permission.model.position;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.constant.MsgCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 约束模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/4/15 11:42:06
 */
@Data
@Schema(description = "约束模型")
@NoArgsConstructor
public class PosConModel {
    
    @Schema(description = "约束类型:0-互斥,1-基数,2-先决")
    private List<Integer> constraintType;
    
    @Schema(description = "互斥")
    private List<String> mutualExclusion;
    
    @Schema(description = "用户基数")
    private Integer userNum;
    
    @Schema(description = "权限基数")
    private Integer permissionNum;
    
    @Schema(description = "先决")
    private List<String> prerequisite;
    
    @JsonIgnore
    private boolean numFlag = false;
    
    @JsonIgnore
    private boolean mutualExclusionFlag = false;
    
    @JsonIgnore
    private boolean prerequisiteFlag = false;
    
    public void init() {
        if (constraintType != null && !constraintType.isEmpty()) {
            for (Integer type : constraintType) {
                if (Objects.equals(type, 0)) {
                    mutualExclusionFlag = true;
                }
                if (Objects.equals(type, 1)) {
                    numFlag = true;
                }
                if (Objects.equals(type, 2)) {
                    prerequisiteFlag = true;
                }
            }
        }
    }
    
    public String checkCondition(String id) {
        if (mutualExclusionFlag && mutualExclusion.contains(id)) {
            return MsgCode.SYS140.get();
        }
        if (prerequisiteFlag && prerequisite.contains(id)) {
            return MsgCode.SYS141.get();
        }
        if (mutualExclusionFlag && prerequisiteFlag) {
            List<String> collect = mutualExclusion.stream()
                    .filter(t -> prerequisite.contains(t))
                    .collect(Collectors.toList());
            if (CollUtil.isNotEmpty(collect)) {
                return MsgCode.SYS142.get();
            }
        }
        return "";
    }
    
    public boolean getNumFlag() {
        return numFlag;
    }
    
    public boolean getMutualExclusionFlag() {
        return mutualExclusionFlag;
    }
    
    public boolean getPrerequisiteFlag() {
        return prerequisiteFlag;
    }
}
