# Metamodel + JBoss6
- java 1.6
- JBoss 6.1f    JBoss AS 6.1.0.Final (Community): This version includes Hibernate [3.6.6.Final](https://docs.hibernate.org/orm/3.6/quickstart/en-US/html_single/).
- [hibernate 4.3](https://docs.hibernate.org/orm/4.3/quickstart/en-US/html_single/)

в консоли `mvn -X compile`, через Идею не работает
` mvn -X package  -Dmaven.test.skip=true`

### Решение
#### В IDEA включить annotation processing вручную:
Settings → Build, Execution, Deployment → Compiler → Annotation Processors
Включить:

- Enable annotation processing
- Obtain processors from project classpath
- Store generated sources relative to: target/generated-sources/annotations

⚠️ Важно
Если не помочь IDEA — она никогда не увидит User_, даже если Maven всё собрал.

#### Альтернатива Делегировать сборку мавену
в IDEA → Delegate build/run to Maven

Settings → Build Tools → Maven → Runner
✔ Delegate IDE build/run actions to Maven

👉 тогда IDEA просто вызывает mvn
и проблема исчезает полностью