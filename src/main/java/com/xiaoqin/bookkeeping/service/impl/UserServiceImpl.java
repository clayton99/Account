package com.xiaoqin.bookkeeping.service.impl;


import com.xiaoqin.bookkeeping.dao.UserDao;
import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.service.AmountService;
import com.xiaoqin.bookkeeping.service.UserService;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserDao userDao;

    @Autowired
    AmountService amountService;


    @Override
    public User selectUserByUsername(String username, String password) {
        return userDao.selectUserByUsername(username, password);
    }

    @Override
    @Async
    public CompletableFuture<Integer> insertUser(User user) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //测试查询主线程写入的userAmountInfo，检查是否能够查到
        UserAmountInfo userAmountInfo = amountService.selectUserInfoById(user.getUserId());
        System.out.println("异步线程" + userAmountInfo + "" + user.getUserId());
        System.out.println("异步方法跑完了");
//        int j = 1/0;
        Integer i = userDao.insertUser(user);
        return CompletableFuture.completedFuture(i);
    }

    @Override
    public int insertUserInfo(UserInfo info) {

        return userDao.insertUserInfo(info);
    }

    @Override
    public Integer getUserByUserName(String username) {
        return userDao.getUserByUserName(username);
    }

    @Override
    public UserInfo selectUserByEmail(String email) {
        return userDao.selectUserByEmail(email);
    }


}
