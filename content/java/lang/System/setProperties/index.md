---
title: setProperties()
compat: java.lang.System#setProperties
generated: true
---

# setProperties()

`System` 的 `setProperties` 是静态方法，接收 1 个参数。

```java
public static void setProperties(java.util.Properties props)
```

> 规范原文：Sets the system properties to the Properties argument. First, if there is a security manager, its checkPropertiesAccess method is called with no arguments. This may result in a security exception. The argument becomes the current set of system properties for use by the #getProperty(String) method. If the argument is null, then the current set of system properties is forgotten

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>props</code></dt>
<dd>the new system properties</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#setProperties}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员