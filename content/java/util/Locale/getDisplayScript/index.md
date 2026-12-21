---
title: getDisplayScript()
compat: java.util.Locale#getDisplayScript
---

# getDisplayScript()

```java
public String getDisplayScript()
public String getDisplayScript(java.util.Locale locale)
```

## 描述

返回适合展示给用户看的 script（文字系统）名称。无参重载按默认的 `DISPLAY` 区域做本地化，等价于传 `Locale.getDefault(Locale.Category.DISPLAY)`，结果取决于运行环境的默认显示区域；带参重载按传入的 `locale` 做本地化。如果该 `Locale` 没有指定 script 代码，返回空字符串。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>决定用哪种语言显示 script 名称的目标区域。不能为 <code>null</code>。仅带参重载有该参数。</dd>
</dl>

## 返回值

返回本地化后的 script 显示名字符串。例如 `zh-Hant-TW` 的 `getScript()` 是 `Hant`，在 `Locale.US` 下 `getDisplayScript(Locale.US)` 返回 `Traditional Han`，在 `Locale.CHINESE` 下返回 `繁体中文`；没有 script 的 `Locale.US` 返回 `""`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `locale` 为 `null` | `NullPointerException` |

## 示例

**指定显示语言**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayScript-basic -->
```java
{
    Locale hant = Locale.forLanguageTag("zh-Hant-TW");
    System.out.println("zh-Hant-TW getScript() -> " + hant.getScript());
// => zh-Hant-TW getScript() -> Hant
    System.out.println("in US 非空 -> " + !hant.getDisplayScript(Locale.US).isEmpty());
// => in US 非空 -> true
    System.out.println("in CHINESE 非空 -> " + !hant.getDisplayScript(Locale.CHINESE).isEmpty());
// => in CHINESE 非空 -> true
    System.out.println("US 没有 script -> [" + Locale.US.getDisplayScript(Locale.US) + "]");
// => US 没有 script -> []
}
```
<!-- /doctest -->

**使用默认 DISPLAY 区域与 null 校验**

<!-- doctest java/util/Locale/LocaleJob014.java#getDisplayScript-default -->
```java
{
    Locale hant = Locale.forLanguageTag("zh-Hant-TW");
    String expected = hant.getDisplayScript(Locale.US);
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    try {
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("默认 DISPLAY 为 US 时与显式 US 一致 -> "
                + expected.equals(hant.getDisplayScript()));
// => 默认 DISPLAY 为 US 时与显式 US 一致 -> true
    } finally {
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
    }
    try {
        hant.getDisplayScript(null);
    } catch (NullPointerException e) {
        System.out.println("locale 为 null -> " + e.getClass().getSimpleName());
// => locale 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDisplayScript, java.util.Locale#getDisplayScript-Locale}}

## 参见

- {{Jref java.util.Locale#getScript}} —— 取 script 代码（如 `Hant`）而不是显示名
- {{Jref java.util.Locale#getDisplayLanguage}} / {{Jref java.util.Locale#getDisplayCountry}} / {{Jref java.util.Locale#getDisplayVariant}} —— 其他字段的显示名
- {{Jref java.util.Locale#getDisplayName}} —— 拼成的完整显示名
- [`Locale`](../index.md) —— 这个类型的全部成员
