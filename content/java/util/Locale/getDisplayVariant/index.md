---
title: getDisplayVariant()
compat: java.util.Locale#getDisplayVariant
---

# getDisplayVariant()

```java
public final String getDisplayVariant()
public String getDisplayVariant(java.util.Locale locale)
```

## 描述

返回适合展示给用户看的 variant（变体）代码名称。无参重载按默认的 `DISPLAY` 区域做本地化，等价于传 `Locale.getDefault(Locale.Category.DISPLAY)`，结果取决于运行环境的默认显示区域；带参重载按传入的 `locale` 做本地化。如果该 `Locale` 没有指定 variant 代码，返回空字符串。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>决定用哪种语言显示 variant 名称的目标区域。不能为 <code>null</code>。仅带参重载有该参数。</dd>
</dl>

## 返回值

返回本地化后的 variant 显示名字符串。没有对应译名时会回退到 variant 代码本身，例如 `de-DE-x-lvariant-POSIX` 的 variant 是 `POSIX`，`getDisplayVariant(Locale.US)` 返回 `POSIX`；没有 variant 的 `Locale.US` 返回 `""`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `locale` 为 `null` | `NullPointerException` |

## 示例

**指定显示语言**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayVariant-basic -->
```java
{
    Locale posix = Locale.forLanguageTag("de-DE-x-lvariant-POSIX");
    System.out.println("variant code -> " + posix.getVariant());
// => variant code -> POSIX
    System.out.println("POSIX in US -> " + posix.getDisplayVariant(Locale.US));
// => POSIX in US -> POSIX
    System.out.println("POSIX in CHINESE -> " + posix.getDisplayVariant(Locale.CHINESE));
// => POSIX in CHINESE -> POSIX
    System.out.println("US 没有 variant -> [" + Locale.US.getDisplayVariant(Locale.US) + "]");
// => US 没有 variant -> []
}
```
<!-- /doctest -->

**使用默认 DISPLAY 区域与 null 校验**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayVariant-default -->
```java
{
    Locale posix = Locale.forLanguageTag("de-DE-x-lvariant-POSIX");
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    try {
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("默认 DISPLAY 为 US 时 POSIX -> " + posix.getDisplayVariant());
// => 默认 DISPLAY 为 US 时 POSIX -> POSIX
    } finally {
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
    }
    try {
        posix.getDisplayVariant(null);
    } catch (NullPointerException e) {
        System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDisplayVariant, java.util.Locale#getDisplayVariant-Locale}}

## 参见

- {{Jref java.util.Locale#getVariant}} —— 取 variant 代码而不是显示名
- {{Jref java.util.Locale#getDisplayLanguage}} / {{Jref java.util.Locale#getDisplayScript}} / {{Jref java.util.Locale#getDisplayCountry}} —— 其他字段的显示名
- {{Jref java.util.Locale#getDisplayName}} —— 拼成的完整显示名
- [`Locale`](../index.md) —— 这个类型的全部成员
