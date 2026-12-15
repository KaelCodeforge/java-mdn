---
title: compareTo()
compat: java.lang.Character#compareTo
generated: true
---

# compareTo()

`Character` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Character anotherCharacter)
```

> 规范原文：Compares two Character objects numerically

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherCharacter</code></dt>
<dd>the Character to be compared</dd>
</dl>

## 返回值

the value 0 if the argument Character is equal to this Character; a value less than 0 if this Character is numerically less than the Character argument; and a value greater than 0 if this Character is numerically greater than the Character argument (unsigned comparison). Note that this is strictly a…

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#compareTo}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员