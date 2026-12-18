---
title: internalGet()
compat: java.util.Calendar#internalGet
generated: true
---

# internalGet()

`Calendar` 的 `internalGet` 是实例方法，接收 1 个参数，返回 `int`。

```java
protected final int internalGet(int field)
```

> 规范原文：Returns the value of the given calendar field. This method does not involve normalization or validation of the field value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>field</code></dt>
<dd>the given calendar field</dd>
</dl>

## 返回值

the value for the given calendar field

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#internalGet}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员