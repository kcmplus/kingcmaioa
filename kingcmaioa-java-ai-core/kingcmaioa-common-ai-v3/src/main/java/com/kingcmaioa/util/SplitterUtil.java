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

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.SegmentModel;
import org.apache.commons.lang3.StringUtils;
import org.springframework.ai.embedding.EmbeddingModel;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SplitterUtil {
    
    public static List<SegmentModel> regex(String regex, String content, boolean merge, int maxSizeChars,
            int maxOverChars) {
        String[] splitList = content.split(regex);
        List<String> contentList = new ArrayList<>();
        for (String text : splitList) {
            if (StringUtils.isNotEmpty(text)) {
                contentList.addAll(token(text, maxSizeChars));
            }
        }
        
        List<String> textList = new ArrayList<>();
        if (merge) {
            List<String> mergeTextList = splitWithOverlap(contentList, maxSizeChars, maxOverChars);
            textList.addAll(mergeTextList);
        } else {
            textList.addAll(contentList);
        }
        
        List<SegmentModel> list = new ArrayList<>();
        for (String text : textList) {
            SegmentModel model = new SegmentModel();
            model.setText(text);
            list.add(model);
        }
        return list;
    }
    
    private static List<String> splitWithOverlap(List<String> contentList, int maxSizeChars, int maxOverChars) {
        if (contentList == null || contentList.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        for (String item : contentList) {
            if (item.length() >= maxSizeChars) {
                result.add(item);
                continue;
            }
            if (!result.isEmpty()) {
                String last = result.get(result.size() - 1);
                if ((last.length() + item.length()) < maxSizeChars) {
                    result.set(result.size() - 1, last + item);
                    continue;
                }
            }
            result.add(item);
        }
        
        maxOverChars(result, maxSizeChars, maxOverChars);
        return result;
    }
    
    private static void maxOverChars(List<String> result, int maxSizeChars, int maxOverChars) {
        if (maxOverChars > 0) {
            for (int i = 1; i < result.size(); i++) {
                String current = result.get(i);
                if ((current.length() + maxOverChars) < maxSizeChars) {
                    String prev = result.get(i - 1);
                    int take = Math.min(prev.length(), maxOverChars);
                    String suffix = prev.substring(prev.length() - take); // 取最后 take 个字符
                    if (!suffix.isEmpty()) {
                        result.set(i, suffix + current);
                    }
                }
            }
        }
    }
    
    /**
     * 无重叠合并：将片段按最大长度拼接，不添加任何重叠前缀
     */
    private static List<String> mergeWithoutOverlap(List<String> fragments, int maxSize) {
        List<String> result = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        for (String frag : fragments) {
            if (builder.length() + frag.length() <= maxSize) {
                builder.append(frag);
            } else {
                // 当前块已满，保存并开启新块
                if (!builder.isEmpty()) {
                    result.add(builder.toString());
                    builder.setLength(0);
                }
                // 如果单个片段本身超过
                if (frag.length() > maxSize) {
                    result.addAll(token(frag, maxSize));
                } else {
                    builder.append(frag);
                }
            }
        }
        if (!builder.isEmpty()) {
            result.add(builder.toString());
        }
        return result;
    }
    
    public static List<String> token(String content, int maxChars) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < content.length(); i += maxChars) {
            result.add(content.substring(i, Math.min(i + maxChars, content.length())));
        }
        return result;
    }
    
    public static List<SegmentModel> sentence(String content, EmbeddingModel vectorModel, int maxSizeChars,
            int maxOverChars, double thresholdNum) {
        if (content == null || content.isEmpty()) {
            return new ArrayList<>();
        }
        
        double raw = 1.0 - (thresholdNum / 100.0);
        double threshold = Math.min(0.95, Math.max(0.05, raw));
        
        List<String> sentences = patternText(content);
        if (sentences.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<float[]> sentenceVectors = new ArrayList<>();
        try {
            for (String sentence : sentences) {
                sentenceVectors.add(vectorModel.embed(sentence));
            }
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
        
        List<String> segments = new ArrayList<>();
        List<String> currentSentences = new ArrayList<>();
        int currentLength = 0;
        int separatorLen = 1; // 句子间连接符长度（此处为空串，故为1？实际为0，但原代码设为1，保持原意）
        
        for (int i = 0; i < sentences.size(); i++) {
            String sentence = sentences.get(i);
            int sentenceLen = sentence.length();
            
            // 超长句子单独处理
            if (sentenceLen > maxSizeChars) {
                flushCurrentSegment(segments, currentSentences);
                currentLength = 0;
                int start = 0;
                while (start < sentenceLen) {
                    int end = Math.min(start + maxSizeChars, sentenceLen);
                    segments.add(sentence.substring(start, end));
                    start = end;
                }
                continue;
            }
            
            // 判断是否需要分段
            boolean shouldSplit = false;
            int addedLength = currentLength + (currentLength > 0 ? separatorLen : 0) + sentenceLen;
            if (addedLength > maxSizeChars) {
                shouldSplit = true;
            } else if (!currentSentences.isEmpty()) {
                double similarity = cosineSimilarity(sentenceVectors.get(i - 1), sentenceVectors.get(i));
                if (similarity < threshold) {
                    shouldSplit = true;
                }
            }
            
            if (shouldSplit) {
                flushCurrentSegment(segments, currentSentences);
                segments.add(sentence);
                currentSentences.clear();
                currentLength = 0;
            } else {
                currentSentences.add(sentence);
                currentLength = addedLength;
            }
        }
        
        flushCurrentSegment(segments, currentSentences);
        
        // 添加重叠部分
        maxOverChars(segments, maxSizeChars, maxOverChars);
        
        List<SegmentModel> list = new ArrayList<>();
        for (String text : segments) {
            SegmentModel model = new SegmentModel();
            model.setText(text);
            list.add(model);
        }
        
        return list;
    }
    
    /**
     * 将句子列表指定范围拼接成字符串
     */
    private static String joinSentences(List<String> sentences, int start, int end) {
        List<String> sb = new ArrayList<>();
        for (int i = start; i <= end && i < sentences.size(); i++) {
            sb.add(sentences.get(i));
        }
        return String.join("", sb);
    }
    
    /**
     * 按句子边界切分文本
     */
    private static List<String> patternText(String text) {
        List<String> sentences = new ArrayList<>();
        Pattern pattern = Pattern.compile("(?<=[。？！])\\s*");
        Matcher matcher = pattern.matcher(text);
        int lastEnd = 0;
        while (matcher.find()) {
            int endIdx = matcher.end();
            String sent = text.substring(lastEnd, endIdx).trim();
            if (!sent.isEmpty()) {
                sentences.add(sent);
            }
            lastEnd = endIdx;
        }
        if (lastEnd < text.length()) {
            String lastSent = text.substring(lastEnd).trim();
            if (!lastSent.isEmpty()) {
                sentences.add(lastSent);
            }
        }
        return sentences;
    }
    
    private static void flushCurrentSegment(List<String> segments, List<String> currentSentences) {
        if (currentSentences.isEmpty()) {
            return;
        }
        String segment = joinSentences(currentSentences, 0, currentSentences.size() - 1);
        segments.add(segment);
        currentSentences.clear();
    }
    
    /**
     * 计算两个向量的余弦相似度
     */
    private static double cosineSimilarity(float[] v1, float[] v2) {
        if (v1.length != v2.length) {
            throw new IllegalArgumentException("向量维度不一致");
        }
        double dot = 0;
        double norm1 = 0;
        double norm2 = 0;
        for (int i = 0; i < v1.length; i++) {
            dot += v1[i] * v2[i];
            norm1 += v1[i] * v1[i];
            norm2 += v2[i] * v2[i];
        }
        if (norm1 == 0 || norm2 == 0) {
            return 0;
        }
        double sim = dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
        return Math.max(0, Math.min(1, sim));
    }
}
