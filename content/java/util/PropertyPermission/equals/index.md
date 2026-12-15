---
title: equals()
compat: java.util.PropertyPermission#equals
generated: true
---

# equals()

`PropertyPermission` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Checks two PropertyPermission objects for equality. Checks that obj is a PropertyPermission, and has the same name and actions as this object. &lt;P&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object we are testing for equality with this object</dd>
</dl>

## 返回值

true if obj is a PropertyPermission, and has the same name and actions as this PropertyPermission object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PropertyPermission#equals}}

## 参见

- {{Jref java.util.PropertyPermission#getActions}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PropertyPermission#hashCode}} —— 同类的方法，放在一起看更清楚
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员