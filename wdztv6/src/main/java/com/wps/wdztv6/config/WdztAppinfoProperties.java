package com.wps.wdztv6.config;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "wdztapp")
@Data
public class WdztAppinfoProperties {

    /**
     * wdztapp.ak=test03
     * wdztapp.sk=iP0De1k5g45Trncb1fa3J57LQ48x6BSa
     * wdztapp.version=WPS-4
     * wdztapp.host=http://10.138.25.30/open
     */
    @JSONField(name = "ak")
    private String ak;
    @JSONField(name = "sk")
    private String sk;
    @JSONField(name = "version")
    private String version;
    @JSONField(name = "host")
    private String host;
}
