---
title: toString()
compat: java.lang.Boolean#toString
generated: true
---

# toString()

`Boolean` 的 `toString` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String toString()
public static String toString(boolean value)
```

> 规范原文：Returns a String object representing this Boolean's value. If this object represents the value true, a string equal to "true" is returned. Otherwise, a string equal to "false" is returned

> 其余重载：Returns a String object representing the specified boolean. If the specified boolean is true, then the string "true" will be returned, otherwise the string "false" will be returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the boolean to be converted</dd>
</dl>

## 返回值

- a string representation of this object
- the string representation of the specified boolean

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#toString, java.lang.Boolean#toString-boolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员