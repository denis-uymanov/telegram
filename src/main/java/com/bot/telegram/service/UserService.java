package com.bot.telegram.service;

import com.bot.telegram.model.User;

public interface UserService {
    void saveUser(User user);
    void updateUser(User user);
    User getUserByChatId(Long chatId);
    String deleteUser(Long chatId);
    boolean isMaster(Long chatId);
}
