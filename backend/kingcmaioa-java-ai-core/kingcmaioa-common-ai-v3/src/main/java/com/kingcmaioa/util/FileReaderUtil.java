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

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.extractor.ExtractorFactory;
import org.apache.poi.extractor.POITextExtractor;
import org.apache.tika.Tika;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.File;
import java.io.FileInputStream;

public class FileReaderUtil {
    
    private static final Tika TIKA = new Tika();
    
    public static String readFile(File file) {
        if (file == null || !file.exists() || file.isDirectory()) {
            return "";
        }
        String fileName = file.getName();
        String ext = getFileExtension(fileName).toLowerCase();
        switch (ext) {
            case "pdf":
                return readPdf(file);
            case "docx":
            case "doc":
                return readWord(file);
            case "txt":
                return readTxt(file);
            case "md":
                return readMarkdown(file);
            case "xlsx":
            case "xls":
                return readExcel(file);
            case "csv":
                return readCsv(file);
            case "html":
                return readHtml(file);
            default:
                return "";
        }
    }
    
    private static String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot == -1) {
            return "";
        }
        return fileName.substring(lastDot + 1);
    }
    
    private static String readPdf(File file) {
        try (PDDocument document = Loader.loadPDF(file)) {
            if (document.isEncrypted()) {
                return "";
            }
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readWord(File file) {
        try (POITextExtractor extractor = ExtractorFactory.createExtractor(file)) {
            return extractor.getText();
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readTxt(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return TIKA.parseToString(fis);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readMarkdown(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return TIKA.parseToString(fis);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readExcel(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return TIKA.parseToString(fis);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readCsv(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return TIKA.parseToString(fis);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
    private static String readHtml(File file) {
        try {
            Document doc = Jsoup.parse(file);
            return doc.text();
        } catch (Exception e) {
            e.getStackTrace();
        }
        return "";
    }
    
}
