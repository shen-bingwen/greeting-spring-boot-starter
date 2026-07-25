package io.github.shenbingwen.autoconfigure;

import io.github.shenbingwen.GreetingProperties;
import io.github.shenbingwen.GreetingService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;


// 负责创建 Bean
@AutoConfiguration
@EnableConfigurationProperties(GreetingProperties.class)
public class GreetingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnProperty(
            /*
            prefix = "acme.greeting"：配置前缀。
            name = "enabled"：配置名称。
            两个合在一起就是 acme.greeting.enabled。
            havingValue = "true"：只有它的值为 true 时，条件才成立。
            matchIfMissing = true：如果使用者根本没写这个配置，也认为条件成立。
            * */
            prefix = "acme.greeting",
            name = "enabled",
            havingValue = "true",
            matchIfMissing = true
    )
    public GreetingService greetingService(GreetingProperties properties) {
        return new GreetingService(properties.getPrefix());
    }
}