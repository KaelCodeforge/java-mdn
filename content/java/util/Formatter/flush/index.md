---
title: flush()
compat: java.util.Formatter#flush
---

# flush()

```java
public void flush()
```

## 描述

刷新这个 `Formatter`。如果输出目标实现了 `java.io.Flushable` 接口，会调用它的 `flush` 方法，把目标里缓冲的输出写到下层流。

`Formatter` 本身不保存待输出的缓冲区，它只负责转调目标的 `flush`：目标不是 `Flushable` 时（例如 `StringBuilder`）这个方法什么也不做，也不会报错；目标抛出 `IOException` 时异常被记录下来，之后可以通过 {{Jref java.util.Formatter#ioException}} 读取。`flush` 不会关闭 `Formatter`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Formatter` 已经通过调用 `close()` 关闭 | `FormatterClosedException` |

## 示例

**刷新实现 `Flushable` 的目标，以及关闭后调用抛异常**

<!-- doctest java/util/Formatter/FormatterJob074.java#flush-basic -->
```java
TrackingSink flushSink = new TrackingSink();
Formatter flushFmt = new Formatter(flushSink, Locale.US);
flushFmt.format("v=%d", 5);
flushFmt.flush();
System.out.println("写入 -> [" + flushSink.content + "]，目标 flush 调用次数 -> "
        + flushSink.flushes);
// => 写入 -> [v=5]，目标 flush 调用次数 -> 1
System.out.println("写入后尚未关闭 -> " + !flushSink.closed);
// => 写入后尚未关闭 -> true

StringBuilder plainSb = new StringBuilder();
Formatter plainFmt = new Formatter(plainSb, Locale.US);
plainFmt.format("v=%d", 6);
plainFmt.flush();
System.out.println("目标不是 Flushable 时 flush 静默返回 -> [" + plainSb + "]");
// => 目标不是 Flushable 时 flush 静默返回 -> [v=6]

flushFmt.close();
try {
    flushFmt.flush();
} catch (FormatterClosedException e) {
    System.out.println("关闭后 flush -> " + e.getClass().getSimpleName());
// => 关闭后 flush -> FormatterClosedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#flush}}

## 参见

- {{Jref java.util.Formatter#close}}：关闭格式化器并释放资源
- {{Jref java.util.Formatter#ioException}}：读取刷新或写入时发生的 `IOException`
- {{Jref java.util.Formatter#format}}：写入格式化内容
- [`Formatter`](../index.md)：这个类型的全部成员
