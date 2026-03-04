package com.bot.telegram.service;

import com.bot.telegram.model.User;
import com.bot.telegram.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void saveUser(User user) {
        userRepository.save(user);
        System.out.println("Пользователь успешно сохранен");
    }

    @Override
    public void updateUser(User user) {
        userRepository.save(user);
        System.out.println("Пользователь успешно обновлен");
    }

    @Override
    public User getUserByChatId(Long chatId) {
       User user = userRepository.findByChatId(chatId).orElse(null);
       if (user == null) {
           System.out.println("Пользователь не найден");
       }else{
           System.out.println("Пользователь найден");
       }
        return user;
    }

    @Override
    public String deleteUser(Long chatId) {
        User user = userRepository.findByChatId(chatId).orElse(null);
        if (user != null) {
            userRepository.delete(user);
            return "Пользователь успешно удален";
        } else {
            return "Пользователь не найден";
        }
    }

    @Override
    public boolean isMaster(Long chatId) {
        return getUserByChatId(chatId)
                .map(User::getIsMaster)
                .orElse(false);
    }
}
