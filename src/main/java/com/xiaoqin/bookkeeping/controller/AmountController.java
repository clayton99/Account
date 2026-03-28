package com.xiaoqin.bookkeeping.controller;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.xiaoqin.bookkeeping.service.AmountService;
import com.xiaoqin.bookkeeping.service.UserService;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Controller
@Transactional
public class AmountController {
    @Autowired
    AmountService amountService;

    @Autowired
    UserService userService;

    final static String FORMAT_PARSE = "yyyy-MM-dd HH:mm:ss";
    final static SimpleDateFormat simpleDateFormat = new SimpleDateFormat(FORMAT_PARSE);

    @RequestMapping("/add")
    public String add(Model model,String userId,String username){
        model.addAttribute("userId",userId);
        model.addAttribute("username",username);
        return "add";
    }

    @RequestMapping("/save")
    public String save(UserAmountInfo userAmountInfo,int userId,String username) throws ParseException {
        DateTime nowDate = DateUtil.parse(simpleDateFormat.format(new Date()),FORMAT_PARSE);
        userAmountInfo.setUserId(userId);
        userAmountInfo.setUpdTime(nowDate);
        userAmountInfo.setCreTime(nowDate);
        if(userAmountInfo == null || userAmountInfo.getId() == null){
            amountService.insertAmountInfo(userAmountInfo);
            int amountId = amountService.selectMaxAmountId();
            userAmountInfo.setId(amountId);
        } else {
            amountService.updateAmountInfo(userAmountInfo);
        }
//        User user = new User();
//        user.setUserId(userAmountInfo.getId());
////        user.setUserId(userId);
//        user.setUsername("test1");
//        CompletableFuture<Integer> future = userService.insertUser(user);
//        try {
//            Integer integer = future.get();
//            System.out.println(integer);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } catch (ExecutionException e) {
//            e.printStackTrace();
//        }
//        int i = 1/0;
        //异步方法
//        TransactionSynchronizationManager.registerSynchronization(
//                new TransactionSynchronization() {
//                    @Override
//                    public void afterCommit() {
//                        // 3. 事务提交后执行异步操作
//                        UserAmountInfo userAmountInfo1 = amountService.selectUserInfoById(user.getUserId());
//                    }
//                }
//        );
//        UserAmountInfo userAmountInfo1 = amountService.selectUserInfoById(user.getUserId());
//        System.out.println("主线程"+userAmountInfo1+""+user.getUserId());
        System.out.println("主线程完成了");
        return "redirect:/user/index" + "?userId="+userId+"&username="+username;
    }

    /**
     * 目的：测试async事务传播机制
     * 1.异步方法报错，自己会不会回滚，主线程会不会回滚 :异步方法报错,自己会回滚,但是主线程不会回滚
     * 如果使用了asunc注解,方法一定要用 CompletableFuture 作为返回值
     * 2.主线程报错，异步方法会不会回滚 :
     * 3.异步方法能不能查到主线程新插入的数据
     * 4.怎么解决这些问题
     */
    /**
     * 测试异步方法能不能查到主线程新插入的数据
     * （1）插入数据
     * （2）在异步方法中查询
     */
    @RequestMapping("/testAsync")
    @ResponseBody
    public void testAsyncDefaultThreadPool(){
        CompletableFuture<Integer> future = userService.testAsyncDefaultThreadPool();
        LocalTime time = LocalTime.now();



    }

    @RequestMapping("/getAmountInfo")
    public String getAmountInfo(Integer id,Model model,int userId,String username){
        UserAmountInfo userAmountInfo = amountService.selectUserInfoById(id);
        model.addAttribute("amountInfo",userAmountInfo);
        model.addAttribute("userId",userId);
        model.addAttribute("username",username);
        return "edit";
    }

    @PostMapping("/update")
    public String update(UserAmountInfo amountInfo,int userId,String username) throws ParseException {
        DateTime nowDate = DateUtil.parse(simpleDateFormat.format(new Date()),FORMAT_PARSE);
        amountInfo.setUpdTime(nowDate);
        amountService.updateAmountInfo(amountInfo);
        return "redirect:/user/index" + "?userId="+userId+"&username="+username;
    }

    @RequestMapping("/del")
    public String delete(Integer id,int userId,String username){
        amountService.deleteAmountInfoById(id);
        return "redirect:/user/index" + "?userId="+userId+"&username="+username;
    }

    @Async
    public String test() throws InterruptedException {
        Thread.sleep(1000);
        return "1";
    }

}
