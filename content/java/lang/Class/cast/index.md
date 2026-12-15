---
title: cast()
compat: java.lang.Class#cast
generated: true
---

# cast()

`Class` 的 `cast` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T cast(Object object)
```

> 规范原文：Casts an object to the class or interface represented by this Class object

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to be cast</dd>
</dl>

## 返回值

the object after casting, or null if obj is null

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the object is not null and is not assignable to the type T | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#cast}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#desiredAssertionStatus}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员