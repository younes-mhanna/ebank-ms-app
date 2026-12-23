package net.mhanna.ebankbot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.ai.google.genai.api-key=test-key",
        "spring.cloud.discovery.enabled=false"
})
class EbankBotApplicationTests {

    @Test
    void contextLoads() {
    }

}
