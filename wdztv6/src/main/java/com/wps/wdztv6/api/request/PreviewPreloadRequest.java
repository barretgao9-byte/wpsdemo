package com.wps.wdztv6.api.request;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PreviewPreloadRequest {
    @JSONField(name = "webhook")
    private String webhook;

    @JSONField(name = "password")
    private String password;

    @JSONField(name = "force_build")
    private Boolean forceBuild;
}
