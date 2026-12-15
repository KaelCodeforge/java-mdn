---
title: lookup()
compat: java.util.Locale#lookup
generated: true
---

# lookup()

`Locale` 的 `lookup` 是静态方法，接收 2 个参数，返回 `Locale`。

```java
public static Locale lookup(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales)
```

> 规范原文：Returns a Locale instance for the best-matching language tag using the lookup mechanism defined in RFC 4647

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>user's Language Priority List in which each language tag is sorted in descending order bas…</dd>
<dt><code>locales</code></dt>
<dd>Locale instances used for matching</dd>
</dl>

## 返回值

the best matching Locale instance chosen based on priority or weight, or null if nothing matches

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if priorityList or tags is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#lookup}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员