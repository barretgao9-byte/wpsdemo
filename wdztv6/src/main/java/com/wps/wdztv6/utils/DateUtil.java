package com.wps.wdztv6.utils;

import java.util.Date;

public class DateUtil {
    public static Long getCurrentSeconds(){
        Date date = new Date();
        String timestamp = String.valueOf(date.getTime()/1000);
        return Long.valueOf(timestamp);
    }
}
