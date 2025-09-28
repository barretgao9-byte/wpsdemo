package com.wps.wdztv6.controller.openapi;

import com.wps.wdztv6.api.response.*;
import com.wps.wdztv6.common.R;
import com.wps.wdztv6.service.WdztService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;

@Log4j2
@RestController
@RequestMapping("/open/api")
public class EditAndPreviewApiController {
    static String[] PREVIEW_MODE = {"high_definition","ordinary","cache"}; // 高清预览、普通预览 缓存预览
    @Autowired
    private WdztService wdztService;

    @Value("${myserver.api}")
    private String serverApi;
    /**
     * 获取文档在线链接
     */
    @GetMapping("/edit/link")
    public R getDocumentOnlineUrl(@RequestParam("file_id") String fileId) {
        return wdztService.getEditUrl(fileId);
    }

    @PostMapping("/preview/webhook")
    public void previewPreloadWebhook(@RequestBody PreviewPreloadWebhook body){
        log.info("文档预览欲缓存回调通知:{}", body);
    }

    /**
     * 获取文档在线链接
     */
    @GetMapping("/preview/link")
    public R getDocumentPreviewOnlineUrl(@RequestParam("file_id") String fileId,@RequestParam(value = "mode",
            defaultValue = "high_definition") String previewMode) {
        boolean checkResult = false;
        for (String s : PREVIEW_MODE) {
            if (s.equals(previewMode)) {
                checkResult = true;
                break;
            }
        }
        if (!checkResult) {
            return R.failed("预览模式不支持,支持的选项有："+ Arrays.toString(PREVIEW_MODE));
        }
        return wdztService.getPreviewUrl(fileId,previewMode);
    }

    /**
     * 预览欲加载
     */
    @GetMapping("/edit/online/cooperators")
    public R<EditCooperatorsResponse> getOnlineCooperators(@RequestParam("file_id") String fileId) {
        return wdztService.getEditOnlineCooperators(fileId);
    }

    /**
     * 预览欲加载
     */
    @GetMapping("/preview/preload")
    public R<PreviewPreloadResponse> getDocumentPreviewPreload(@RequestParam("file_id") String fileId,
                                                               @RequestParam("version") Integer version) {
        if (version <= 0) {
            return R.failed("文件版本不能为空");
        }
        // 这个地址就是本Controller生成的
        return wdztService.previewPreload(fileId,version,serverApi+"/open/api/preview/webhook");
    }

    /**
     *
     * @param fileId
     * @return
     */
    @GetMapping("/edit/refresh")
    public R<EditForceRefreshResponse> forceRefreshEdit(@RequestParam("file_id") String fileId){
        return wdztService.forceFreshEditLink(fileId);
    }

    @GetMapping("/edit/save")
    public R<EditActiveSaveResponse> activeSaveEdit(@RequestParam("file_id") String fileId){
        return wdztService.activeSaveEdit(fileId,"30s",false);
    }
}
