package com.xiaoqin.bookkeeping.dao;

import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.vo.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
@Mapper
public interface UserDao {
    User selectUserByUsername(@Param("username")String username, @Param("password")String password);
    int insertUser(@Param("User")User user);

    int insertUserInfo(@Param("User") UserInfo user);

    Integer getUserByUserName(@Param("username") String username);

    UserInfo selectUserByEmail(String email);
}
