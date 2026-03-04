package com.bot.telegram;

import com.bot.telegram.repository.UserRepository;
import com.bot.telegram.service.UserService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;

@Component
public class UpdateConsumer implements LongPollingSingleThreadUpdateConsumer {

    private final TelegramClient telegramClient;
    private final UserRepository userRepository;
    private final UserService userService;

    @Autowired
    public UpdateConsumer(TelegramClient telegramClient, UserRepository userRepository , UserService userService) {
        this.telegramClient = telegramClient;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @SneakyThrows
    @Override
    public void consume(Update update) {

        if (update.hasMessage()) {
            String messageText = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();

            if (messageText.equals("/start")) {
                sendMainMenu(chatId);
            } else {
                sendMessage(chatId,"Привет, " + update.getMessage().getChat().getFirstName() + ".\n" +
                        "Введи команду /start");
            }
        } else if (update.hasCallbackQuery()) {
            handleCallbackQuery(update.getCallbackQuery());
        }
    }
    @SneakyThrows
    private void handleCallbackQuery(CallbackQuery callbackQuery) {
        var data = callbackQuery.getData();
        var chatId = callbackQuery.getMessage().getChatId();
        var user = callbackQuery.getFrom();

        if ("write_master".equals(data)) {
            sendTimeMenu(chatId);
        } else {
            sendMessage(chatId, "Неизвестная команда");
        }
    }
    @SneakyThrows
    private void sendMessage(Long chatId, String textMessage) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(textMessage)
                .build();
        telegramClient.execute(message);
    }

    private void sendTimeMenu(Long chatId) {
        System.out.println("Типо пришла таблица времени");
        sendMessage(chatId, "Типо пришла таблица времени");
    }

    @SneakyThrows
    private void sendMainMenu(Long chatId) {
        SendMessage message = SendMessage.builder()
                .text("Привет! Выберите команду: ")
                .chatId(chatId)
                .build();

        var button1 = InlineKeyboardButton.builder()
                .text("Записаться к мастеру")
                .callbackData("write_master")
                .build();

        var button2 = InlineKeyboardButton.builder()
                .text("Отменить запись")
                .callbackData("cancel")
                .build();

        List<InlineKeyboardRow> keyboardRows = List.of(
                new InlineKeyboardRow(button1),
                new InlineKeyboardRow(button2)
        );

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup(keyboardRows);

        message.setReplyMarkup(markup);

        telegramClient.execute(message);


    }
}

