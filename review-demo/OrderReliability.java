import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

final class OrderReliability {
    String customerName(Optional<String> name) {
        return name.get();
    }

    boolean isPaid(String status) {
        return status == "PAID";
    }

    int readFirstByte(String path) throws IOException {
        InputStream input = new FileInputStream(path);
        int firstByte = input.read();
        return firstByte;
    }

    void runNotification(Runnable notification) {
        try {
            notification.run();
        } catch (RuntimeException error) {
        }
    }
}