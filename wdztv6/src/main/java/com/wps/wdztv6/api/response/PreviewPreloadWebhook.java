package com.wps.wdztv6.api.response;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

//    {"file_id":"xxx","result":"Completed","version":1}
@Data
public class PreviewPreloadWebhook {
    @JSONField(name = "file_id")
    private String fileId;

    private String result;

    private Integer version;
}
