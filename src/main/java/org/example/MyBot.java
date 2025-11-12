package org.example;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot{
    MyBotService myBotService = new MyBotService();
    @Override
    public void onUpdateReceived(Update update) {
        if(update.hasMessage()) {

            if (update.getMessage().hasText()) {
                Long chatId = update.getMessage().getChatId();
                String text = update.getMessage().getText();

                if (text.equals("/start")) {
                    try {
                        execute(myBotService.shareContact(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }

                }
                 if (text.equals("Menu")){
                    try {
                        execute(myBotService.shareLocation(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("Phone")) {
                    try {
                        execute(myBotService.shareContact(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }

                 if (text.equals("skitka")) {
                    try {
                        execute(myBotService.skitkaPhoto(chatId));
                        execute(myBotService.skitka(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("tushlik")) {
                    try {
                        execute(myBotService.tushlikPhoto(chatId));
                        execute(myBotService.tushlik(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("Achchiq shaurma")) {
                    try {
                        execute(myBotService.achchiqShaurmaPhoto(chatId));
                        execute(myBotService.achchiqShaurma(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("Shaurma")) {
                    try {
                        execute(myBotService.shaurmaPhoto(chatId));
                        execute(myBotService.shaurma(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("burg")) {
                    try {
                        execute(myBotService.burgPhoto(chatId));
                        execute(myBotService.burg(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("sendvich")) {
                    try {
                        execute(myBotService.sendvichPhoto(chatId));
                        execute(myBotService.sendvich(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("ovqat")) {
                    try {
                        execute(myBotService.ovqatPhoto(chatId));
                        execute(myBotService.ovqat(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
                 if (text.equals("sosiska")) {
                    try {
                        execute(myBotService.sosiskaPhoto(chatId));
                        execute(myBotService.sosiska(chatId));
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
             if (update.getMessage().hasContact()) {
                Long chatId = update.getMessage().getChatId();
                try {
                    execute(myBotService.start(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
             if (update.getMessage().hasLocation()) {
                Long chatId = update.getMessage().getChatId();
                try {
                    execute(myBotService.menu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "test9aa_bot";
    }

    @Override
    public String getBotToken() {
        return "7826418650:AAE5E6alHVdrKFxdNdyA0q2dAMqCm1wNttw";
    }
}
