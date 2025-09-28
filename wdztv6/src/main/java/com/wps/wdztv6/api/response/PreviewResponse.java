package com.wps.wdztv6.api.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
public class PreviewResponse extends Base{
    private PreviewInfo data;
    
    @Getter
    @Setter
    @ToString
    public static class PreviewInfo{
        private String link;
    }
}
