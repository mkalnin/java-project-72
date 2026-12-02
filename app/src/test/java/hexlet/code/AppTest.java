package hexlet.code;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import io.javalin.testtools.TestCase;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

public abstract class AppTest {
    protected Javalin app;

    @BeforeEach
    public void setUp() throws SQLException, IOException {
        Database.reset();
        app = App.getApp();
    }

    protected void runTest(TestCase testCase) {
        JavalinTest.test(app, testCase);
    }

    protected static String readFixture(String name) {
        try (var input = AppTest.class.getResourceAsStream("/fixtures/" + name)) {
            if (input == null) {
                throw new IllegalArgumentException("Fixture not found: " + name);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
