---
title: close()
compat: java.util.Scanner#close
generated: true
---

# close()

`Scanner` 的 `close` 是实例方法，不接收参数。

```java
public void close()
```

> 规范原文：Closes this scanner. If this scanner has not yet been closed then if its underlying readable also implements the java.io.Closeable interface then the readable's close method will be invoked. If this scanner is already closed then invoking this method will have no effect. Attempting to perform search operations after a scanner has been closed will result in an IllegalStateException

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#close}}

## 参见

- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#findInLine-Pattern}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员