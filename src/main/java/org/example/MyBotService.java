package org.example;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class MyBotService {
    public SendMessage start (Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Menu");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton buttonMenu = new KeyboardButton();
        buttonMenu.setText("Menu");
        row.add(buttonMenu);

        KeyboardButton buttonOrders = new KeyboardButton();
        buttonOrders.setText("\uD83D\uDECD Product");
        row.add(buttonOrders);
        rowList.add(row);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83D\uDCAC Feedback");
        row2.add(button2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("⚙️Settings");
        row2.add(button3);
        rowList.add(row2);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }

    public SendMessage shareContact(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("telepon nomer ber:");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("tg contact");
        button.setRequestContact(true);

        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }

    public SendMessage shareLocation(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("lokatsiya tasha ukam");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("lokatsiya tashash");
        button.setRequestLocation(true);

        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }

    public SendMessage menu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("ovqaat");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("skitka"));
        row1.add(new KeyboardButton("tushlik"));
        row1.add(new KeyboardButton("Achchiq shaurma"));
        row1.add(new KeyboardButton("Shaurma"));
        rowList.add(row1);

        KeyboardRow row2 = new KeyboardRow();
        row2.add(new KeyboardButton("burg"));
        row2.add(new KeyboardButton("sendvich"));
        row2.add(new KeyboardButton("ovqat"));
        row2.add(new KeyboardButton("sosiska"));
        rowList.add(row2);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

        public SendMessage skitka(Long chatId) {
            SendMessage sendMessage = new SendMessage();
            sendMessage.setChatId(chatId);
            sendMessage.setText("🍕 Skitka - 25,000 so'm");
            return sendMessage;
        }

    public SendMessage tushlik(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🍱 Tushlik - 30,000 so'm");
        return sendMessage;
    }

    public SendMessage achchiqShaurma(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🌯 Achchiq Shaurma - 20,000 so'm");
        return sendMessage;
    }

    public SendMessage shaurma(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        sendMessage.setText("🌯 Shaurma - 18,000 so'm");
        return sendMessage;
    }

    public SendMessage burg(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🍔 Burger - 22,000 so'm");
        return sendMessage;
    }

    public SendMessage sendvich(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🥪 Sendvich - 15,000 so'm");
        return sendMessage;
    }

    public SendMessage ovqat(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🍽️ Ovqat - 35,000 so'm");
        return sendMessage;
    }

    public SendMessage sosiska(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("🌭 Sosiska - 12,000 so'm");
        return sendMessage;
    }



    public SendPhoto skitkaPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/i?id=c7d57b290403211fa00a15a6e233fe1f71b42547-8194230-images-thumbs&n=13"));
        sendPhoto.setCaption("🍕 Skitka - 25,000 so'm");
        return sendPhoto;
    }

    public SendPhoto tushlikPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/i?id=15e0ea1672407efa5b4138c2ca4dca86_l-8754334-images-thumbs&n=13"));
        sendPhoto.setCaption("🍱 Tushlik - 30,000 so'm");
        return sendPhoto;
    }

    public SendPhoto achchiqShaurmaPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://storage.yandexcloud.net/sushi-market/products/product_727/5e1d73da69ff0-800x800.jpg"));
        sendPhoto.setCaption("🌯 Achchiq Shaurma - 20,000 so'm");
        return sendPhoto;
    }

    public SendPhoto shaurmaPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/get-altay/11022524/2a0000018dc0bd4d1fbcadf400cf56777a46/XXL_height"));
        sendPhoto.setCaption("🌯 Shaurma - 18,000 so'm");
        return sendPhoto;
    }

    public SendPhoto burgPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/get-altay/1554359/2a00000187d2be7c7b1d9d84a33919c62cb3/XXL_height"));
        sendPhoto.setCaption("🍔 Burger - 22,000 so'm");
        return sendPhoto;
    }

    public SendPhoto sendvichPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://cdnstatic.rg.ru/uploads/images/185/95/23/14p_sendvich_850.jpg"));
        sendPhoto.setCaption("🥪 Sendvich - 15,000 so'm");
        return sendPhoto;
    }

    public SendPhoto ovqatPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/i?id=9dd0045e26713daf2b005cff9618ce9a_l-9147529-images-thumbs&n=13"));
        sendPhoto.setCaption("🍽️ Ovqat - 35,000 so'm");
        return sendPhoto;
    }

    public SendPhoto sosiskaPhoto(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://avatars.mds.yandex.net/i?id=5f005b575ca51c2e68fa3c9a7c0bf6d5_sr-4821394-images-thumbs&n=13"));
        sendPhoto.setCaption("🌭 Sosiska - 12,000 so'm");
        return sendPhoto;
    }
}
