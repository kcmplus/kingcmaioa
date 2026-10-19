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
package com.kingcmaioa.permission.model.user.mod;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.permission.model.user.page.PaginationUser;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserIdModelByPage extends PaginationUser {
    
    /**
     * 用户id集合
     */
    @Schema(description = "用户id集合")
    private Object ids;
    
    @Schema(description = "类型")
    private String type;
    
    public List<String> getIds() {
        List<String> idList = new ArrayList<>(16);
        if (this.ids != null) {
            if (this.ids instanceof List) {
                List<Object> list = (List<Object>) this.ids;
                Object object = list.isEmpty() ? null : list.get(0);
                if (Objects.nonNull(object) && object instanceof String) {
                    idList.addAll(list.stream()
                            .filter(String.class::isInstance)
                            .map(String.class::cast)
                            .collect(Collectors.toList()));
                }
            } else {
                String userIds = (String) this.ids;
                idList.add(userIds);
            }
        }
        return idList;
    }
    
}
