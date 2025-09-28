package com.wps.wdztv6.service;

import com.wps.wdztv6.Wdztv6ApplicationTests;
import com.wps.wdztv6.common.R;
import com.wps.wdztv6.entity.ThirdFile;
import com.wps.wdztv6.utils.WPS4Util;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Log4j2
class FileServiceTest extends Wdztv6ApplicationTests {

    @Autowired
    FileService fileService;

    @Test
    void getFileByFileId() {
        R<ThirdFile> fileR = fileService.getFileByFileVersionId("file1-1");
        log.info("查询结果：{}",fileR);
    }

    @Test
    void getLatestFileByFileId() {
        R<ThirdFile> fileR = fileService.getLatestFileByFileId("file1");
        log.info("查询结果：{}",fileR);
    }

    @Test
    void saveFileNewVersion() {
    }

    @Test
    void getFileByVersion() {
    }

    @Test
    void getFileHistory() {
    }

    @Test
    void getFileSavePath() {

    }

    @Test
    void getTemplateFileInputStream() {
    }

    @Test
    void testGetFileByFileId() {
    }

    @Test
    void testGetLatestFileByFileId() {
    }

    @Test
    void testSaveFileNewVersion() {
    }

    @Test
    void testGetFileByVersion() {
    }

    @Test
    void testGetFileHistory() {
    }

    @Test
    void testGetFileSavePath() {
    }

    @Test
    void testGetTemplateFileInputStream() {

    }

    @Test
    void getTemplateSize() {
    }

    @Test
    void createFile() {
        R<ThirdFile> result = fileService.createTemplateFile("pdf");
        assert result.getResult() == 0;
        log.info("创建结果:{}",result.getData());
    }

    @Test
    void getFileByFileVersionId() {
    }

    @Test
    void testGetLatestFileByFileId1() {
    }

    @Test
    void testSaveFileNewVersion1() {
    }

    @Test
    void testGetFileByVersion1() {
    }

    @Test
    void testGetFileHistory1() {
    }

    @Test
    void testGetFileSavePath1() {
    }

    @Test
    void testGetFileSavePath2() {
    }

    @Test
    void getTemplateFile() {
    }

    @Test
    void testGetTemplateSize() {
    }

    @Test
    void testCreateFile() {
    }

    @Test
    void downloadFile() throws Exception {
        final String HOST = "http://101.133.233.169/open";
        final String CONTENT_TYPE = "application/json";
        String appid = "zy004";
        String appkey = "HHn8CnNTCMGBs8sbOgTB9xecEWtnu1lI";

        String url = "/api/cps/v1/download/0f4eaee866474b199be2f101c526ff45";

        WPS4Util.initAppInfo(appid,appkey);
        Map<String, String> signHeaders = WPS4Util.getSignatureHeaders(url,"GET",null,CONTENT_TYPE);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        for (Map.Entry<String, String> entry : signHeaders.entrySet()) {
            headers.add(entry.getKey(), entry.getValue());
        }


        //headers.add("Route-Key","0");

        byte[] body = restTemplate.exchange(HOST+url, HttpMethod.GET,new HttpEntity<>(headers),byte[].class).getBody();


        log.info("大小:{}",body.length);
    }

    @Test
    void getDownloadUrl() {
    }

    @Test
    void generateFileId() {
    }
}