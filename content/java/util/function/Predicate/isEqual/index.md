---
title: isEqual()
compat: java.util.function.Predicate#isEqual
generated: true
---

# isEqual()

造一个「等于这个对象」的条件，null 也安全

`Predicate` 的 `isEqual` 是静态方法，接收 1 个参数，返回 `Predicate<T>`。

```java
public static Predicate<T> isEqual(Object)
```

> 规范原文：Returns a predicate that tests if two arguments are equal according to Object)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of arguments to the predicate</dd>
<dt><code>targetRef</code></dt>
<dd>the object reference with which to compare for equality, which may be null</dd>
</dl>

## 返回值

a predicate that tests if two arguments are equal according to Object)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.Predicate#isEqual}}

## 参见

- {{Jref java.util.function.Predicate#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.Predicate#negate}} —— 同类的方法，放在一起看更清楚
- [`Predicate`](../index.md) —— 这个类型的全部成员