package com.wps.wdztv6.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;

@TableName("user")
@Data
@Builder
public class User {
    String id;
    String name;
    @JSONField(name = "avatar_url")
    String avatar;
}
