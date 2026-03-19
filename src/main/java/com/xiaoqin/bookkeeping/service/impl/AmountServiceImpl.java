package com.xiaoqin.bookkeeping.service.impl;

import com.xiaoqin.bookkeeping.dao.AmountDao;
import com.xiaoqin.bookkeeping.service.AmountService;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfoQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmountServiceImpl implements AmountService {
    @Autowired
    AmountDao amountDao;

    @Override
    public List<UserAmountInfo> selectUserInfoByUserId(int userId) {
        return amountDao.selectUserInfoByUserId(userId);
    }

    @Override
    public List<UserAmountInfo> queryUserInfo(UserInfoQuery userInfoQuery, int userId) {
        return amountDao.queryUserInfo(userInfoQuery, userId);
    }

    @Override
    public int insertAmountInfo(UserAmountInfo userAmountInfo) {
        return amountDao.insertAmountInfo(userAmountInfo);
    }

    @Override
    public int updateAmountInfo(UserAmountInfo userAmountInfo) {
        return amountDao.updateAmountInfo(userAmountInfo);
    }

    @Override
    public UserAmountInfo selectUserInfoById(Integer Id) {
        return amountDao.selectUserInfoById(Id);
    }

    @Override
    public int deleteAmountInfoById(Integer id) {
        return amountDao.deleteAmountInfoById(id);
    }

    @Override
    public int selectMaxAmountId() {
        return amountDao.selectMaxAmountId();
    }

    @Override
    public String test() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("test1111执行了");
        return "1";
    }

    @Override
    public String test1() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("test2执行了");
        return "2";
    }
}
