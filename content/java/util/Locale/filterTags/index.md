---
title: filterTags()
compat: java.util.Locale#filterTags
---

# filterTags()

```java
public static List<String> filterTags(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.lang.String> tags)
public static List<String> filterTags(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.lang.String> tags, java.util.Locale.FilteringMode mode)
```

## 描述

按 RFC 4647 的 **basic filtering**（基本过滤）机制，从一组语言标签字符串中筛出匹配用户语言优先级列表的项，按优先级或权重降序返回。两参重载等价于三参传 `FilteringMode.AUTOSELECT_FILTERING`。

与 {{Jref java.util.Locale#filter}} 的流程相同，区别是候选集合直接是 BCP 47 标签字符串（如 `"en-US"`、`"zh-CN"`），返回的也是字符串列表，省去构造 `Locale` 的开销。返回的标签是规范化后的小写形式，例如输入的 `"en-US"` 会以 `"en-us"` 出现在结果里。

## 参数

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>用户的 Language Priority List，每项是一个 <code>LanguageRange</code>，按优先级或权重降序排好。</dd>
<dt><code>tags</code></dt>
<dd>参与匹配的语言标签字符串集合。</dd>
<dt><code>mode</code></dt>
<dd>过滤模式，取 <code>Locale.FilteringMode</code> 的枚举值。两参重载固定使用 <code>AUTOSELECT_FILTERING</code>。</dd>
</dl>

## 返回值

返回匹配的语言标签列表，按优先级或权重降序排列；没有任何匹配时返回**空列表**（不是 `null`）。返回的列表是可修改的。结果保留 `tags` 里对应的标签字符串（统一成小写形式）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `priorityList` 或 `tags` 为 `null` | `NullPointerException` |
| 指定 `FilteringMode.REJECT_EXTENDED_RANGES`，且 `priorityList` 中含扩展语言范围（如 `zh-*-CN`） | `IllegalArgumentException` |

只有三参重载会受模式影响；两参重载不会因为扩展语言范围抛 `IllegalArgumentException`。

## 示例

**基本过滤**

<!-- doctest java/util/Locale/LocaleJob014.java#filterTags-basic -->
```java
{
    Collection<String> tags = Arrays.asList("en-US", "en-GB", "fr-FR", "zh-CN", "zh-TW");
    List<String> matched = Locale.filterTags(LanguageRange.parse("zh;q=0.9, en;q=0.8"), tags);
    System.out.println("matched -> " + matched);
// => matched -> [zh-cn, zh-tw, en-us, en-gb]
    matched.add("de-DE");
    System.out.println("返回的列表可修改，add 后 size -> " + matched.size());
// => 返回的列表可修改，add 后 size -> 5
}
```
<!-- /doctest -->

**无匹配、扩展范围和异常**

<!-- doctest java/util/Locale/LocaleJob014.java#filterTags-empty-and-modes -->
```java
{
    Collection<String> tags = Arrays.asList("en-US", "fr-FR", "zh-CN", "zh-TW");
    System.out.println("ja 无匹配 -> " + Locale.filterTags(LanguageRange.parse("ja"), tags));
// => ja 无匹配 -> []
    System.out.println("extended zh-*-CN -> " + Locale.filterTags(LanguageRange.parse("zh-*-CN"),
            tags, FilteringMode.EXTENDED_FILTERING));
// => extended zh-*-CN -> [zh-cn]
    try {
        Locale.filterTags(LanguageRange.parse("zh-*-CN"), tags,
                FilteringMode.REJECT_EXTENDED_RANGES);
    } catch (IllegalArgumentException e) {
        System.out.println("REJECT_EXTENDED_RANGES 遇到扩展范围 -> "
                + e.getClass().getSimpleName());
// => REJECT_EXTENDED_RANGES 遇到扩展范围 -> IllegalArgumentException
    }
    try {
        Locale.filterTags(null, tags);
    } catch (NullPointerException e) {
        System.out.println("priorityList 为 null -> " + e.getClass().getSimpleName());
// => priorityList 为 null -> NullPointerException
    }
    try {
        Locale.filterTags(LanguageRange.parse("en"), null);
    } catch (NullPointerException e) {
        System.out.println("tags 为 null -> " + e.getClass().getSimpleName());
// => tags 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#filterTags-List-Collection, java.util.Locale#filterTags-List-Collection-LocaleFilteringMode}}

## 参见

- {{Jref java.util.Locale#filter}} —— 同样的过滤，但候选是 `Locale` 对象
- {{Jref java.util.Locale#lookupTag}} —— 只取最匹配的一个标签
- {{Jref java.util.Locale#LanguageRange}} —— `priorityList` 的元素类型
- [`Locale`](../index.md) —— 这个类型的全部成员
