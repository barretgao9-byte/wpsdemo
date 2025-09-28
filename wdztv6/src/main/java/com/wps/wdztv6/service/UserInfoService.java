package com.wps.wdztv6.service;

import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.io.OutputStream;

public interface UserInfoService {
    String genUserAvatarLink(String userId);
    void outputUserAvatar(String userId, OutputStream outputStream) throws IOException;
}
