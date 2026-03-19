package com.xiaoqin.bookkeeping.service;

import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfoQuery;

import java.util.List;

public interface AmountService {
    List<UserAmountInfo> selectUserInfoByUserId(int userId);

    List<UserAmountInfo> queryUserInfo(UserInfoQuery userInfoQuery, int userId);

    int insertAmountInfo(UserAmountInfo userAmountInfo);

    int updateAmountInfo(UserAmountInfo userAmountInfo);

    UserAmountInfo selectUserInfoById(Integer Id);

    int deleteAmountInfoById(Integer id);

    int selectMaxAmountId();

    String test() throws InterruptedException;

    String test1() throws InterruptedException;
}
