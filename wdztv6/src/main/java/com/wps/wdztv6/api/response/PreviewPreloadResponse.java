package com.wps.wdztv6.api.response;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
public class PreviewPreloadResponse extends Base{
    private PreloadResult data;
    @Getter
    @Setter
    @ToString
    public static class PreloadResult{
        // 处理状态: Completed 完成、 Building 构建中 、 Failed 失败
        @JSONField(name = "build_status")
        private String buildStatus;
    }
}
