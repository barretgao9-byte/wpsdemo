package com.wps.wdztv6.service;

import com.wps.wdztv6.common.R;
import com.wps.wdztv6.config.WdztAppInfoConfig;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Log4j2
@SpringBootTest
public class WdztServiceTest {
    @Autowired
    WdztService wdztService;

    @Test
    void testGetPreviewUrl(){

       R result =  wdztService.getPreviewUrl(WdztAppInfoConfig.templateWordId, "");
       log.info("结果:{}",result);
    }
}
