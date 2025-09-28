package com.wps.wdztv6.api.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
public class BookmarkReplaceResponse extends Base {

    private BookmarkReplaceInfo data;

    @Getter
    @Setter
    @ToString
    public static class BookmarkReplaceInfo{
        // 下载id
        @JSONField(name = "download_id")
        private String downloadId;

        // 放入header中的router-key
        @JSONField(name = "route_key")
        private String routerKey;
    }
}
