---
title: close()
compat: java.util.Formatter#close
generated: true
---

# close()

`Formatter` 的 `close` 是实例方法，不接收参数。

```java
public void close()
```

> 规范原文：Closes this formatter. If the destination implements the java.io.Closeable interface, its close method will be invoked. Closing a formatter allows it to release resources it may be holding (such as open files). If the formatter is already closed, then invoking this method has no effect. Attempting to invoke any methods except #ioException() in this formatter after it has been closed will result in…

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#close}}

## 参见

- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#format-Locale-String-Object}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员