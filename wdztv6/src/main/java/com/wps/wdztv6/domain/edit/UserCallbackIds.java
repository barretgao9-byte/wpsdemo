package com.wps.wdztv6.domain.edit;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class UserCallbackIds {
    @JSONField(name = "ids")
    List<String> ids;
}
