---
title: lookupTag()
compat: java.util.Locale#lookupTag
---

# lookupTag()

```java
public static String lookupTag(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.lang.String> tags)
```

## 描述

静态方法，按 RFC 4647 的 **lookup** 机制，从候选语言标签集合里选出与用户语言优先级列表最匹配的一个。

## 参数

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>用户的 Language Priority List，按优先级或权重从高到低排好序的 <code>LanguageRange</code> 列表。</dd>
<dt><code>tags</code></dt>
<dd>参与匹配的候选语言标签字符串集合。</dd>
</dl>

## 返回值

返回最匹配的语言标签，类型是 `String`；没有匹配时返回 `null`。匹配规则与 {{Jref java.util.Locale#lookup}} 相同：按优先级依次处理语言范围，把范围末尾的子标签逐个截掉直到与某个候选标签匹配（不区分大小写），第一个命中的返回；通配符 `*` 被忽略。注意返回的是匹配到的那个标签本身，与入参标签的大小写形式相关。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `priorityList` 或 `tags` 为 `null` | `NullPointerException` |

## 示例

**按优先级匹配语言标签**

<!-- doctest java/util/Locale/LocaleJob015.java#lookupTag-basic -->
```java
{
    List<LanguageRange> priorityList = LanguageRange.parse("en-gb, zh-cn;q=0.5");
    Collection<String> tags = Arrays.asList("en-us", "en-gb", "zh-cn");
    System.out.println("best tag -> " + Locale.lookupTag(priorityList, tags));
// => best tag -> en-gb
    List<LanguageRange> zh = LanguageRange.parse("zh-cn-x-private");
    System.out.println("zh-cn-x-private 截断到 zh-cn -> " + Locale.lookupTag(zh, tags));
// => zh-cn-x-private 截断到 zh-cn -> zh-cn
    List<LanguageRange> ja = LanguageRange.parse("ja-jp");
    System.out.println("无匹配 -> " + Locale.lookupTag(ja, tags));
// => 无匹配 -> null
    List<LanguageRange> onlyPriority = LanguageRange.parse("zh-cn, en-us;q=0.5");
    System.out.println("按优先级取第一个匹配 -> " + Locale.lookupTag(onlyPriority, tags));
// => 按优先级取第一个匹配 -> zh-cn
}
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Locale/LocaleJob015.java#lookupTag-null -->
```java
{
    try {
        Locale.lookupTag(null, Collections.singletonList("en-US"));
    } catch (NullPointerException ex) {
        System.out.println("priorityList 为 null -> " + ex.getClass().getName());
// => priorityList 为 null -> java.lang.NullPointerException
    }
    try {
        Locale.lookupTag(LanguageRange.parse("en"), null);
    } catch (NullPointerException ex) {
        System.out.println("tags 为 null -> " + ex.getClass().getName());
// => tags 为 null -> java.lang.NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#lookupTag}}

## 参见

- {{Jref java.util.Locale#lookup}} —— 同样的 lookup，返回 <code>Locale</code> 对象
- {{Jref java.util.Locale#filterTags-List-Collection}} —— 返回全部匹配标签的过滤机制
- {{Jref java.util.Locale#LanguageRange}} —— 语言范围与优先级列表的构造
- [`Locale`](../index.md) —— 这个类型的全部成员
