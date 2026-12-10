# Java 8 里没有的 String 语法

项目目前统一在 **Java 8** 上开发。下面这些语法是后来版本才加进 `java.lang.String` 的，
**Java 8 项目里写不了**，翻代码或评审时看到要能认出来。

{{Java8Gaps}}

## 记不住版本时的速记

| 语法 | 从哪来 | 怎么替代 |
|---|---|---|
| `strip()` / `stripLeading()` / `stripTrailing()` / `isBlank()` / `lines()` / `repeat()` | Java 11 | `trim()`；`isEmpty()`；`split("\\R")`；`new String(new char[n]).replace(...)` 循环 |
| `indent()` / `transform()` / `describeConstable()` / `resolveConstantDesc()` | Java 12 | 手动拼缩进；把 `s.transform(f)` 展开成 `f.apply(s)`；不需要就不写 |
| `formatted()` / `stripIndent()` / `translateEscapes()` | Java 15 | `String.format(...)`；`trim()`；`StringEscapeUtils` 或手写 |
| `indexOf(..., int, int)`（三参范围版）/ `splitWithDelimiters()` | Java 21 | `indexOf(ch, from)` 后自己判断边界；循环里记下正则匹配到的分隔符 |

每篇成员小节只描述方法本身的行为；Java 8 项目里遇到这些写法，按上表第三列自己写替代实现。
