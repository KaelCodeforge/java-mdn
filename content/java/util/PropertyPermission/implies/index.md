---
title: implies()
compat: java.util.PropertyPermission#implies
generated: true
---

# implies()

`PropertyPermission` 的 `implies` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean implies(java.security.Permission permission)
```

> 规范原文：Checks if this PropertyPermission object "implies" the specified permission. &lt;P&gt; More specifically, this method returns true if: &lt;ul&gt; &lt;li&gt; p is an instanceof PropertyPermission, &lt;li&gt; p's actions are a subset of this object's actions, and &lt;li&gt; p's name is implied by this object's name. For example, "java.*" implies "java.home". &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>permission</code></dt>
<dd>the permission to check against</dd>
</dl>

## 返回值

true if the specified permission is implied by this object, false if not

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PropertyPermission#implies}}

## 参见

- {{Jref java.util.PropertyPermission#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PropertyPermission#getActions}} —— 同类的方法，放在一起看更清楚
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员