package com.wps.wdztv6;


import com.alibaba.fastjson.JSON;
import com.wps.wdztv6.api.common.WdztCommonApi;
import com.wps.wdztv6.api.edit.WdztEditApi;
import com.wps.wdztv6.api.operate.WdztOperateApi;
import com.wps.wdztv6.api.request.ImageOperateRequest;
import com.wps.wdztv6.api.request.WrapHeaderRequest;
import com.wps.wdztv6.api.response.*;
import com.wps.wdztv6.config.WdztAppinfoProperties;
import com.wps.wdztv6.utils.EncryptionUtil;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.UUID;

@Log4j2
public class ApiTests extends Wdztv6ApplicationTests{

    final String[] docxFile = {"http://test.foglotus.com/测试文件.docx", "测试文件.docx"};
    // 有限制编辑密码的文档
    final String[] docxFileLock = {"http://test.foglotus.com/决定书.doc", "lock.doc"};

    final String wdztDocumentPasswordAesKey = "XDWe0nNGxTg2yD8Gb3uUapkoA8XtKvq3";

    @Autowired
    WdztAppinfoProperties wdztappinfo;
    // 测试文档转换，word转pdf

    @Test
    void contextLoads(){
        log.info("文档中台配置:{}", wdztappinfo);
    }

    @Test
    public void testWdztGetOnlineMember(){
        try {
            EditCooperatorsResponse result = WdztEditApi.getLinkCooperator(
                    wdztappinfo.getHost(),
                    "1666577326697"
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    @Test
    public void testWdztLicenceInfo(){
        try {
            String result = WdztCommonApi.getLicenceDetail(
                    wdztappinfo.getHost()
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }
    // 测试文档转换
    @Test
    public void testWdztTransform(){
        try {
            FormatConvertResponse result = WdztOperateApi.convertFile(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    docxFile[0],
                    docxFile[1],
                    "pdf"
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试书签替换
    @Test
    public void testWdztBookReplace(){
        ArrayList<WrapHeaderRequest.Sample> samples = new ArrayList<>();
        samples.add(WrapHeaderRequest.Sample.builder()
                        .bookmark("content")
                        .text("标签替换内容")
                        .type("TEXT")
                        .build());
        try {
            WrapHeaderResponse result = WdztOperateApi.wrapHeader(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    samples
                    );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试文档内容处理，如清稿
    @Test
    public void testWdztContentOperate(){
        try {
            OperateContentResponse result = WdztOperateApi.contentOperateClean(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx"
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试文档合并
    @Test
    public void testDocumentMerge(){
        try {
            DocumentMergeResponse result = WdztOperateApi.mergeFile(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    "http://test.foglotus.com/lock.docx",
                    "lock.docx"
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试文档拆分
    @Test
    public void testDocumentSplit(){
        try {
            DocumentSplitResponse result = WdztOperateApi.splitFileByAverage(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    1,1,null
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试智能公文
    @Test
    public void testSmartDoc(){
        try {
            SmartOfficalResponse result = WdztOperateApi.smartDoc(
                    wdztappinfo.getHost(),
                    UUID.randomUUID().toString(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    null,null
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试限制编辑
    @Test
    public void testBookmarkPermissions(){
        try {
            BookmarkPermissionsResponse result = WdztOperateApi.setBookmarkPermissions(
                    wdztappinfo.getHost(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    true,null
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试查询书签
    @Test
    public void testQueryBookmark(){
        try {
            QueryBookmarkResponse result = WdztOperateApi.queryBookmark(
                    wdztappinfo.getHost(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    "ALL",
                    "content"
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    // 测试查询只读、编辑书签
    @Test
    public void testQueryBookmarkPermission(){
        try {
            QueryBookmarkPermissionsResponse result = WdztOperateApi.queryBookmarkPermissions(
                    wdztappinfo.getHost(),
                    "http://test.foglotus.com/测试文件.docx",
                    "测试文件.docx",
                    true
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    //测试文档解除限制编辑
    @Test
    public void testDocumentPassword(){
        try {
            DocumentPasswordResponse result = WdztOperateApi.documentPasswordOperate(
                    wdztappinfo.getHost(),
                    docxFileLock[0],
                    docxFileLock[1],
                    EncryptionUtil.aesEncryptBase64("1234",wdztDocumentPasswordAesKey),
                    null,
                    null,
                    true,
                    true
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    //测试文档解除限制编辑
    @Test
    public void testImageOperate(){
        try {
            ImageOperateRequest.TextWatermark textWatermark = ImageOperateRequest.TextWatermark.builder()
                    .content("文字水印")
                    .fontName("宋体")
                    .bold(true)
                    .italic(true)
                    .size(25)
                    .color("#DC143C")
                    .transparent(0.7f)
                    .rotate(0f)
                    .position("CENTER")
                    .tiled(true)
                    .build();
            ImageOperateResponse result = WdztOperateApi.imageOperate(
                    wdztappinfo.getHost(),
                    "http://test.foglotus.com/123.png",
                    "123.png",
                    0.5f,
                    0,
                    0,
                    1f,
                    0,
                    false,
                    false,
                    textWatermark,
                    null
            );
            log.info("请求结果为:{}", JSON.toJSONString(result));
        }catch (Exception e) {
            log.error("出错", e);
        }
    }

    @Test
    public void testOperateResultDownload() throws Exception {
        WdztOperateApi.operateDocumentResultDownload(wdztappinfo.getHost(),
                "710ce665f0ca45a0a8a17fee035a3d99","0","123.png");
    }
}
