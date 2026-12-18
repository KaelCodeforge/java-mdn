---
title: filter()
compat: java.util.Locale#filter
---

# filter()

```java
public static List<Locale> filter(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales)
public static List<Locale> filter(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales, java.util.Locale.FilteringMode mode)
```

## 描述

按 RFC 4647 的 **filtering**（过滤）机制，从一组候选 `Locale` 中筛出匹配用户语言优先级列表的项，按优先级或权重降序返回。两参重载等价于三参传 `FilteringMode.AUTOSELECT_FILTERING`。

filtering 是「前缀匹配」：范围 `zh` 能匹配 `zh-CN`、`zh-TW`，范围 `en` 能匹配 `en-US`、`en-GB`。它和 {{Jref java.util.Locale#filterTags}} 的区别是候选和结果都是 `Locale` 对象；只给一个最佳匹配用 {{Jref java.util.Locale#lookup}}。

优先级高的范围排在前面：例如范围是 `zh;q=0.9, en;q=0.8`，结果里所有中文区域排在英文区域之前。

## 参数

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>用户的 Language Priority List，每项是一个 <code>LanguageRange</code>，已经按优先级或权重降序排好。通常由 <code>LanguageRange.parse</code> 解析 HTTP <code>Accept-Language</code> 风格的字符串得到。</dd>
<dt><code>locales</code></dt>
<dd>用于匹配的候选 <code>Locale</code> 集合。</dd>
<dt><code>mode</code></dt>
<dd>过滤模式，取 <code>Locale.FilteringMode</code> 的枚举值：<code>AUTOSELECT_FILTERING</code>、<code>EXTENDED_FILTERING</code>、<code>BASIC_FILTERING</code>、<code>REJECT_EXTENDED_RANGES</code>。两参重载固定使用 <code>AUTOSELECT_FILTERING</code>。</dd>
</dl>

## 返回值

返回匹配的 `Locale` 列表，按优先级或权重降序排列；没有任何匹配时返回**空列表**（不是 `null`）。返回的列表是可修改的，调用方可以往里增删元素。列表里是传入的 `locales` 中的实例，不会新建 `Locale`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `priorityList` 或 `locales` 为 `null` | `NullPointerException` |
| 指定 `FilteringMode.REJECT_EXTENDED_RANGES`，且 `priorityList` 中含扩展语言范围（如 `zh-*-CN`） | `IllegalArgumentException` |

只有三参重载会受模式影响；两参重载不会因为扩展语言范围抛 `IllegalArgumentException`。

## 示例

**基本过滤**

<!-- doctest java/util/Locale/LocaleJob014.java#filter-basic -->
```java
{
    List<LanguageRange> ranges = LanguageRange.parse("zh;q=0.9, en;q=0.8");
    Collection<Locale> candidates = Arrays.asList(Locale.US, Locale.UK,
            Locale.SIMPLIFIED_CHINESE, Locale.TRADITIONAL_CHINESE, Locale.FRANCE);
    List<Locale> matched = Locale.filter(ranges, candidates);
    System.out.println("matched -> " + matched);
// => matched -> [zh_CN, zh_TW, en_US, en_GB]
    matched.add(Locale.CANADA);
    System.out.println("返回的列表可修改，add 后 size -> " + matched.size());
// => 返回的列表可修改，add 后 size -> 5
}
```
<!-- /doctest -->

**无匹配、扩展范围和异常**

<!-- doctest java/util/Locale/LocaleJob014.java#filter-empty-and-modes -->
```java
{
    Collection<Locale> candidates = Arrays.asList(Locale.US, Locale.SIMPLIFIED_CHINESE);
    System.out.println("ja 无匹配 -> " + Locale.filter(LanguageRange.parse("ja"), candidates));
// => ja 无匹配 -> []
    System.out.println("extended zh-*-CN -> " + Locale.filter(LanguageRange.parse("zh-*-CN"),
            candidates, FilteringMode.EXTENDED_FILTERING));
// => extended zh-*-CN -> [zh_CN]
    try {
        Locale.filter(LanguageRange.parse("zh-*-CN"), candidates,
                FilteringMode.REJECT_EXTENDED_RANGES);
    } catch (IllegalArgumentException e) {
        System.out.println("REJECT_EXTENDED_RANGES 遇到扩展范围 -> "
                + e.getClass().getSimpleName());
// => REJECT_EXTENDED_RANGES 遇到扩展范围 -> IllegalArgumentException
    }
    try {
        Locale.filter(null, candidates);
    } catch (NullPointerException e) {
        System.out.println("priorityList 为 null -> " + e.getClass().getSimpleName());
// => priorityList 为 null -> NullPointerException
    }
    try {
        Locale.filter(LanguageRange.parse("en"), null);
    } catch (NullPointerException e) {
        System.out.println("locales 为 null -> " + e.getClass().getSimpleName());
// => locales 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#filter-List-Collection, java.util.Locale#filter-List-Collection-LocaleFilteringMode}}

## 参见

- {{Jref java.util.Locale#filterTags}} —— 同样的过滤，但候选和结果是语言标签字符串
- {{Jref java.util.Locale#lookup}} —— 只取最匹配的一个
- {{Jref java.util.Locale#LanguageRange}} —— `priorityList` 的元素类型
- {{Jref java.util.Locale#FilteringMode}} —— 过滤模式枚举
- [`Locale`](../index.md) —— 这个类型的全部成员
