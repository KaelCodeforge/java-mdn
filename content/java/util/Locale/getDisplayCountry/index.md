---
title: getDisplayCountry()
compat: java.util.Locale#getDisplayCountry
---

# getDisplayCountry()

返回适合展示给用户看的国家/地区名称。无参重载按默认的 `DISPLAY` 区域做本地化；带参重载按传入的 `locale` 做本地化。如果无法按目标区域本地化（例如缺少某语言的译名），先回退到英文名称，最后回退到 ISO 代码。如果该 `Locale` 没有指定国家，返回空字符串。

```java
public final String getDisplayCountry()
public String getDisplayCountry(java.util.Locale locale)
```

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>决定用哪种语言显示名称的目标区域，不是要查询的国家本身。例如查 <code>Locale.FRANCE</code> 的国家名时传 <code>Locale.US</code> 得到英文名。不能为 <code>null</code>。仅带参重载有该参数。</dd>
</dl>

## 返回值

返回本地化后的国家/地区显示名字符串。例如 `Locale.FRANCE.getDisplayCountry(Locale.US)` 返回 `France`，`Locale.US.getDisplayCountry(Locale.FRENCH)` 返回 `Etats-Unis`，`Locale.US.getDisplayCountry(Locale.CHINESE)` 返回 `美国`；没有国家字段的 `Locale.ENGLISH` 返回 `""`。无参重载等价于传 `Locale.getDefault(Locale.Category.DISPLAY)`，所以它的结果取决于运行环境的默认显示区域。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `locale` 为 `null` | `NullPointerException` |

## 示例

**指定显示语言**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayCountry-basic -->
```java
{
    System.out.println("FRANCE in US -> " + Locale.FRANCE.getDisplayCountry(Locale.US));
// => FRANCE in US -> France
    System.out.println("US in FRENCH -> " + Locale.US.getDisplayCountry(Locale.FRENCH));
// => US in FRENCH -> Etats-Unis
    System.out.println("US in CHINESE -> " + Locale.US.getDisplayCountry(Locale.CHINESE));
// => US in CHINESE -> 美国
    System.out.println("ENGLISH 没有国家 -> [" + Locale.ENGLISH.getDisplayCountry(Locale.US) + "]");
// => ENGLISH 没有国家 -> []
}
```
<!-- /doctest -->

**使用默认 DISPLAY 区域与 null 校验**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayCountry-default -->
```java
{
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    try {
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("默认 DISPLAY 为 US 时 FRANCE -> " + Locale.FRANCE.getDisplayCountry());
// => 默认 DISPLAY 为 US 时 FRANCE -> France
    } finally {
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
    }
    try {
        Locale.US.getDisplayCountry(null);
    } catch (NullPointerException e) {
        System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDisplayCountry, java.util.Locale#getDisplayCountry-Locale}}

## 参见

- {{Jref java.util.Locale#getCountry}} —— 取国家代码而不是显示名
- {{Jref java.util.Locale#getDisplayLanguage}} / {{Jref java.util.Locale#getDisplayScript}} / {{Jref java.util.Locale#getDisplayVariant}} —— 其他字段的显示名
- {{Jref java.util.Locale#getDisplayName}} —— 语言、script、国家、变体拼成的完整显示名
- [`Locale`](../index.md) —— 这个类型的全部成员
