---
title: isSet()
compat: java.util.Calendar#isSet-int
generated: true
---

# isSet()

`Calendar` 的 `isSet` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public final boolean isSet(int field)
```

> 规范原文：Determines if the given calendar field has a value set, including cases that the value has been set by internal fields calculations triggered by a get method call

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the calendar field to test</dd>
</dl>

## 返回值

true if the given calendar field has a value set; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#isSet-int}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员