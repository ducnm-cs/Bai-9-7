import org.junit.jupiter.api.Test;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileHandlingTest {

    @Test
    void testFilePathCreationFixed() {

        Path path = Paths.get("logs", "app.log");
        
        String expectedPath = "logs" + File.separator + "app.log";
        
        assertEquals(expectedPath, path.toString(), "Đường dẫn phải tương thích trên cả Windows, Linux và MacOS!");
    }
}