---
title: getBoolean()
compat: java.lang.Boolean#getBoolean
generated: true
---

# getBoolean()

`Boolean` 的 `getBoolean` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean getBoolean(String name)
```

> 规范原文：Returns true if and only if the system property named by the argument exists and is equal to the string "true". (Beginning with version 1.0.2 of the Java&lt;small&gt;&lt;sup&gt;TM&lt;/sup&gt;&lt;/small&gt; platform, the test of this string is case insensitive.) A system property is accessible through getProperty, a method defined by the System class. If there is no property with the specified name…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the system property name</dd>
</dl>

## 返回值

the boolean value of the system property

## 异常

| 情况 | 抛出的异常 |
|---|---|
| for the same reasons as System.getProperty | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#getBoolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员