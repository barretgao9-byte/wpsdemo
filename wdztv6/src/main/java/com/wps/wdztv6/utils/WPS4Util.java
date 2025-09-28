package com.wps.wdztv6.utils;

import lombok.Data;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpMethod;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.wps.wdztv6.common.HttpPostUtil;
import com.wps.wdztv6.config.WdztAppInfoConfig;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

@Log4j2
public class WPS4Util {

    public final static String HTTP_HEADER_WPS_DOCS_DATE = "Wps-Docs-Date";
    public final static String HTTP_HEADER_WPS_DOCS_AUTHORIZATION = "Wps-Docs-Authorization";
    public final static String HTTP_HEADER_CONTENT_TYPE = "Content-Type";
    public final static String WPS_SIGNATURE_VERSION = "WPS-4";

    public final static String[] WORD_EXT = {"doc","dot","wps","wpt","docx","dotx","docm","dotm","rtf","txt"};
    public final static String[] EXCEL_EXT = {"xls","xlt","et","xlsx","xltx","xlsm","xltm","csv"};
    public final static String[] PPT_EXT = {"ppt","pptx","pptm","ppsx","ppsm","pps","potx","potm","dpt","dps"};
    public final static String[] PDF_EXT = {"pdf", "ofd"};

    public final static String[] X_EXT = {"jpeg","jpg","png","gif","bmp","tif","tiff","svg","psd",
            "tar","zip","7z","gz","rar",
            "md",
            "c","cpp","java","js","css","lrc","h","asm","s","asp","bat","bas","prg","cmd","xml"};
    private static String appId; // 应用id
    private static String secretKey; // 应用秘钥

    public static void initAppInfo(String appId, String secretKey) {
        WPS4Util.appId = appId;
        WPS4Util.secretKey = secretKey;
    }


    /**
     * 根据文件名，获取文件类型
     * @param filename 文件名
     * @return 文件类型 w p s f
     */
    public static String getFileType(String filename){
        if(StringUtils.isEmpty(filename)){
            return null;
        }
        int index = filename.lastIndexOf('.');
        if (index == -1){
            return null;
        }
        String ext = filename.substring(index+1);
        for (String element : WORD_EXT) {
            if (StringUtils.equalsIgnoreCase(ext, element)) {
                return "w";
            }
        }
        for (String item : EXCEL_EXT) {
            if (StringUtils.equalsIgnoreCase(ext, item)) {
                return "s";
            }
        }
        for (String value : PPT_EXT) {
            if (StringUtils.equalsIgnoreCase(ext, value)) {
                return "p";
            }
        }
        for (String s : PDF_EXT) {
            if (StringUtils.equalsIgnoreCase(ext, s)) {
                return "f";
            }
        }
        for (String s : X_EXT) {
            if (StringUtils.equalsIgnoreCase(ext, s)) {
                return "x";
            }
        }
        return null;
    }

    /**
     * 获取请求body MD5
     * @param content 请求body
     * @return
     */
    private static String getContentSha256(String content) {
        if (StringUtils.isBlank(content)) {
            return "";
        } else {
            return DigestUtils.sha256Hex(content);
        }
    }

    /**
     * 获取日期字符串
     *
     * @param date
     * @return
     */
    private static String getGMTDateString(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("GMT"));
        return format.format(date);
    }

    /**
     * 获取WPS Authorization
     * @param ver
     * @param httpMethod
     * @param uriWithQuerystring
     * @param contentSha256
     * @param dateString
     * @param contentType
     * @return
     */
    private static String getWpsAuthorization(String ver,String httpMethod,String uriWithQuerystring, String contentSha256, String dateString, String contentType) throws Exception {
        String signatureStr = String.format("%s%s%s%s%s%s",ver,httpMethod,
                uriWithQuerystring,contentType,dateString,contentSha256);
        log.info("要签名的值:{}",signatureStr);
        return String.format("WPS-4 %s:%s",appId,EncryptionUtil.HMACSHA256(signatureStr,secretKey));
    }

    /**
     * 获取带签名的HTTP请求头
     * 功能描述:
     * 生成包含签名信息的HTTP请求头，主要用于WPS文档服务的请求验证。
     * 详细步骤描述:
     * 1. 判断uriWithQuerystring是否为空，如果为空，将其设置为一个空字符串。
     * 2. 判断contentType是否为空，如果为空，将其设置为"application/json"。
     * 3. 调用getContentSha256方法计算请求内容的SHA-256哈希值。
     * 4. 调用getGMTDateString方法获取当前日期的GMT字符串。
     * 5. 调用getWpsAuthorization方法生成WPS授权头信息。
     * 6. 创建一个Map对象headers，用于存放HTTP头信息。
     * 7. 将生成的授权信息、内容类型和日期依次放入headers中。
     * 8. 记录生成的头信息日志。
     * 9. 返回包含签名信息的HTTP请求头。
     * @param uriWithQuerystring 包含查询字符串的URI（路径和参数），类型为字符串；
     * @param httpMethod         HTTP方法（GET, POST, PUT等），类型为字符串；
     * @param content            请求内容，类型为字符串；
     * @param contentType        内容类型，类型为字符串；
     * @return 包含签名信息的HTTP请求头，类型为Map<String, String>。
     * @throws Exception 当生成签名过程中出现错误时抛出异常。
     */
    public static Map<String, String> getSignatureHeaders(String uriWithQuerystring,String httpMethod, String content, String contentType) throws Exception {
        if (uriWithQuerystring == null) {
            uriWithQuerystring = "";
        }
        if (contentType == null) {
            contentType = "application/json";
        }
        String contentSha256 = getContentSha256(content);
        String dateString = getGMTDateString(new Date());
        String authorization = getWpsAuthorization(WPS_SIGNATURE_VERSION,httpMethod,
                uriWithQuerystring,contentSha256, dateString, contentType);

        Map<String, String> headers = new HashMap<>();
        headers.put(WPS4Util.HTTP_HEADER_WPS_DOCS_AUTHORIZATION, authorization);
        headers.put(WPS4Util.HTTP_HEADER_CONTENT_TYPE, contentType);
        headers.put(WPS4Util.HTTP_HEADER_WPS_DOCS_DATE, dateString);
        log.info("签名结果: {} -> {}",WPS4Util.HTTP_HEADER_WPS_DOCS_AUTHORIZATION,authorization);
        log.info("签名结果: {} -> {}",WPS4Util.HTTP_HEADER_CONTENT_TYPE,contentType);
        log.info("签名结果: {} -> {}",WPS4Util.HTTP_HEADER_WPS_DOCS_DATE,dateString);
        return headers;
    }


    public static void main(String[] args) throws Exception {
        String contentType = "application/json";
        String uriWithQuerystring = "/api/edit/v1/files/1661841425405/link?type=w";
        String body = "";
        // 获取签名请求头
        String appId = "AKyAYlPgfRjnFBGV";
        String secretKey = "FPLVEBJfEsNVrBkBIShJAmwiufvJIqZy";
        WPS4Util.initAppInfo(appId, secretKey);
        Map<String, String> headers = WPS4Util.getSignatureHeaders(uriWithQuerystring, "GET",body, contentType);
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        SimpleDateFormat format = new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("GMT"));
        System.out.println(format.format(new Date()));
    }


}

