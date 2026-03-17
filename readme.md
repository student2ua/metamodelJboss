# Metamodel + JBoss6
в консоли `mvn -X compile`, через Идею не работает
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