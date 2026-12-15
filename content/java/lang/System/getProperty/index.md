---
title: getProperty()
compat: java.lang.System#getProperty
generated: true
---

# getProperty()

`System` 的 `getProperty` 是静态方法，返回 `String`，共 2 个重载。

```java
public static String getProperty(String key)
public static String getProperty(String key, String defaultValue)
```

> 规范原文：Gets the system property indicated by the specified key. First, if there is a security manager, its checkPropertyAccess method is called with the key as its argument. This may result in a SecurityException. If there is no current set of system properties, a set of system properties is first created and initialized in the same manner as for the getProperties method

> 其余重载：Gets the system property indicated by the specified key. First, if there is a security manager, its checkPropertyAccess method is called with the key as its argument. If there is no current set of system properties, a set of system properties is first created and initialized in the same manner as fo…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the name of the system property</dd>
<dt><code>defaultValue</code></dt>
<dd>a default value</dd>
</dl>

## 返回值

- the string value of the system property, or null if there is no property with that key
- the string value of the system property, or the default value if there is no property with that key

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#getProperty-String, java.lang.System#getProperty-String-String}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员