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
package com.kingcmaioa.skills;

import com.alibaba.cloud.ai.graph.skills.SkillMetadata;
import com.alibaba.cloud.ai.graph.skills.registry.SkillRegistry;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class MsgSkillsRegistry implements SkillRegistry {
    
    private final String id;
    
    private final SkillRegistry delegate;
    
    private final Set<String> allowedNames;
    
    private final List<SkillMetadata> skillMetadataList;
    
    private static final Map<String, Set<String>> SKILLS_LIST = new ConcurrentHashMap<>();
    
    public MsgSkillsRegistry(String id, SkillRegistry delegate, Collection<String> allSkillNames) {
        this.id = id;
        this.delegate = delegate;
        Set<String> allowedSet = (allSkillNames == null) ? Set.of() : new HashSet<>(allSkillNames);
        List<SkillMetadata> metadataList = new ArrayList<>();
        Set<String> nameList = new HashSet<>();
        for (SkillMetadata skill : delegate.listAll()) {
            if (allowedSet.contains(skill.getName())) {
                nameList.add(skill.getName());
                metadataList.add(skill);
            }
        }
        this.allowedNames = nameList;
        this.skillMetadataList = metadataList;
    }
    
    @Override
    public Optional<SkillMetadata> get(String name) {
        if (!allowedNames.contains(name)) {
            return Optional.empty();
        }
        return delegate.get(name);
    }
    
    @Override
    public List<SkillMetadata> listAll() {
        return skillMetadataList;
    }
    
    @Override
    public boolean contains(String name) {
        return allowedNames.contains(name) && delegate.contains(name);
    }
    
    @Override
    public int size() {
        return listAll().size();
    }
    
    @Override
    public void reload() {
        delegate.reload();
    }
    
    @Override
    public String readSkillContent(String name) throws IOException {
        boolean allowed = contains(name);
        if (!allowed) {
            throw new IOException("Skill not allowed");
        }
        SKILLS_LIST.computeIfAbsent(id, k -> ConcurrentHashMap.newKeySet()).add(name);
        return delegate.readSkillContent(name);
    }
    
    @Override
    public String getSkillLoadInstructions() {
        // 自定义只包含允许技能的指令
        return "Allowed skills: " + String.join(", ", allowedNames) + ".";
    }
    
    @Override
    public String getRegistryType() {
        return "FilteredSkillRegistry(" + delegate.getRegistryType() + ")";
    }
    
    @Override
    public SystemPromptTemplate getSystemPromptTemplate() {
        return delegate.getSystemPromptTemplate();
    }
    
    public static Set<String> getSkillsList(String id) {
        return SKILLS_LIST.get(id);
    }
    
    public static void removeSkillsList(String id) {
        SKILLS_LIST.remove(id);
    }
    
}
