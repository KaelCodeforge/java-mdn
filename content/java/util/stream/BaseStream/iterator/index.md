---
title: iterator()
compat: java.util.stream.BaseStream#iterator
generated: true
---

# iterator()

退化成老式迭代器，之后就只是一串遍历

`BaseStream` 的 `iterator` 是实例方法，不接收参数，返回 `Iterator<T>`。

```java
public abstract Iterator<T> iterator()
```

## 返回值

返回 `Iterator<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.BaseStream#iterator}}

## 参见

- {{Jref java.util.stream.BaseStream#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.BaseStream#isParallel}} —— 同类的方法，放在一起看更清楚
- [`BaseStream`](../index.md) —— 这个类型的全部成员