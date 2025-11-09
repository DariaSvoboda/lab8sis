import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.*;

public class Main {

    private static final String PATH_TO_MUSIC = "music/";
    private static final String INPUT_FILE = "mus.txt";

    public static void main(String[] args) {
        try {
            Files.createDirectories(Paths.get(PATH_TO_MUSIC));

            try (BufferedReader reader = new BufferedReader(new FileReader(INPUT_FILE))) {
                String Url;
                int count = 0;

                while ((Url = reader.readLine()) != null) {
                    if (Url.trim().isEmpty()) continue;

                    String savePath = PATH_TO_MUSIC + "music" + count + ".mp3";

                    try {

                        downloadUsingNIO(Url, savePath);
                        System.out.println("Скачали: " + savePath);
                        count++;
                    } catch (IOException e) {
                        System.err.println("Ошибка при скачивании " + Url + " : " + e.getMessage());
                    }
                }
            }

            System.out.println("Процесс скачивания завершен.");

        } catch (IOException e) {
            System.err.println("Критическая ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void downloadUsingNIO(String url, String file) throws IOException {

        try (ReadableByteChannel channel = Channels.newChannel(new URL(url).openStream());
             FileOutputStream stream = new FileOutputStream(file)) {
            stream.getChannel().transferFrom(channel, 0, Long.MAX_VALUE);
        }
    }
}