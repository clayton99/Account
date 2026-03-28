package com.xiaoqin.bookkeeping.service;

import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.vo.UserInfo;
import org.springframework.scheduling.annotation.Async;

import java.util.concurrent.CompletableFuture;


public interface UserService {
    User selectUserByUsername(String username, String password);
    @Async
    CompletableFuture<Integer> insertUser(User user);

    int insertUserInfo(UserInfo info);

    Integer getUserByUserName(String username);

    UserInfo selectUserByEmail(String email);

    // 压测测试Async默认线程池
    CompletableFuture<Integer> testAsyncDefaultThreadPool();

}
