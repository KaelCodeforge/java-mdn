---
title: and()
compat: java.util.function.BiPredicate#and
generated: true
---

# and()

两个条件都成立才算过

`BiPredicate` 的 `and` 是实例方法，接收 1 个参数，返回 `BiPredicate<T, U>`。

```java
public BiPredicate<T, U> and(java.util.function.BiPredicate<? super T, ? super U> other)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `BiPredicate<T, U>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BiPredicate#and}}

## 参见

- {{Jref java.util.function.BiPredicate#negate}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.BiPredicate#or}} —— 同类的方法，放在一起看更清楚
- [`BiPredicate`](../index.md) —— 这个类型的全部成员