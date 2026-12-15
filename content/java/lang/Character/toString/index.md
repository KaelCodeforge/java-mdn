---
title: toString()
compat: java.lang.Character#toString
generated: true
---

# toString()

`Character` 的 `toString` 是实例方法，返回 `String`，共 2 个重载。

```java
public String toString()
public static String toString(char character)
```

> 规范原文：Returns the name of this subset

> 其余重载：Returns a String object representing the specified char. The result is a string of length 1 consisting solely of the specified char

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>the char to be converted</dd>
</dl>

## 返回值

the string representation of the specified char

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#toString, java.lang.Character#toString-char}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员