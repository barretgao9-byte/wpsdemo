package com.wps.wdztv6.api.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import lombok.ToString;

@Data
public class Base {
    private Integer code;
    private String msg;
    @JSONField(name = "request_time")
    private Long requestTime;
    @JSONField(name = "request_id")
    private String requestId;
    @JSONField(name = "response_time")
    private Long responseTime;
}
