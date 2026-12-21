---
title: close()
compat: java.util.Formatter#close
---

# close()

```java
public void close()
```

## 描述

关闭这个 `Formatter`。如果输出目标实现了 `java.io.Closeable` 接口，会调用它的 `close` 方法；已经关闭时再次调用没有任何效果。

关闭 `Formatter` 让它释放可能持有的资源（例如打开的文件）。关闭后，`Formatter` 会丢弃对目标的引用；如果目标本身也实现了 `Closeable`，目标会被一并关闭。如果目标的 `close` 抛出 `IOException`，该异常不会从 `close` 抛出，而是被记录下来，可以通过 {{Jref java.util.Formatter#ioException}} 读取。

关闭之后再调用本类的任何方法（{{Jref java.util.Formatter#ioException}} 除外）都会抛出 `FormatterClosedException`，包括 `format`、`flush`、`out`、`locale` 和 `toString`。`close` 自身的重复调用是幂等的，不会抛异常。

## 返回值

没有返回值。

## 示例

**关闭会关闭 `Closeable` 目标，重复关闭无副作用，关闭后调用其它方法抛异常**

<!-- doctest java/util/Formatter/FormatterJob074.java#close-basic -->
```java
TrackingSink sink = new TrackingSink();
Formatter closeFmt = new Formatter(sink, Locale.US);
closeFmt.format("v=%d", 3);
closeFmt.close();
System.out.println("关闭前写入的内容 -> [" + sink.content + "]");
// => 关闭前写入的内容 -> [v=3]
System.out.println("实现了 Closeable 的目标被关闭 -> " + sink.closed);
// => 实现了 Closeable 的目标被关闭 -> true
closeFmt.close();
System.out.println("重复 close 不抛异常 -> 完成");
// => 重复 close 不抛异常 -> 完成
try {
    closeFmt.format("x");
} catch (FormatterClosedException e) {
    System.out.println("关闭后 format -> " + e.getClass().getSimpleName());
// => 关闭后 format -> FormatterClosedException
}
try {
    closeFmt.out();
} catch (FormatterClosedException e) {
    System.out.println("关闭后 out -> " + e.getClass().getSimpleName());
// => 关闭后 out -> FormatterClosedException
}
System.out.println("关闭后 ioException() 仍可调用 -> " + closeFmt.ioException());
// => 关闭后 ioException() 仍可调用 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#close}}

## 参见

- {{Jref java.util.Formatter#flush}}：把缓冲输出刷到目标流
- {{Jref java.util.Formatter#ioException}}：读取目标抛出的最后一个 `IOException`
- {{Jref java.util.Formatter#format}}：写入格式化内容
- [`Formatter`](../index.md)：这个类型的全部成员
