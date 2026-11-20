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
package com.kingcmaioa.util;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 通用排序工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/9/5 10:29:28
 */
public class TopSortUtil {
    
    private TopSortUtil() {
    }
    
    /**
     * 通用置顶排序方法
     *
     * @param list        待排序列表
     * @param topIds      置顶ID列表
     * @param idExtractor 从实体中提取ID的函数
     * @param <T>         实体类型
     * @return 排序后的列表
     */
    public static <T, V> List<T> sortByTopIds(List<T> list, List<V> topIds, Function<T, V> idExtractor) {
        // 创建ID到优先级的映射
        Map<V, Integer> priorityMap = new HashMap<>();
        for (int i = 0; i < topIds.size(); i++) {
            priorityMap.put(topIds.get(i), i);
        }
        
        return list.stream()
                .sorted(Comparator.comparing((T item) -> !priorityMap.containsKey(idExtractor.apply(item)))
                        .thenComparing(item -> priorityMap.getOrDefault(idExtractor.apply(item), Integer.MAX_VALUE)))
                .collect(Collectors.toList());
    }
    
    /**
     * 置顶排序并支持次级排序
     *
     * @param list                待排序列表
     * @param topIds              置顶ID列表
     * @param idExtractor         从实体中提取ID的函数
     * @param secondaryComparator 次级排序比较器
     * @param <T>                 实体类型
     * @return 排序后的列表
     */
    public static <T, V> List<T> sortByTopIds(List<T> list, List<V> topIds, Function<T, V> idExtractor,
            Comparator<T> secondaryComparator) {
        
        Map<V, Integer> priorityMap = new HashMap<>();
        for (int i = 0; i < topIds.size(); i++) {
            priorityMap.put(topIds.get(i), i);
        }
        
        return list.stream()
                .sorted(Comparator.comparing((T item) -> !priorityMap.containsKey(idExtractor.apply(item)))
                        .thenComparing(item -> priorityMap.getOrDefault(idExtractor.apply(item), Integer.MAX_VALUE))
                        .thenComparing(secondaryComparator))
                .collect(Collectors.toList());
    }
}
