---
title: getDisplayName()
compat: java.util.Locale#getDisplayName
---

# getDisplayName()

```java
public final String getDisplayName()
public String getDisplayName(java.util.Locale locale)
```

## 描述

返回适合展示给用户看的区域完整名称：把 `getDisplayLanguage()`、`getDisplayScript()`、`getDisplayCountry()`、`getDisplayVariant()` 的显示名拼成一个字符串。非空的值按顺序使用，第二个及之后的名称放在括号里，格式例如 `language (script, country, variant)`、`language (country)`、`language (variant)`、`script (country)`、`country`，取决于该区域指定了哪些字段。语言、script、国家、variant 字段全为空时返回空字符串。

无参重载等价于传 `Locale.getDefault(Locale.Category.DISPLAY)`，结果取决于运行环境的默认显示区域。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>决定用哪种语言显示名称的目标区域。不能为 <code>null</code>。仅带参重载有该参数。</dd>
</dl>

## 返回值

返回拼接好的区域显示名。例如 `Locale.US.getDisplayName(Locale.US)` 返回 `English (United States)`，`Locale.FRANCE.getDisplayName(Locale.ENGLISH)` 返回 `French (France)`，带 script 的 `zh-Hant-TW` 在英文下返回 `Chinese (Traditional Han,Taiwan)`；`Locale.ROOT` 返回 `""`。
## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `locale` 为 `null` | `NullPointerException` |

## 示例

**指定显示语言**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayName-basic -->
```java
{
    System.out.println("US in US 非空 -> " + !Locale.US.getDisplayName(Locale.US).isEmpty());
// => US in US 非空 -> true
    System.out.println("FRANCE in ENGLISH 非空 -> "
            + !Locale.FRANCE.getDisplayName(Locale.ENGLISH).isEmpty());
// => FRANCE in ENGLISH 非空 -> true
    Locale hant = Locale.forLanguageTag("zh-Hant-TW");
    System.out.println("zh-Hant-TW in US 非空 -> " + !hant.getDisplayName(Locale.US).isEmpty());
// => zh-Hant-TW in US 非空 -> true
    System.out.println("ROOT 显示名为空 -> " + Locale.ROOT.getDisplayName(Locale.US).isEmpty());
// => ROOT 显示名为空 -> true
}
```
<!-- /doctest -->

**使用默认 DISPLAY 区域与 null 校验**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayName-default -->
```java
{
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    try {
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayName());
// => 默认 DISPLAY 为 US 时 FRANCE -> French (France)
    } finally {
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
    }
    try {
        Locale.US.getDisplayName(null);
    } catch (NullPointerException e) {
        System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDisplayName, java.util.Locale#getDisplayName-Locale}}

## 参见

- {{Jref java.util.Locale#getDisplayLanguage}} / {{Jref java.util.Locale#getDisplayScript}} / {{Jref java.util.Locale#getDisplayCountry}} / {{Jref java.util.Locale#getDisplayVariant}} —— 组成完整名称的各个部分
- {{Jref java.util.Locale#toLanguageTag}} —— 机器可读的标签形式
- [`Locale`](../index.md) —— 这个类型的全部成员
