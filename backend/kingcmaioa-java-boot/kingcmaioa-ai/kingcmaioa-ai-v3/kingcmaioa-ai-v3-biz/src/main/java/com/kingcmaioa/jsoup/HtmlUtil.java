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
package com.kingcmaioa.jsoup;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class HtmlUtil {
    
    private static final String TEXT = "text";
    
    private static final String IMG = "img";
    
    private HtmlUtil() {
    }
    
    public static HtmlContent html(String url) {
        return html(url, false);
    }
    
    public static HtmlContent html(String url, boolean image) {
        Document document = document(url);
        HtmlContent content = new HtmlContent();
        List<HtmlContent.Article> list = new ArrayList<>();
        if (document != null) {
            Element article = element(document);
            traverseNodes(article, list, image);
            content.setTitle(document.title());
            StringJoiner joiner = new StringJoiner(" ");
            for (HtmlContent.Article text : list) {
                if (TEXT.equals(text.getType())) {
                    joiner.add(text.getText());
                } else {
                    if (image) {
                        joiner.add(text.getImgUrl());
                    }
                }
            }
            content.setContent(joiner.toString());
            content.setHtml(article.html());
            content.setHtmlText(article.text());
            return content;
        }
        return content;
    }
    
    private static Element element(Document document) {
        if (document == null) {
            return null;
        }
        StringJoiner joiner = new StringJoiner(",");
        joiner.add("[data-testid=article]");
        joiner.add("#content_views");
        joiner.add("div.post_body");
        joiner.add("#abody");
        joiner.add("#chan_newsDetail");
        Element article = document.select(joiner.toString()).first();
        if (article != null) {
            return article;
        }
        return document.body();
    }
    
    private static Document document(String url) {
        try {
            return Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) "
                            + "Chrome/91.0.4472.124 Safari/537.36")
                    .get();
        } catch (Exception e) {
            return null;
        }
    }
    
    private static void traverseNodes(Node node, List<HtmlContent.Article> list, boolean image) {
        if (node instanceof TextNode textNode) {
            String text = textNode.text();
            if (!text.isEmpty()) {
                HtmlContent.Article item = new HtmlContent.Article();
                item.setType(TEXT);
                item.setText(text);
                list.add(item);
            }
        } else if (node instanceof Element element) {
            // 如果是图片元素，直接提取
            if (IMG.equals(element.tagName())) {
                HtmlContent.Article item = new HtmlContent.Article();
                item.setType(IMG);
                item.setImgUrl(element.attr("abs:src"));
                item.setAlt(element.attr("alt"));
                if (image) {
                    list.add(item);
                }
            } else {
                // 其他元素：递归处理其子节点，以保持内部顺序
                for (Node child : element.childNodes()) {
                    traverseNodes(child, list, image);
                }
            }
        }
    }
    
}
