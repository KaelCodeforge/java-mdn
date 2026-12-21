---
title: Appendable
compat: java.lang.Appendable
---

# Appendable

**`Appendable`** 是“能往里追加字符序列和单个字符”的对象接口，任何要接收 `java.util.Formatter` 格式化输出的类都必须实现它。

## 描述

`Appendable` 是一个可以向其追加 `char` 序列和字符值的对象：任何其实例需要接收 `java.util.Formatter` 格式化输出的类都必须实现该接口。

`Appendable` 只规定三件事：追加一个 `CharSequence`、追加 `CharSequence` 的一个子序列、追加一个 `char`。三个重载都返回 `Appendable`，实现类通常返回 `this`，于是可以连续链式调用：

```java
public interface Appendable
```

日常最常用的实现是 `StringBuilder`、`StringBuffer`、`Writer` 家族（如 `StringWriter`、`PrintWriter`）以及 `PrintStream`（`System.out` 就是），它们都支持 `.append(...)` 拼接。接口的 `append` 方法声明了受检异常 `IOException`，这是为了照顾 `Writer` 这类可能发生 I/O 错误的实现；`StringBuilder` 和 `StringBuffer` 的覆盖版本不声明 `IOException`，调用它们时不需要处理。由于这个接口可能由错误处理风格各不相同的既有类实现，javadoc 明确不保证错误一定会传播给调用方。

追加的字符应当是合法的 Unicode 字符（Unicode 字符表示的说明见 `Character` 类）；增补字符（码点超出 BMP 的字符）在 UTF-16 里由多个连续的 `char` 值组成，按 `CharSequence` 追加整个字符串时没有问题。

`Appendable` **不保证线程安全**，线程安全由实现类自己负责。比如 `StringBuffer` 的 `append` 是同步的，`StringBuilder` 则没有同步，多线程共享时应选前者或自行加锁。

## 示例

<!-- doctest java/lang/Appendable/AppendableBasics.java#intro -->
```java
Appendable out = new StringBuilder();
out.append("hello");
out.append(' ');
out.append("world");
System.out.println("拼接结果: " + out);
// => 拼接结果: hello world
```
<!-- /doctest -->

{{Members java.lang.Appendable}}

## 版本兼容性

{{Compat java.lang.Appendable}}

{{MemberCompat java.lang.Appendable}}

## 参见

- [`append()`](./append/index.md) —— 三个 `append` 重载的参数、返回值与异常
- [`CharSequence`](../CharSequence/index.md) —— 可追加的字符序列接口
- [`StringBuilder`](../StringBuilder/index.md) —— 常用的非线程安全实现
- [`StringBuffer`](../StringBuffer/index.md) —— 常用的线程安全实现
- [`java.lang`](../index.md) —— 本包全部类型
