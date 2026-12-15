---
title: valueOf()
compat: java.lang.Character#valueOf
generated: true
---

# valueOf()

`Character` 的 `valueOf` 是静态方法，接收 1 个参数，返回 `Character`。

```java
public static Character valueOf(char character)
```

> 规范原文：Returns a Character instance representing the specified char value. If a new Character instance is not required, this method should generally be used in preference to the constructor #Character(char), as this method is likely to yield significantly better space and time performance by caching frequently requested values. This method will always cache values in the range '\u005Cu0000' to '\u005Cu00…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>character</code></dt>
<dd>a char value</dd>
</dl>

## 返回值

a Character instance representing c

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#valueOf}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员