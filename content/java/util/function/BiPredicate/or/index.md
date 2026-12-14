---
title: or()
compat: java.util.function.BiPredicate#or
generated: true
---

# or()

任一条件成立就算过

`BiPredicate` 的 `or` 是实例方法，接收 2 个参数，返回 `BiPredicate<T, U>`。

```java
public BiPredicate<T, U> or(java.util.function.BiPredicate<? super T, ? super U>)
```

## 返回值

返回 `BiPredicate<T, U>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BiPredicate#or}}

## 参见

- {{Jref java.util.function.BiPredicate#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.BiPredicate#negate}} —— 同类的方法，放在一起看更清楚
- [`BiPredicate`](../index.md) —— 这个类型的全部成员