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
package com.kingcmaioa.yozo.utils;

public class DefaultResult<T> implements IResult<T> {
    
    private static final DefaultResult.SuccessResult SUCCESS = new DefaultResult.SuccessResult();
    
    private static final DefaultResult.FailResult FAIL = new DefaultResult.FailResult();
    
    private boolean successCode;
    
    private String message;
    
    private T data;
    
    public DefaultResult() {
    }
    
    public DefaultResult(boolean successCode, String message) {
        this(successCode, message, (T) null);
    }
    
    public DefaultResult(boolean successCode, T data) {
        this(successCode, (String) null, data);
    }
    
    public DefaultResult(boolean successCode, String message, T data) {
        this.successCode = successCode;
        this.message = message;
        this.data = data;
    }
    
    public static <T> DefaultResult<T> successResult() {
        return (DefaultResult<T>) SUCCESS;
    }
    
    public static <T> DefaultResult<T> successResult(T data) {
        return new DefaultResult<>(true, (String) null, data);
    }
    
    public static <T> DefaultResult<T> successResult(String message, T data) {
        return new DefaultResult<>(true, message, data);
    }
    
    public static <T> DefaultResult<T> failResult() {
        return (DefaultResult<T>) FAIL;
    }
    
    public static <T> DefaultResult<T> failResult(String message) {
        return new DefaultResult<>(false, message, null);
    }
    
    public static <T> DefaultResult<T> failResult(String message, T data) {
        return new DefaultResult<>(false, message, data);
    }
    
    public static <T> DefaultResult<T> failResult(T data) {
        return new DefaultResult<>(false, (String) null, data);
    }
    
    public static <T> DefaultResult<T> result(boolean success, String message, T data) {
        return new DefaultResult<>(success, message, data);
    }
    
    @Override
    public boolean isSuccessCode() {
        return this.successCode;
    }
    
    @Override
    public String getMessage() {
        return this.message;
    }
    
    @Override
    public T getData() {
        return this.data;
    }
    
    @Override
    public void setData(T obj) {
        this.data = obj;
    }
    
    private static class FailResult extends DefaultResult<Object> {
        
        public FailResult() {
            super(false, (String) null, (Object) null);
        }
    }
    
    private static class SuccessResult extends DefaultResult<Object> {
        
        public SuccessResult() {
            super(true, (String) null, (Object) null);
        }
    }
}
