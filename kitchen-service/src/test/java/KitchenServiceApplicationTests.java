import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.liga.KitchenServiceApplication;

@SpringBootTest(classes = KitchenServiceApplication.class)
public class KitchenServiceApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("kitchen test success");
    }

}

