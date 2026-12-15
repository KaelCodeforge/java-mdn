---
title: lookupTag()
compat: java.util.Locale#lookupTag
generated: true
---

# lookupTag()

`Locale` 的 `lookupTag` 是静态方法，接收 2 个参数，返回 `String`。

```java
public static String lookupTag(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.lang.String> tags)
```

> 规范原文：Returns the best-matching language tag using the lookup mechanism defined in RFC 4647

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>user's Language Priority List in which each language tag is sorted in descending order bas…</dd>
<dt><code>tags</code></dt>
<dd>language tangs used for matching</dd>
</dl>

## 返回值

the best matching language tag chosen based on priority or weight, or null if nothing matches

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if priorityList or tags is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#lookupTag}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员