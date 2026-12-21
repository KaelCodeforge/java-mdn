---
title: ioException()
compat: java.util.Formatter#ioException
---

# ioException()

```java
public IOException ioException()
```

## 描述

返回这个 `Formatter` 的 `Appendable` 目标最近一次抛出的 `IOException`；如果目标从来没有抛出过 `IOException`，返回 `null`。

`Formatter` 在写入目标时不会把 `IOException` 直接抛给调用方，而是把它记录下来，因此 `format`、`flush`、`close` 这些方法不会声明抛出 `IOException`。调用方可以在一次或多次格式化之后调用 `ioException()` 检查是否发生过 I/O 失败。如果目标的 `append()` 方法永远不会抛出 `IOException`（例如 `StringBuilder`），这个方法将永远返回 `null`。

`ioException()` 是 `Formatter` 关闭后**唯一**仍可调用的方法：在 `close()` 之后调用它不会抛出 `FormatterClosedException`，返回的仍是关闭前最后一次记录的异常（没有记录过就是 `null`）。

## 返回值

返回 `IOException`：目标最近一次抛出的异常；不存在这样的异常时返回 `null`。

## 示例

**普通目标返回 `null`，抛出过异常的目标返回最后记录的 `IOException`**

<!-- doctest java/util/Formatter/FormatterJob074.java#ioException-basic -->
```java
StringBuilder normalSb = new StringBuilder();
Formatter normalFmt = new Formatter(normalSb, Locale.US);
normalFmt.format("ok=%d", 1);
System.out.println("StringBuilder 目标的 ioException() -> " + normalFmt.ioException());
// => StringBuilder 目标的 ioException() -> null

FailingAppendable failing = new FailingAppendable();
Formatter brokenFmt = new Formatter(failing, Locale.US);
brokenFmt.format("lost=%d", 2);
IOException last = brokenFmt.ioException();
System.out.println("目标抛过 IOException -> " + (last != null));
// => 目标抛过 IOException -> true
System.out.println("最后记录的异常消息 -> " + last.getMessage());
// => 最后记录的异常消息 -> 目标连接已断开
System.out.println("尝试 append 次数 -> " + (failing.attempts > 0));
// => 尝试 append 次数 -> true

StringBuilder closedSb = new StringBuilder();
Formatter closedFmt = new Formatter(closedSb, Locale.US);
closedFmt.close();
System.out.println("关闭后 ioException() 仍返回 " + closedFmt.ioException());
// => 关闭后 ioException() 仍返回 null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#ioException}}

## 参见

- {{Jref java.util.Formatter#format}}：写入格式化内容时可能吞下目标抛出的 `IOException`
- {{Jref java.util.Formatter#flush}}：刷新目标时同样记录 `IOException`
- {{Jref java.util.Formatter#close}}：关闭时同样记录 `IOException`
- [`Formatter`](../index.md)：这个类型的全部成员
