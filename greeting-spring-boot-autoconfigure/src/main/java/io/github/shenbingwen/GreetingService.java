package io.github.shenbingwen;

        // 别人的application.yml 的 prefix
        // ↓
        // GreetingProperties 读取配置
        // ↓
        // GreetingAutoConfiguration 创建 GreetingService
        // ↓
        // GreetingService.sayHello() 提供实际功能
        // ↓
        // 使用者在 Controller、Service 中注入并调用
    //负责实际执行问候逻辑。
    // 不加 @Service、@Component 也没问题。
    // 因为它不是靠组件扫描注册，而是由你的自动配置类手动创建
    public class GreetingService {

    private final String prefix;

    public GreetingService(String prefix) {
        this.prefix = prefix;
    }

    public String sayHello(String name) {
        return prefix + ", " + name;
    }
}