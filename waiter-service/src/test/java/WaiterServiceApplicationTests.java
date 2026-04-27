import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.liga.WaiterServiceApplication;

@SpringBootTest(classes = WaiterServiceApplication.class)
public class WaiterServiceApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("waiter test success");
    }

}

