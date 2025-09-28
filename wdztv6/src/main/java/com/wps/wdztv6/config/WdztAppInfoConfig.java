package com.wps.wdztv6.config;

public class WdztAppInfoConfig {
    public static String host = null;
    public static String ak = null;
    public static String sk = null;

    public static String templateWordId = String.valueOf(System.currentTimeMillis());
    public static String templateExcelId = String.valueOf(System.currentTimeMillis()+1);
    public static String templatePptId = String.valueOf(System.currentTimeMillis()+2);
    public static String templatePdfId = String.valueOf(System.currentTimeMillis()+3);
    public static String templateZipId = String.valueOf(System.currentTimeMillis()+4);
    public static String templateImgWaterId = "1001";

    public final static String[] templateTypes = {"docx","pptx","pdf","xlsx","png","zip"};

}
