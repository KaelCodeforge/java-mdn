---
title: valueOf()
compat: java.lang.Boolean#valueOf
generated: true
---

# valueOf()

`Boolean` 的 `valueOf` 是静态方法，接收 1 个参数，返回 `Boolean`，共 2 个重载。

```java
public static Boolean valueOf(String string)
public static Boolean valueOf(boolean value)
```

> 规范原文：Returns a Boolean with a value represented by the specified string. The Boolean returned represents a true value if the string argument is not null and is equal, ignoring case, to the string "true"

> 其余重载：Returns a Boolean instance representing the specified boolean value. If the specified boolean value is true, this method returns Boolean.TRUE; if it is false, this method returns Boolean.FALSE. If a new Boolean instance is not required, this method should generally be used in preference to the const…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>a string</dd>
<dt><code>value</code></dt>
<dd>a boolean value</dd>
</dl>

## 返回值

- the Boolean value represented by the string
- a Boolean instance representing b

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#valueOf-String, java.lang.Boolean#valueOf-boolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员