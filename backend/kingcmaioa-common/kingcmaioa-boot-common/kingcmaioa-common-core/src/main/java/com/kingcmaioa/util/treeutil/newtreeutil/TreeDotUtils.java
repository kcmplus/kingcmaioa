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
package com.kingcmaioa.util.treeutil.newtreeutil;

import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.treeutil.SumTree;
import org.apache.commons.collections4.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/***
 * 树工具
 * @ClassName TreeDotUtils
 * @Author kingcmaioa
 * @DateTime 2020/4/22 9:14
 */
public class TreeDotUtils {
    
    private TreeDotUtils() {
    }
    
    /**
     * 获取指定对象下的所有子集
     */
    public static <T extends SumTree> List<SumTree<T>> convertListToTreeDot(Collection<T> tList, String parentId) {
        List<SumTree<T>> sumTrees = new ArrayList<>();
        List<T> list = new ArrayList<>();
        CollectionUtils.addAll(list, tList);
        if (StringUtil.isNotEmpty(parentId)) {
            List<T> data = list.stream().filter(t -> parentId.equals(t.getParentId())).collect(Collectors.toList());
            list.removeAll(data);
            Map<String, T> maps = tList.stream()
                    .collect(Collectors.toMap(T::getId, v -> v, (k1, k2) -> k2,
                            () -> new LinkedHashMap<>(tList.size(), 1)));
            Map<String, List<SumTree<T>>> parentsMap = getParentsMap(maps);
            for (int i = 0; i < data.size(); i++) {
                T t = data.get(i);
                if (!maps.containsKey(t.getParentId())) {
                    parentsMap.remove(t.getParentId());
                    SumTree<T> tSumTree = getTreeDotByT(t, maps, parentsMap);
                    sumTrees.add(tSumTree);
                }
            }
        }
        return sumTrees;
    }
    
    /**
     * 将List转换为Tree
     */
    public static <T extends SumTree> List<SumTree<T>> convertListToTreeDot(Collection<T> tList) {
        Map<String, T> maps = tList.stream()
                .collect(
                        Collectors.toMap(T::getId, v -> v, (k1, k2) -> k2, () -> new LinkedHashMap<>(tList.size(), 1)));
        return convertMapsToTreeDot(maps);
    }
    
    /**
     * 将List转换为Tree
     */
    public static <T extends SumTree> List<SumTree<T>> convertMapsToTreeDot(Map<String, T> maps) {
        List<SumTree<T>> sumTrees = new ArrayList<>();
        Map<String, List<SumTree<T>>> parentsMap = getParentsMap(maps);
        if (!maps.isEmpty()) {
            for (T t : maps.values()) {
                if (!maps.containsKey(t.getParentId())) {
                    parentsMap.remove(t.getParentId());
                    //不存在以父ID为ID的点，说明是当前点是顶级节点
                    SumTree<T> tSumTree = getTreeDotByT(t, maps, parentsMap);
                    sumTrees.add(tSumTree);
                }
            }
        }
        return sumTrees;
    }
    
    /**
     * 将List转换为Tree（个别过滤子集）
     */
    public static <T extends SumTree> List<SumTree<T>> convertListToTreeDotFilter(Collection<T> tList) {
        Map<String, T> maps = tList.stream()
                .collect(
                        Collectors.toMap(T::getId, v -> v, (k1, k2) -> k2, () -> new LinkedHashMap<>(tList.size(), 1)));
        return convertListToTreeDotFilterMaps(maps);
    }
    
    /**
     * 将List转换为Tree（个别过滤子集）(父ID必须为-1或者0)
     */
    public static <T extends SumTree> List<SumTree<T>> convertListToTreeDotFilterMaps(Map<String, T> maps) {
        List<SumTree<T>> sumTrees = new ArrayList<>();
        Map<String, List<SumTree<T>>> parentsMap = getParentsMap(maps);
        if (!maps.isEmpty()) {
            for (T t : maps.values()) {
                if (!maps.containsKey(t.getParentId())) {
                    parentsMap.remove(t.getParentId());
                    //不存在以父ID为ID的点，说明是当前点是顶级节点
                    SumTree<T> tSumTree = getTreeDotByT(t, maps, parentsMap);
                    if ("-1".equals(tSumTree.getParentId()) || "0".equals(tSumTree.getParentId())) {
                        sumTrees.add(tSumTree);
                    }
                }
            }
        }
        return sumTrees;
    }
    
    private static <T extends SumTree> Map<String, List<SumTree<T>>> getParentsMap(Map<String, T> maps) {
        Map<String, List<SumTree<T>>> parentsMap = new LinkedHashMap<>(maps.size(), 1);
        for (T value : maps.values()) {
            List<SumTree<T>> childs;
            if (parentsMap.containsKey(value.getParentId())) {
                childs = parentsMap.get(value.getParentId());
            } else {
                childs = new LinkedList<>();
            }
            childs.add(value);
            parentsMap.put(value.getParentId(), childs);
        }
        return parentsMap;
    }
    
    /**
     * 获取指定父点的子树
     *
     * @param parentTreeDot 父点
     * @return java.util.List<cn.eshore.common.entity.Tree < T>>
     * @MethosName getChildTreeList
     * @Author xiaowd
     * @Date 2020/4/22 10:02
     */
    private static <T extends SumTree> List<SumTree<T>> getChildTreeDotList(SumTree<T> parentTreeDot,
            Map<String, T> maps, Map<String, List<SumTree<T>>> parentsMap) {
        List<SumTree<T>> childTreeDotList;
        if (parentsMap.containsKey(parentTreeDot.getId())) {
            childTreeDotList = parentsMap.get(parentTreeDot.getId());
            childTreeDotList.forEach(t ->
                    //如果父ID是传递树点的ID，那么就是传递树点的子点
                    getTreeDotByT((T) t, maps, parentsMap));
        } else {
            childTreeDotList = Collections.emptyList();
        }
        return childTreeDotList;
    }
    
    /**
     * 根据实体获取TreeDot
     *
     * @return pri.xiaowd.layui.pojo.TreeDot<T>
     * @MethosName getTreeDotByT
     * @Author xiaowd
     * @Date 2020/5/4 22:17
     */
    private static <T extends SumTree> SumTree<T> getTreeDotByT(T sumTree, Map<String, T> maps,
            Map<String, List<SumTree<T>>> parentsMap) {
        List<SumTree<T>> children = getChildTreeDotList(sumTree, maps, parentsMap);
        sumTree.setHasChildren(!children.isEmpty());
        if (children.isEmpty()) {
            children = null;
        }
        sumTree.setChildren(children);
        return sumTree;
    }
    
}
