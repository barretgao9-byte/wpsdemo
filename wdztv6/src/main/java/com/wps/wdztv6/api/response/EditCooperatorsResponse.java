package com.wps.wdztv6.api.response;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.*;

import java.util.List;

@Data
@Builder
public class EditCooperatorsResponse extends Base {

    private CooperatorInfo data;

    @Getter
    @Setter
    @ToString
    public static class CooperatorInfo{
        private List<UserInfo> users;
    }

    @Getter
    @Setter
    @ToString
    public static class UserInfo{
        private String id;
        private String name;
        @JSONField(name = "avatar_ur")
        private String avatarUrl;
        private boolean  logined;
    }
}
