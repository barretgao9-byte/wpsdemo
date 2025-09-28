package com.wps.wdztv6.utils;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WPSUtil {


    @Test
    void testWPS(){
        System.out.println(WPS4Util.getFileType("张齐.docx"));
    }
}
