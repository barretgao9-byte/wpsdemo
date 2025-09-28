package com.wps.wdztv6.api.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.*;

/**
 * 限制书签
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DocumentPwdChangeResponse extends Base {

    private DocumentPwdChangeInfo data;

    @Getter
    @Setter
    @ToString
    public static class DocumentPwdChangeInfo{
        // 下载id
        @JSONField(name = "download_id")
        private String downloadId;

        // 放入header中的router-key
        @JSONField(name = "route_key")
        private String routerKey;
    }
}
