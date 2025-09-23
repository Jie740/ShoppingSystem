import com.clj.App;
import com.clj.utils.RedisIdWorker;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest(classes = App.class)
public class IdTest {
    @Resource
    private RedisIdWorker redisIdWorker;
    @Test
    public void testId(){
        long id = redisIdWorker.nextId("order:2");
        System.out.println(id);
    }
}
