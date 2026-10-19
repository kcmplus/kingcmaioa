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
package com.kingcmaioa.wrapper;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.handler.IRestHandler;
import com.kingcmaioa.util.StringUtil;
import lombok.Cleanup;
import org.springframework.http.MediaType;
import org.springframework.util.StringUtils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Response封装 处理类型: application/json
 */
public class MyResponseWrapper extends HttpServletResponseWrapper {
    
    private final List<IRestHandler> handlers;
    
    private final boolean supportResponse;
    
    private ByteArrayOutputStream buffer;
    
    private ServletOutputStream out = null;
    
    private PrintWriter writer = null;
    
    public MyResponseWrapper(HttpServletResponse resp, List<IRestHandler> handlers) {
        super(resp);
        this.handlers = handlers.stream().filter(IRestHandler::supportResponse).collect(Collectors.toList());
        supportResponse = !this.handlers.isEmpty();
        //返回处理器顺序翻转
        Collections.reverse(this.handlers);
        if (supportResponse) {
            buffer = new ByteArrayOutputStream();
        }
    }
    
    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        if (supportResponse) {
            if (out == null) {
                out = new WapperedOutputStream(buffer);
            }
            return out;
        } else {
            return super.getOutputStream();
        }
    }
    
    @Override
    public PrintWriter getWriter() throws IOException {
        if (supportResponse) {
            if (writer == null) {
                writer = new PrintWriter(new OutputStreamWriter(buffer, this.getCharacterEncoding()));
            }
            return writer;
        } else {
            return super.getWriter();
        }
    }
    
    @Override
    public void flushBuffer() throws IOException {
        if (supportResponse) {
            if (out != null) {
                out.flush();
            }
            if (writer != null) {
                writer.flush();
            }
        } else {
            super.flushBuffer();
        }
    }
    
    @Override
    public void reset() {
        if (supportResponse) {
            buffer.reset();
        } else {
            super.reset();
        }
    }
    
    public void doFinal() throws IOException {
        if (supportResponse) {
            flushBuffer();
            if (buffer.size() > 0) {
                byte[] byteArray = buffer.toByteArray();
                if (supportResponse && isJsonBodyRequest()) {
                    getResponse().setContentLength(-1);
                    getResponse().setCharacterEncoding(GlobalConst.DEFAULT_CHARSET_STR);
                    String data = new String(byteArray, GlobalConst.DEFAULT_CHARSET);
                    for (IRestHandler handler : handlers) {
                        data = handler.processResponse(data);
                    }
                    writeResponse(data);
                    return;
                }
                writeResponse(byteArray);
            }
        }
    }
    
    private void writeResponse(String responseString) throws IOException {
        @Cleanup PrintWriter printWriter = getResponse().getWriter();
        printWriter.write(responseString);
        printWriter.flush();
        printWriter.close();
    }
    
    private void writeResponse(byte[] responseData) throws IOException {
        ServletOutputStream outputStream = getResponse().getOutputStream();
        outputStream.write(responseData);
        outputStream.flush();
        outputStream.close();
    }
    
    protected boolean isJsonBodyRequest() {
        String contentType = getResponse().getContentType();
        return StringUtil.isNotEmpty(contentType) && StringUtils.substringMatch(contentType, 0,
                MediaType.APPLICATION_JSON_VALUE);
    }
    
    private static class WapperedOutputStream extends ServletOutputStream {
        
        private ByteArrayOutputStream bos = null;
        
        public WapperedOutputStream(ByteArrayOutputStream stream) {
            bos = stream;
        }
        
        @Override
        public void write(int b) {
            bos.write(b);
        }
        
        @Override
        public boolean isReady() {
            return false;
        }
        
        @Override
        public void setWriteListener(WriteListener writeListener) {
        }
        
    }
}
