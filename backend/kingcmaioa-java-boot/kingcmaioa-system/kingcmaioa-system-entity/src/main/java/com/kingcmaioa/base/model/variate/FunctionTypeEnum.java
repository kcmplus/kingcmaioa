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
package com.kingcmaioa.base.model.variate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public enum FunctionTypeEnum {
    
    SUM("SUM", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">SUM</span>函数可以获取一组数值的总和</li>\n"
            + "        <li>用法：<span class=\"formula-name\">SUM</span>(数值1,数值2,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">SUM</span>(语文成绩，数学成绩)返回两门课程总分</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    MAX("MAX", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">MAX</span>函数可以获取一组数值的最大值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">MAX</span>(数字1,数字2,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">MAX</span>(语文成绩,数学成绩,英语成绩)返回三门课程中的最高分</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    MIN("MIN", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">MIN</span>函数可以获取一组数值的最小值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">MIN</span>(数字1,数字2,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">MIN</span>(语文成绩,数学成绩,英语成绩)返回三门课程中的最低分</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    PRODUCT("PRODUCT", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">PRODUCT</span>函数可以获取一组数值的乘积</li>\n"
            + "        <li>用法：<span class=\"formula-name\">PRODUCT</span>(数值1,数值2,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">PRODUCT</span>(单价，数量)获取总价，即单价和数量的乘积</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    ROUND("ROUND", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">ROUND</span>函数可以将数字四舍五入到指定的位数</li>\n"
            + "        <li>用法：<span class=\"formula-name\">ROUND</span>ROUND(数字,数字位数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">ROUND</span>ROUND(3.1485,2)返回3.15</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    COUNT("COUNT", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">COUNT</span>函数可以获取参数的数量</li>\n"
            + "        <li>用法：<span class=\"formula-name\">COUNT</span>(值,值,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">COUNT</span>(小王,小李)返回2,即人员数量</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    DIVIDE("DIVIDE", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">DIVIDE</span>函数可以返回数值相除</li>\n"
            + "        <li>用法：<span class=\"formula-name\">DIVIDE</span>(被除数,除数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">DIVIDE</span>(总价，单价)获取数量，即总价除单价</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    SUBTRACT("SUBTRACT", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">SUBTRACT</span>函数可以返回数值相减</li>\n"
            + "        <li>用法：<span class=\"formula-name\">SUBTRACT</span>(被减数,减数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">SUBTRACT</span>(总收入，总支出)返回收支总利润</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    MOD("MOD", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">MOD</span>函数可以获取两数相除的余数</li>\n"
            + "        <li>用法：<span class=\"formula-name\">MOD</span>(被除数,除数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">MOD</span>(4,3)返回1，也就是4/3的余数</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    ABS("ABS", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">ABS</span>函数可以获取一个数的绝对值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">ABS</span>(数字)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">ABS</span>(-8)可以返回8，也就是-8的绝对值</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    INT("INT", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">INT</span>函数可以获取一个数的整数部分</li>\n"
            + "        <li>用法：<span class=\"formula-name\">INT</span>(数字)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">INT</span>(3.1415)返回3，也就是3.1415的整数部分</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    POWER("POWER", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">POWER</span>函数可以获取数字乘幂的结果</li>\n"
            + "        <li>用法：<span class=\"formula-name\">POWER</span>(数字,指数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">POWER</span>(3，2)返回9，也就是3的2次方</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    FIXED("FIXED", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">FIXED</span>函数可将数字舍入到指定的小数位数并输出为文本</li>\n"
            + "        <li>用法：<span class=\"formula-name\">FIXED</span>(数字,小数位数)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">FIXED</span>(3.1415,2)返回\"3.14\" </li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    SQRT("SQRT", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">SQRT</span>函数可以获取一个数字的正平方根</li>\n"
            + "        <li>用法：<span class=\"formula-name\">SQRT</span>(数字)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">SQRT</span>(9)返回3，也就是9的正平方根 </li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    LARGE("LARGE", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">LARGE</span>函数可以获取数据集中第k个最大值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">LARGE</span>(数组,k)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">LARGE</span>(学生成绩.数学成绩,1)返回子表单\"学生成绩\"中排名第1的\"数学成绩\"</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数"),
    SMALL("SMALL", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">SMALL</span>函数可以返回数据集中第k个最小值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">SMALL</span>(数组,k)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">SMALL</span>(学生成绩.数学成绩, 1)"
            + "返回子表单\"学生成绩\"中排名倒数第一的\"数学成绩\"</li>\n" + "        </ul>", FunctionCategory.MATH,
            "数学函数"),
    AVERAGE("AVERAGE", "<ul class=\"formula-desc-wrapper\">\n"
            + "        <li><span class=\"formula-name\">AVERAGE</span>函数可以获取一组数值的算术平均值</li>\n"
            + "        <li>用法：<span class=\"formula-name\">AVERAGE</span>(数字1,数字2,...)</li>\n"
            + "        <li>示例：<span class=\"formula-name\">AVERAGE</span>(语文成绩,数学成绩, 英语成绩)返回三门课程的平均分</li>\n"
            + "        </ul>", FunctionCategory.MATH, "数学函数");
    
    private final String functionName;
    
    private final String description;
    
    private final FunctionCategory category;
    
    private final String subCategory;
    
    FunctionTypeEnum(String functionName, String description, FunctionCategory category, String subCategory) {
        this.functionName = functionName;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
    }
    
    public static FunctionTypeEnum getByFunctionName(String functionName) {
        for (FunctionTypeEnum function : values()) {
            if (function.functionName.equalsIgnoreCase(functionName)) {
                return function;
            }
        }
        return null;
    }
    
    public static List<FunctionTypeEnum> getByCategory(String category) {
        
        if (category.equals(FunctionCategory.ALL.getCategoryName())) {
            return Arrays.asList(values());
        }
        return Arrays.stream(values())
                .filter(func -> Objects.equals(func.subCategory, category))
                .collect(Collectors.toList());
    }
    
    public String getFunctionName() {
        return functionName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public FunctionCategory getCategory() {
        return category;
    }
    
    public String getSubCategory() {
        return subCategory;
    }
    
}



