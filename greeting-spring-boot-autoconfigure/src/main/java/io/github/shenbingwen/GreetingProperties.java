package io.github.shenbingwen;

import org.springframework.boot.context.properties.ConfigurationProperties;


// 负责读取配置
@ConfigurationProperties(prefix = "acme.greeting")
public class GreetingProperties {

    private boolean enabled = true;
    private String prefix = "Hello";

    // 它也是 getter，只是 Java 对 boolean 类型有一个习惯：普通字段用 getXxx()
    // 布尔字段通常用 isXxx()。
    public boolean isEnabled() {
        return enabled;
    }

    // set方法在yml文件中就是会自动调用
    /*acme:
      greeting:
      enabled: false
      prefix: "欢迎"
    * GreetingProperties properties = new GreetingProperties();
        properties.setEnabled(false);
        properties.setPrefix("欢迎");*/
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }
}