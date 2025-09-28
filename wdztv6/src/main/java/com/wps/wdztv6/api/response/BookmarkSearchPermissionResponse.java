package com.wps.wdztv6.api.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.*;

/**
 * 查询只读/可编辑书签
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BookmarkSearchPermissionResponse extends Base {

    private BookmarkSearchPermissionInfo data;

    @Getter
    @Setter
    @ToString
    public static class BookmarkSearchPermissionInfo{
        // 下载id
        @JSONField(name = "download_id")
        private String downloadId;

        // 放入header中的router-key
        @JSONField(name = "route_key")
        private String routerKey;
    }
}
