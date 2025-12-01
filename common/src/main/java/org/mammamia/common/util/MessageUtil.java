package org.mammamia.common.util;

import jakarta.annotation.PostConstruct;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

@Component
public class MessageUtil {

    private final MessageSource injectedMessageSource;
    private static MessageSource messageSource;

    public MessageUtil(MessageSource messageSource) {
        this.injectedMessageSource = messageSource;
    }

    @PostConstruct
    public void init() {
        MessageUtil.messageSource = this.injectedMessageSource;
    }

    public static String getMessage(String key) {
        return messageSource.getMessage(key, null, key, null);
    }

    public static String getMessage(String key, Object... args) {
        return messageSource.getMessage(key, args, key, null);
    }
}
