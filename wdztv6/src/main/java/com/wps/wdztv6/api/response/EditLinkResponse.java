package com.wps.wdztv6.api.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
public class EditLinkResponse extends Base{
    private EditInfo data;

    @Getter
    @Setter
    @ToString
    public static class EditInfo{
        private String link;
    }
}
