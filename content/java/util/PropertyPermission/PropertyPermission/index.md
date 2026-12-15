---
title: PropertyPermission(...)
compat: java.util.PropertyPermission#PropertyPermission
generated: true
---

# PropertyPermission(...)

`PropertyPermission` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public PropertyPermission(String name, String actions)
```

> 规范原文：Creates a new PropertyPermission object with the specified name. The name is the name of the system property, and actions contains a comma-separated list of the desired actions granted on the property. Possible actions are "read" and "write"

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the PropertyPermission</dd>
<dt><code>actions</code></dt>
<dd>the actions string</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if name is null | `NullPointerException` |
| if name is empty or if actions is invalid | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PropertyPermission#PropertyPermission}}

## 参见

- {{Jref java.util.PropertyPermission#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PropertyPermission#getActions}} —— 同类的方法，放在一起看更清楚
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员