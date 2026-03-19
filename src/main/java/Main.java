import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.exceptions.TelegamApiException;

public class Main {
    public public static void main(String[] args) {
        // TODO Instantiate telegram api
        TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication();

        // TODO Register our bot
        String botToken = "12345:YOUR_TOKEN";
        botsApplication.registerBot(botToken, new MyBot(botToken));

        System.out.println("MyBot successfully started!");
    }
}