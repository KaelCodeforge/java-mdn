---
title: andThen()
compat: java.util.function.BiConsumer#andThen
generated: true
---

# andThen()

先自己消费一次，再把同一对参数交给下一个 BiConsumer

`BiConsumer` 的 `andThen` 是实例方法，接收 2 个参数，返回 `BiConsumer<T, U>`。

```java
public BiConsumer<T, U> andThen(java.util.function.BiConsumer<? super T, ? super U>)
```

## 返回值

返回 `BiConsumer<T, U>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BiConsumer#andThen}}

## 参见

- {{Jref java.util.function.BiConsumer#accept}} —— 同类的方法，放在一起看更清楚
- [`BiConsumer`](../index.md) —— 这个类型的全部成员