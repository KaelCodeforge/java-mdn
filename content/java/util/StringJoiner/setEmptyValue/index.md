---
title: setEmptyValue()
compat: java.util.StringJoiner#setEmptyValue
generated: true
---

# setEmptyValue()

`StringJoiner` 的 `setEmptyValue` 是实例方法，接收 1 个参数，返回 `StringJoiner`。

```java
public StringJoiner setEmptyValue(CharSequence emptyValue)
```

> 规范原文：Sets the sequence of characters to be used when determining the string representation of this StringJoiner and no elements have been added yet, that is, when it is empty. A copy of the emptyValue parameter is made for this purpose. Note that once an add method has been called, the StringJoiner is no longer considered empty, even if the element(s) added correspond to the empty String

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>emptyValue</code></dt>
<dd>the characters to return as the value of an empty StringJoiner</dd>
</dl>

## 返回值

this StringJoiner itself so the calls may be chained

## 异常

| 情况 | 抛出的异常 |
|---|---|
| when the emptyValue parameter is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#setEmptyValue}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#length}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员