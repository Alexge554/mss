import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

public class ReviewSample {
    public static String displayName(Optional<String> name) {
        return name.get();
    }

    public static boolean isActive(String status) {
        return status == "ACTIVE";
    }

    public static int readFirstByte(String path) throws IOException {
        InputStream input = new FileInputStream(path);
        int firstByte = input.read();
        return firstByte;
    }

    public static void runTask(Runnable task) {
        try {
            task.run();
        } catch (RuntimeException error) {
        }
    }

    public static String displayNameOrGuest(Optional<String> name) {
        return name.orElse("Guest");
    }
}
