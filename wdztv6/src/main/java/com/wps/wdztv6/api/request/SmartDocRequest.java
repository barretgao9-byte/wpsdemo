package com.wps.wdztv6.api.request;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SmartDocRequest {
    // 任务id
    @JSONField(name = "task_id")
    private String taskId;

    // 图片地址
    @JSONField(name = "doc_url")
    private String docUrl;

    // 图片名称，必须带后缀
    @JSONField(name = "doc_filename")
    private String docFilename;

    @JSONField(name = "template_url")
    private String templateUrl;

    // 模板文件名，必须带后缀,template_url生效时,该字段必填
    @JSONField(name = "template_filename")
    private String templateFilename;

    // 预设模板id，枚举，见 智能公文预设模板、公文新国标模 板 说明
    @JSONField(name = "pre_install_template")
    private String preInstallTemplate;

    @JSONField(name = "field_config")
    private String fieldConfig;
}
