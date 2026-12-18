---
title: setParent()
compat: java.util.ResourceBundle#setParent
generated: true
---

# setParent()

`ResourceBundle` 的 `setParent` 是实例方法，接收 1 个参数。

```java
protected void setParent(java.util.ResourceBundle parent)
```

> 规范原文：Sets the parent bundle of this bundle. The parent bundle is searched by getObject when this bundle does not contain a particular resource

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>parent</code></dt>
<dd>this bundle's parent bundle</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ResourceBundle#setParent}}

## 参见

- {{Jref java.util.ResourceBundle#clearCache}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ResourceBundle#containsKey}} —— 同类的方法，放在一起看更清楚
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员