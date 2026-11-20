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

import lombok.Data;

@Data
public class FunctionContent {
    
    public static final String GET_NUM = "function getNum(val) {\n" + "return isNaN(val) ? 0 : Number(val)\n" + "};";
    
    public static final String SUM =
            "function SUM() {\n" + "var value = 0\n" + "for (var i = 0; i < arguments.length; i++) {\n"
                    + "value += getNum(arguments[i])\n" + "}\n" + "return value\n" + "};";
    
    public static final String SUBTRACT =
            "function SUBTRACT(num1, num2) {\n" + "return getNum(num1) - getNum(num2)\n" + "};";
    
    public static final String PRODUCT =
            "function PRODUCT() {\n" + "var value = 1\n" + "for (var i = 0; i < arguments.length; i++) {\n"
                    + "value = value * getNum(arguments[i])\n" + "}\n" + "return value\n" + "};";
    
    public static final String DIVIDE =
            "function DIVIDE(num1, num2) {\n" + "return getNum(num1) / (getNum(num2) === 0 ? 1 : getNum(num2))\n"
                    + "};";
    
    public static final String COUNT =
            "function COUNT() {\n" + "var value = 0\n" + "for (var i = 0; i < arguments.length; i++) {\n" + "value ++\n"
                    + " }\n" + " return value\n" + "};";
    
    public static final String MAX =
            "function MAX() {\n" + "if (arguments.length === 0) return 0;\n" + "var maxVal = getNum(arguments[0]);\n"
                    + "for (var i = 1; i < arguments.length; i++) {\n" + "var current = getNum(arguments[i]);\n"
                    + "if (current > maxVal) maxVal = current;\n" + "}\n" + "return maxVal\n" + "};";
    
    public static final String MIN =
            "function MIN() {\n" + "if (arguments.length === 0) return 0;\n" + "var minVal = getNum(arguments[0]);\n"
                    + "for (var i = 1; i < arguments.length; i++) {\n" + "var current = getNum(arguments[i]);\n"
                    + "if (current < minVal) minVal = current;\n" + "}\n" + "return minVal\n" + "};";
    
    public static final String MOD =
            "function MOD(num1, num2) {\n" + "var divisor = getNum(num2);\n" + "if (divisor === 0) return 0;\n"
                    + "return getNum(num1) % divisor\n" + "};";
    
    public static final String ROUND = "function ROUND(num, decimalPlaces) {\n" + "var number = getNum(num);\n"
            + "var places = getNum(decimalPlaces) || 0;\n" + "var factor = Math.pow(10, places);\n"
            + "return Math.round(number * factor) / factor\n" + "};";
    
    public static final String AVERAGE =
            "function AVERAGE() {\n" + "  if (!arguments.length) return 0;\n" + "  var sum = 0;\n"
                    + "  for (var i = 0; i < arguments.length; i++) {\n" + "    sum += getNum(arguments[i]);\n"
                    + "  }\n" + "  var value = sum / arguments.length;\n" + "  return value;\n" + "}";
    
    public static final String ABS = "function ABS(num) {\n" + "  return Math.abs(num);\n" + "}";
    
    public static final String INT = "function INT(num) {\n" + "  return Math.trunc(getNum(num));\n" + "}";
    
    public static final String POWER =
            "function POWER(num, exponent) {\n" + "  return Math.pow(getNum(num), getNum(exponent));\n" + "}";
    
    public static final String FIXED = "function FIXED(num, decimals) {\n" + "  var newDecimals = getNum(decimals);\n"
            + "  if (!newDecimals || newDecimals < 0) newDecimals = 0;\n"
            + "  return getNum(num).toFixed(newDecimals);\n" + "}";
    
    public static final String SQRT = "function SQRT(num) {\n" + "  return Math.sqrt(getNum(num));\n" + "}";
    
    public static final String LARGE =
            "function LARGE(array, k) {\n" + "  if (!Array.isArray(array) || k <= 0 || k > array.length) {\n"
                    + "    return null;\n" + "  }\n" + "  var list = [];\n"
                    + "  for (var i = 0; i < array.length; i++) {\n" + "    list.push(getNum(array[i]));\n" + "  }\n"
                    + "  var sortedArray = list.sort(function (a, b) {\n" + "    return b - a;\n" + "  });\n"
                    + "  return sortedArray[k - 1];\n" + "}";
    
    public static final String SMALL =
            "function SMALL(array, k) {\n" + "  if (!Array.isArray(array) || k <= 0 || k > array.length) {\n"
                    + "    return null;\n" + "  }\n" + "  var list = [];\n"
                    + "  for (var i = 0; i < array.length; i++) {\n" + "    list.push(getNum(array[i]));\n" + "  }\n"
                    + "  var sortedArray = list.sort(function (a, b) {\n" + "    return a - b;\n" + "  });\n"
                    + "  return sortedArray[k - 1];\n" + "}";
    
    private FunctionContent() {
    }
}
