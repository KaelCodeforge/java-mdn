---
title: identity()
compat: java.util.function.Function#identity
generated: true
---

# identity()

原样返回输入的恒等函数

`Function` 的 `identity` 是静态方法，不接收参数，返回 `Function<T, T>`。

```java
public static Function<T, T> identity()
```

> 规范原文：Returns a function that always returns its input argument

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the type of the input and output objects to the function</dd>
</dl>

## 返回值

a function that always returns its input argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.Function#identity}}

## 参见

- {{Jref java.util.function.Function#andThen}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.Function#apply}} —— 同类的方法，放在一起看更清楚
- [`Function`](../index.md) —— 这个类型的全部成员