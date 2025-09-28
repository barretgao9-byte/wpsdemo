package com.wps.wdztv6.domain.edit;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Data
@Builder
public class UserInfoCallback {

	@JSONField(name = "users")
	private List<User> users;

	@Getter
	@Setter
	@ToString
	@Builder
	public static class User {
		
		@JSONField(name = "id")
	    private String id;

		@JSONField(name = "name")
	    private String name;

		@JSONField(name = "avatar_url")
	    private String avatarUrl;
	}
	
}
