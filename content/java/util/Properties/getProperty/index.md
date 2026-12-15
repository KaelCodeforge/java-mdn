---
title: getProperty()
compat: java.util.Properties#getProperty
generated: true
---

# getProperty()

`Properties` 的 `getProperty` 是实例方法，接收 1 个参数，返回 `String`，共 2 个重载。

```java
public String getProperty(String key)
public String getProperty(String key, String defaultValue)
```

> 规范原文：Searches for the property with the specified key in this property list. If the key is not found in this property list, the default property list, and its defaults, recursively, are then checked. The method returns null if the property is not found

> 其余重载：Searches for the property with the specified key in this property list. If the key is not found in this property list, the default property list, and its defaults, recursively, are then checked. The method returns the default value argument if the property is not found

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the property key</dd>
<dt><code>defaultValue</code></dt>
<dd>a default value</dd>
</dl>

## 返回值

the value in this property list with the specified key value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#getProperty-String, java.util.Properties#getProperty-String-String}}

## 参见

- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#load-InputStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员