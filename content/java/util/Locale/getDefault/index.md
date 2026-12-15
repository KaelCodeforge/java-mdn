---
title: getDefault()
compat: java.util.Locale#getDefault
generated: true
---

# getDefault()

`Locale` 的 `getDefault` 是静态方法，不接收参数，返回 `Locale`，共 2 个重载。

```java
public static Locale getDefault()
public static Locale getDefault(java.util.Locale.Category category)
```

> 规范原文：Gets the current value of the default locale for this instance of the Java Virtual Machine. The Java Virtual Machine sets the default locale during startup based on the host environment. It is used by many locale-sensitive methods if no locale is explicitly specified. It can be changed using the setDefault method

> 其余重载：Gets the current value of the default locale for the specified Category for this instance of the Java Virtual Machine. The Java Virtual Machine sets the default locale during startup based on the host environment. It is used by many locale-sensitive methods if no locale is explicitly specified. It c…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>category</code></dt>
<dd>- the specified category to get the default locale</dd>
</dl>

## 返回值

- the default locale for this instance of the Java Virtual Machine
- the default locale for the specified Category for this instance of the Java Virtual Machine

## 异常

| 情况 | 抛出的异常 |
|---|---|
| - if category is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getDefault, java.util.Locale#getDefault-LocaleCategory}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员