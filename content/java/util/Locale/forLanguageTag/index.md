---
title: forLanguageTag()
compat: java.util.Locale#forLanguageTag
generated: true
---

# forLanguageTag()

`Locale` 的 `forLanguageTag` 是静态方法，接收 1 个参数，返回 `Locale`。

```java
public static Locale forLanguageTag(String languageTag)
```

> 规范原文：Returns a locale for the specified IETF BCP 47 language tag string. If the specified language tag contains any ill-formed subtags, the first such subtag and all following subtags are ignored. Compare to Locale.Builder#setLanguageTag which throws an exception in this case. The following conversions are performed:&lt;ul&gt; &lt;li&gt;The language code "und" is mapped to language "". &lt;li&gt;The la…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>languageTag</code></dt>
<dd>the language tag</dd>
</dl>

## 返回值

The locale that best represents the language tag

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if languageTag is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#forLanguageTag}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员