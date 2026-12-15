---
title: getLong()
compat: java.lang.Long#getLong
generated: true
---

# getLong()

`Long` 的 `getLong` 是静态方法，返回 `Long`，共 3 个重载。

```java
public static Long getLong(String propertyName)
public static Long getLong(String propertyName, Long value)
public static Long getLong(String propertyName, long value)
```

> 规范原文：Determines the long value of the system property with the specified name. The first argument is treated as the name of a system property. System properties are accessible through the java.lang.System#getProperty(java.lang.String) method. The string value of this property is then interpreted as a long value using the grammar supported by decode and a Long object representing this value is returned.…

> 其余重载：Returns the long value of the system property with the specified name. The first argument is treated as the name of a system property. System properties are accessible through the java.lang.System#getProperty(java.lang.String) method. The string value of this property is then interpreted as a long v…

> 其余重载：Determines the long value of the system property with the specified name. The first argument is treated as the name of a system property. System properties are accessible through the java.lang.System#getProperty(java.lang.String) method. The string value of this property is then interpreted as a lon…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>propertyName</code></dt>
<dd>property name</dd>
<dt><code>value</code></dt>
<dd>default value</dd>
</dl>

## 返回值

the Long value of the property

## 异常

| 情况 | 抛出的异常 |
|---|---|
| for the same reasons as System.getProperty | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#getLong-String, java.lang.Long#getLong-String-Long, java.lang.Long#getLong-String-long}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员