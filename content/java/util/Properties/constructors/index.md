---
title: Properties(...)
compat: java.util.Properties#constructors
generated: true
---

# Properties(...)

`Properties` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public Properties()
public Properties(java.util.Properties defaults)
```

> 规范原文：The Properties class represents a persistent set of properties. The Properties can be saved to a stream or loaded from a stream. Each key and its corresponding value in the property list is a string. A property list can contain another property list as its "defaults"; this second property list is searched if the property key is not found in the original property list. Because Properties inherits f…

> 其余重载：Creates an empty property list with the specified defaults

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>defaults</code></dt>
<dd>the defaults</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#Properties, java.util.Properties#Properties-Properties}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员