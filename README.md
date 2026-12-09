# java-study

Java 学习代码合集，包括基础语法、Swing、Maven、Spring Boot 和 MyBatis。

## 目录

| 目录 | 内容 |
| --- | --- |
| `untitled1/src/com/itheima` | 集合、异常、继承、多态、接口、查找和排序等练习 |
| `untitled1/src/com/jigsaw/ui` | Swing 拼图练习，入口是 `com.jigsaw.ui.App` |
| `maven-demo` | Maven 依赖和构建配置练习 |
| `springboot-web-quickstart` | Web 接口、请求参数、MyBatis 查询和 AOP 练习 |

## 本地运行

- 用 IntelliJ IDEA 打开项目。基础练习直接运行对应类的 `main()`。拼图示例使用了本机绝对图片路径，运行前按自己的目录调整。
- `maven-demo` 的编译目标为 Java 21，Spring Boot 模块为 Java 17。用 JDK 21 和 Maven 可以编译这两个模块。
- 启动 Spring Boot 前，先配置 MySQL。可在 `springboot-web-quickstart/application-local.properties` 中设置 `spring.datasource.url`、`spring.datasource.username` 和 `spring.datasource.password`，也可用对应的 `SPRING_DATASOURCE_*` 环境变量。

```powershell
mvn -f springboot-web-quickstart/pom.xml spring-boot:run
```

英文说明见 [README.en.md](README.en.md)。
