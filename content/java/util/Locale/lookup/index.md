---
title: lookup()
compat: java.util.Locale#lookup
---

# lookup()

```java
public static Locale lookup(java.util.List<java.util.Locale.LanguageRange> priorityList, java.util.Collection<java.util.Locale> locales)
```

## 描述

静态方法，按 RFC 4647 的 **lookup** 机制，从候选 `Locale` 集合里选出与用户语言优先级列表最匹配的一个。

它按优先级依次处理每个范围：把范围从末尾逐个截掉子标签后与候选 Locale 的语言标签做匹配（不区分大小写），第一个匹配上的就是结果；通配符 `*` 在 lookup 中被忽略。lookup 只截短范围，不会补全或改写候选标签，所以范围 `zh-CN-x-private` 可以截断到 `zh-CN` 命中，而 `zh-Hans-CN` 截断到 `zh` 后不会命中 `zh-CN`。

## 参数

<dl class="api-list">
<dt><code>priorityList</code></dt>
<dd>用户的 Language Priority List，按优先级或权重从高到低排好序的 <code>LanguageRange</code> 列表。</dd>
<dt><code>locales</code></dt>
<dd>参与匹配的候选 <code>Locale</code> 集合。</dd>
</dl>

## 返回值

返回最匹配的 `Locale`，没有匹配时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `priorityList` 或 `locales` 为 `null` | `NullPointerException` |

## 示例

**按优先级选出最匹配的 Locale**

<!-- doctest java/util/Locale/LocaleJob015.java#lookup-basic -->
```java
{
    List<LanguageRange> priorityList = LanguageRange.parse("fr-FR, en-GB;q=0.8, en;q=0.6");
    Collection<Locale> locales = Arrays.asList(Locale.US, Locale.UK, Locale.FRANCE, Locale.JAPAN);
    Locale best = Locale.lookup(priorityList, locales);
    System.out.println("priorityList 条数 -> " + priorityList.size());
// => priorityList 条数 -> 4
    System.out.println("首项 -> " + priorityList.get(0).getRange() + " (q=" + priorityList.get(0).getWeight() + ")");
// => 首项 -> fr-fr (q=1.0)
    System.out.println("best -> " + best);
// => best -> fr_FR
    System.out.println("best.equals(Locale.FRANCE) -> " + Locale.FRANCE.equals(best));
// => best.equals(Locale.FRANCE) -> true
}
```
<!-- /doctest -->

**截断范围、无匹配与通配符**

<!-- doctest java/util/Locale/LocaleJob015.java#lookup-truncate -->
```java
{
    Collection<Locale> locales = Arrays.asList(Locale.US, Locale.CHINA);
    List<LanguageRange> longRange = LanguageRange.parse("zh-CN-x-private");
    System.out.println("zh-CN-x-private 逐级截断到 zh-CN -> "
            + Locale.lookup(longRange, locales));
// => zh-CN-x-private 逐级截断到 zh-CN -> zh_CN
    List<LanguageRange> miss = LanguageRange.parse("ja-JP");
    System.out.println("无匹配 -> " + Locale.lookup(miss, locales));
// => 无匹配 -> null
    List<LanguageRange> wildcard = LanguageRange.parse("*");
    System.out.println("通配符 * 被忽略 -> " + Locale.lookup(wildcard, locales));
// => 通配符 * 被忽略 -> null
    List<LanguageRange> fallback = LanguageRange.parse("fr, en-GB;q=0.5");
    System.out.println("优先项不匹配时看下一项 -> "
            + Locale.lookup(fallback, Arrays.asList(Locale.US, Locale.UK)));
// => 优先项不匹配时看下一项 -> en_GB
}
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Locale/LocaleJob015.java#lookup-null -->
```java
{
    try {
        Locale.lookup(null, Collections.singletonList(Locale.US));
    } catch (NullPointerException ex) {
        System.out.println("priorityList 为 null -> " + ex.getClass().getName());
// => priorityList 为 null -> java.lang.NullPointerException
    }
    try {
        Locale.lookup(LanguageRange.parse("en"), null);
    } catch (NullPointerException ex) {
        System.out.println("locales 为 null -> " + ex.getClass().getName());
// => locales 为 null -> java.lang.NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#lookup}}

## 参见

- {{Jref java.util.Locale#lookupTag}} —— 同样的 lookup，匹配对象是语言标签字符串
- {{Jref java.util.Locale#filter-List-Collection}} —— 返回全部匹配结果的过滤机制
- {{Jref java.util.Locale#LanguageRange}} —— 语言范围与优先级列表的构造
- [`Locale`](../index.md) —— 这个类型的全部成员
