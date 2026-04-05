import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class MyBot implements LongPollingSingleThreadUpdateConsumer{
    private TelegramClient telegramClient = new OkHttpTelegramClient("12345:YOUR_TOKEN");

    public MyBot(String botToken) {
        telegramClient = new OkHttpTelegramClient(botToken);
    }

    @Override
    public void consume(Update update){
        // We check if the update has a massage and the massage has text
        if (update.hasMessage() && update.getMessage().hasText()) {
            // Set variables
            String massage_text = update.getMessage().getText();
            long chat_id = update.getMessage().getChatId();

            SendMessage massage = SendMessage //Create a massage object
                    .builder()
                    .chatId(chat_id)
                    .text(massage_text)
                    .build();
            try {
                telegramClient.execute(massage); //Sending our massage object to user
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }

        }

    }
}
