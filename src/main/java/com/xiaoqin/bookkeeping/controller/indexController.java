package com.xiaoqin.bookkeeping.controller;

import cn.hutool.core.util.StrUtil;
import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.service.AmountService;
import com.xiaoqin.bookkeeping.service.UserService;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfo;
import com.xiaoqin.bookkeeping.vo.UserInfoQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;


@Controller
@Slf4j
@RequestMapping("/user")
public class indexController {
    @Autowired
    UserService userService;

    @Autowired
    AmountService amountService;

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

    @RequestMapping("/toRegister")
    public String registerController(@ModelAttribute UserInfo info) {
        userService.insertUserInfo(info);
        return "redirect:/user/index" + "?userId=" + info.getUserId() + "&username=" + info.getUsername();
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
