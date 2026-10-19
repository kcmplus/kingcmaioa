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
package com.kingcmaioa.event;

import com.kingcmaioa.module.ProjectEvent;
import lombok.EqualsAndHashCode;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * 事件匹配
 */
@EqualsAndHashCode
public class ProjectEventKeyMatcher {
    
    protected final String expression;
    
    public ProjectEventKeyMatcher(String expression) {
        this.expression = expression;
    }
    
    public Predicate<ProjectEvent> getMatcher() {
        return null;
    }
    
    protected String getExpression() {
        return expression;
    }
    
    public boolean isMatch(ProjectEvent event) {
        return getMatcher().test(event);
    }
    
    /**
     * 文本直接匹配
     */
    public static class Text extends ProjectEventKeyMatcher {
        
        private final Predicate<ProjectEvent> matcher = target -> Objects.equals(target.getChannel(), getExpression());
        
        public Text(String expression) {
            super(expression);
        }
        
        @Override
        public Predicate<ProjectEvent> getMatcher() {
            return matcher;
        }
    }
    
    /**
     * 正则匹配 String.matches匹配
     */
    public static class Pattern extends ProjectEventKeyMatcher {
        
        private final Predicate<ProjectEvent> matcher = target -> target.getChannel().matches(expression);
        
        public Pattern(String expression) {
            super(expression);
        }
        
        @Override
        public Predicate<ProjectEvent> getMatcher() {
            return matcher;
        }
    }
    
    /**
     * SpEL表达式匹配
     */
    public static class Spel extends ProjectEventKeyMatcher {
        
        private static final ExpressionParser SPEL_EXPRESSION_PARSER = new SpelExpressionParser();
        
        private final Predicate<ProjectEvent> matcher = target -> {
            Expression expression1 = SPEL_EXPRESSION_PARSER.parseExpression(expression);
            return Boolean.TRUE.equals(expression1.getValue(target, Boolean.TYPE));
        };
        
        public Spel(String expression) {
            super(expression);
        }
        
        @Override
        public Predicate<ProjectEvent> getMatcher() {
            return matcher;
        }
    }
    
}
