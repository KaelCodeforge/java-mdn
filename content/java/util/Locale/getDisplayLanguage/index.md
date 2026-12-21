---
title: getDisplayLanguage()
compat: java.util.Locale#getDisplayLanguage
---

# getDisplayLanguage()

```java
public final String getDisplayLanguage()
public String getDisplayLanguage(java.util.Locale locale)
```

## 描述

返回适合展示给用户看的语言名称。无参重载按默认的 `DISPLAY` 区域做本地化，等价于传 `Locale.getDefault(Locale.Category.DISPLAY)`，结果取决于运行环境的默认显示区域；带参重载按传入的 `locale` 做本地化。无法按目标区域本地化时，先回退到英文名称，最后回退到 ISO 代码。如果该 `Locale` 没有指定语言，返回空字符串。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>决定用哪种语言显示名称的目标区域，不是要查询的语言本身。例如查 <code>Locale.FRANCE</code> 的语言名时传 <code>Locale.US</code> 得到英文名。不能为 <code>null</code>。仅带参重载有该参数。</dd>
</dl>

## 返回值

返回本地化后的语言显示名字符串。例如 `Locale.FRANCE.getDisplayLanguage(Locale.US)` 返回 `French`，`Locale.US.getDisplayLanguage(Locale.FRENCH)` 返回 `anglais`，`Locale.US.getDisplayLanguage(Locale.CHINESE)` 返回 `英文`；没有语言字段的 `Locale.ROOT` 返回 `""`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `locale` 为 `null` | `NullPointerException` |

## 示例

**指定显示语言**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayLanguage-basic -->
```java
{
    System.out.println("FRANCE in US -> " + Locale.FRANCE.getDisplayLanguage(Locale.US));
// => FRANCE in US -> French
    System.out.println("US in FRENCH -> " + Locale.US.getDisplayLanguage(Locale.FRENCH));
// => US in FRENCH -> anglais
    System.out.println("US in CHINESE -> " + Locale.US.getDisplayLanguage(Locale.CHINESE));
// => US in CHINESE -> 英文
    System.out.println("ROOT -> [" + Locale.ROOT.getDisplayLanguage(Locale.US) + "]");
// => ROOT -> []
}
```
<!-- /doctest -->

**使用默认 DISPLAY 区域与 null 校验**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayLanguage-default -->
```java
{
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    try {
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayLanguage());
// => 默认 DISPLAY 为 US 时 FRANCE -> French
    } finally {
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
    }
    try {
        Locale.US.getDisplayLanguage(null);
    } catch (NullPointerException e) {
        System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDisplayLanguage, java.util.Locale#getDisplayLanguage-Locale}}

## 参见

- {{Jref java.util.Locale#getLanguage}} —— 取语言代码而不是显示名
- {{Jref java.util.Locale#getDisplayCountry}} / {{Jref java.util.Locale#getDisplayScript}} / {{Jref java.util.Locale#getDisplayVariant}} —— 其他字段的显示名
- {{Jref java.util.Locale#getDisplayName}} —— 语言、script、国家、变体拼成的完整显示名
- [`Locale`](../index.md) —— 这个类型的全部成员
