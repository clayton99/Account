package com.xiaoqin.bookkeeping.util;

import jdk.internal.dynalink.beans.StaticClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class SendEmailUtil {

    // 固定发件人
    @Value("${spring.mail.username}")
    private String senderMail;

    @Autowired
    private JavaMailSender mailSender;

    private static final String EMAIL_SUBJECT = "【你的系统名称】验证码通知"; // 补充系统名称，更易识别

    private static final int VER_CODE_EFFECTIVE_MINUTES = 1; // 验证码有效期，可配置

    /**
     * 发送验证码邮件
     *
     * @param receiverMail 收件人邮箱
     * @param verCode      验证码
     */
    public void sendEmail(String receiverMail, String verCode) {
        // 1. 空值校验，避免空指针/无效发送
        if (!StringUtils.hasText(receiverMail) || !StringUtils.hasText(verCode)) {
            throw new IllegalArgumentException("收件人邮箱或验证码不能为空");
        }

        SimpleMailMessage message = new SimpleMailMessage();

        // 2. 优化邮件内容：友好提示 + 有效期 + 安全提醒 + 系统标识
        String content = String.format(
                "【你的系统名称】温馨提示：\n" +
                        "你正在进行邮箱验证操作，本次验证码为：%s\n" +
                        "该验证码%d分钟内有效，请及时完成验证。\n" +
                        "为保障你的账号安全，请勿将验证码泄露给他人。\n" +
                        "如非本人操作，请忽略此邮件。",
                verCode, VER_CODE_EFFECTIVE_MINUTES
        );

        message.setFrom(senderMail); // 发件人（与配置的username一致）
        message.setTo(receiverMail); // 收件人
        message.setSubject(EMAIL_SUBJECT); // 主题
        message.setText(content); // 优化后的内容

        // 3. 增加日志记录，方便排查问题
        System.out.println("开始向[" + receiverMail + "]发送验证码邮件，验证码：" + verCode);
        mailSender.send(message);
        System.out.println("验证码邮件发送成功！");
    }
}
