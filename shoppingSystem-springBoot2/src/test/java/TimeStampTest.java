import com.clj.utils.RedisIdWorker;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class TimeStampTest {

    @Test
    public void test1(){
        LocalDateTime localDateTime = LocalDateTime.of(2025,7,1,0,0,0);
        long epochSecond = localDateTime.toEpochSecond(ZoneOffset.UTC);
        System.out.println(epochSecond);
    }

}
