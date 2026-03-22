package com.xiaoqin.bookkeeping.controller;

import cn.hutool.core.util.StrUtil;
import com.xiaoqin.bookkeeping.entity.Result;
import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.service.AmountService;
import com.xiaoqin.bookkeeping.service.UserService;
import com.xiaoqin.bookkeeping.util.SendEmailUtil;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfo;
import com.xiaoqin.bookkeeping.vo.UserInfoQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;


@Controller
@Slf4j
@RequestMapping("/user")
public class indexController {
    @Autowired
    UserService userService;

    @Autowired
    AmountService amountService;

    @Autowired
    SendEmailUtil sendEmailUtil;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    final static String REDIS_CODE_KEY = "sendEmailKey";

    @RequestMapping("/index")
    public String index(String username, int userId, Model model,@ModelAttribute UserInfoQuery userInfoQuery) throws InterruptedException {
        long start = System.currentTimeMillis();
        BigDecimal total = BigDecimal.ZERO;
        //1.根据userId查询用户信息
        List<UserAmountInfo> userAmountInfos = amountService.queryUserInfo(userInfoQuery, userId);
        if (userAmountInfos != null && !userAmountInfos.isEmpty()) {
            total = userAmountInfos.stream().map(UserAmountInfo::getAmount).filter(x -> x!= null).reduce((x, y) -> x.add(y)).get();
        } else {
            System.out.println("null");
        }
        model.addAttribute("userAmountInfos", userAmountInfos);
        model.addAttribute("userId", userId);
        model.addAttribute("total", total);
        model.addAttribute("username", username);
//        amountService.test();
//        amountService.test1();
//        test();
        log.info("findUser end.time:{}", System.currentTimeMillis() - start);
        return "index";
    }

    @Async
    public String test() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("本类的test执行了");
        return "1";
    }

//    @RequestMapping("/queryUserInfo")
//    public String queryUserInfo(UserInfoQuery userInfoQuery, int userId, String username, Model model) {
//        BigDecimal total = BigDecimal.ZERO;
//        //1.根据userId查询用户信息
//        List<UserAmountInfo> userAmountInfos = amountService.queryUserInfo(userInfoQuery, userId);
//        if (userAmountInfos != null && !userAmountInfos.isEmpty()) {
//            total = userAmountInfos.stream().map(UserAmountInfo::getAmount).reduce((x, y) -> x.add(y)).get();
//        }
//        model.addAttribute("userAmountInfos", userAmountInfos);
//        model.addAttribute("total", total);
//        model.addAttribute("userId", userId);
//        model.addAttribute("username", username);
//        return "index";
//    }

    @RequestMapping("/sign")
    public String sign(String username, String password, Model model) {
        User user = userService.selectUserByUsername(username, password);
        if ( user == null) {
            if(StrUtil.isNotBlank(username)){
                model.addAttribute("msg", "密码输入错误，请重试");
            }
            return "sign";
        }
        return "redirect:/user/index" + "?userId=" + user.getUserId() + "&username=" + user.getUsername();
    }

    /**
     * 密码登录
     * @param info
     * @param model
     * @return
     */
    @RequestMapping("/register/pwd")
    @ResponseBody
    public Result<UserInfo> registerController(@RequestBody UserInfo info) {
        // 1.判断用户是否已经存在
        Integer userByUserName = userService.getUserByUserName(info.getUsername());
        if(userByUserName != null && userByUserName != 0 ){
            return Result.fail(500,"用户已存在"); // 注册页面视图名
        }
        userService.insertUserInfo(info);
        return Result.success(info);
    }

    /**
     * 发送短信验证码
     * @param paramMap
     * @return
     */
    @RequestMapping("/sendCode")
    @ResponseBody
    public Result<String> sendCode(@RequestBody Map<String, String> paramMap) {
        String code = "";
        // 1. 创建加密安全的随机数实例
        SecureRandom secureRandom = new SecureRandom();

        // 2. 生成六位随机数
        int sixDigits = 100000 + secureRandom.nextInt(900000);
        code = String.valueOf(sixDigits);
        // 拼接email和code用于登录
        redisTemplate.opsForValue().set(REDIS_CODE_KEY, paramMap.get("email") + "-" +code, 10, TimeUnit.MINUTES);
        sendEmailUtil.sendEmail(paramMap.get("email"), code);

        return Result.success(code);
    }

    /**
     * 邮箱验证码登录
     * @param paramMap
     * @return
     */
    @RequestMapping("/register/code")
    @ResponseBody
    public Result<UserInfo> loginCode(@RequestBody Map<String, String> paramMap) {
        String email = paramMap.get("email");
        String code = paramMap.get("code");
        String codeKey = (String) redisTemplate.opsForValue().get(REDIS_CODE_KEY);
        if(StrUtil.isBlank(codeKey)){
            return Result.fail(500,"验证码已过时，请重新发送");
        }
        List emailAndCode = Arrays.asList(codeKey.split("-"));
        // 验证码通过
        if(emailAndCode.get(0).equals(email) && emailAndCode.get(1).equals(code)){
            UserInfo userInfo = new UserInfo();
            userInfo.setEmail(email);
            // 随机生成userName
            String userName = UUID.randomUUID().toString().substring(10);
            userInfo.setUsername(userName);
            // 根据邮箱查询用户是否已经存在，如果存在则返回用户信息，否则注册用户
            UserInfo user = userService.selectUserByEmail(email);
            if(user != null){
                userInfo = user;
            } else {
                userService.insertUserInfo(userInfo);
                userInfo.setUserId(userInfo.getUserId());
            }
            return Result.success(userInfo);
        }

        return Result.fail(500,"验证码已过时，请重新发送");
    }

    @RequestMapping("/register/page")
    public String register() {
        return "/register";
    }

    @RequestMapping("/toLogin")
    public String toLogin() {
        return "/sign";
    }
}
