import java.io.FileInputStream;
import java.io.IOException;
import java.util.Optional;

final class CleanOrder {
    String customerName(Optional<String> name) {
        return name.orElse("Guest");
    }

    boolean isPaid(String status) {
        return "PAID".equals(status);
    }

    int readFirstByte(String path) throws IOException {
        try (var input = new FileInputStream(path)) {
            return input.read();
        }
    }
}