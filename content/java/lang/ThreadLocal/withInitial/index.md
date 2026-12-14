---
title: withInitial()
compat: java.lang.ThreadLocal#withInitial
generated: true
---

# withInitial()

`ThreadLocal` 的 `withInitial` 是静态方法，接收 1 个参数，返回 `ThreadLocal<S>`。

```java
public static ThreadLocal<S> withInitial(java.util.function.Supplier<? extends S>)
```

> 规范原文：Creates a thread local variable. The initial value of the variable is determined by invoking the get method on the Supplier

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;S&gt;</code></dt>
<dd>the type of the thread local's value</dd>
<dt><code>supplier</code></dt>
<dd>the supplier to be used to determine the initial value</dd>
</dl>

## 返回值

a new thread local variable

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified supplier is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadLocal#withInitial}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadLocal#remove}} —— 同类的方法，放在一起看更清楚
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员