---
title: getUnicodeLocaleType()
compat: java.util.Locale#getUnicodeLocaleType
---

# getUnicodeLocaleType()

```java
public String getUnicodeLocaleType(String key)
```

## 描述

按指定的 Unicode 区域关键字，返回该 `Locale` 中对应的类型值。关键字以没有类型的形式声明时返回空字符串，根本没有定义这个关键字时返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>Unicode 区域关键字，必须是两个字母或数字字符（<code>[0-9a-zA-Z]{2}</code>），大小写不敏感。</dd>
</dl>

## 返回值

返回 `String`：关键字对应的类型值（全部小写，例如 `nu` → `"thai"`）；关键字被声明但没有类型时返回 `""`；当前 Locale 没有定义该关键字（或没有 `u` 扩展）时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 不是良构的两位字母数字 | `IllegalArgumentException` |
| `key` 为 `null` | `NullPointerException` |

## 示例

**按关键字取类型**

<!-- doctest java/util/Locale/LocaleJob015.java#getUnicodeLocaleType-basic -->
```java
{
    Locale loc = Locale.forLanguageTag("th-TH-u-nu-thai-ca-buddhist");
    System.out.println("key nu -> " + loc.getUnicodeLocaleType("nu"));
// => key nu -> thai
    System.out.println("key ca -> " + loc.getUnicodeLocaleType("ca"));
// => key ca -> buddhist
    System.out.println("key 大小写不敏感 NU -> " + loc.getUnicodeLocaleType("NU"));
// => key 大小写不敏感 NU -> thai
    System.out.println("未定义的 key co -> " + loc.getUnicodeLocaleType("co"));
// => 未定义的 key co -> null
    System.out.println("US 上取 nu -> " + Locale.US.getUnicodeLocaleType("nu"));
// => US 上取 nu -> null
    Locale noType = Locale.forLanguageTag("en-US-u-attr1");
    System.out.println("只声明属性时取 nu -> " + noType.getUnicodeLocaleType("nu"));
// => 只声明属性时取 nu -> null
    Locale typedNone = new Locale.Builder().setLanguage("en").setUnicodeLocaleKeyword("kb", "").build();
    System.out.println("关键字无类型 -> [" + typedNone.getUnicodeLocaleType("kb") + "]");
// => 关键字无类型 -> []
}
```
<!-- /doctest -->

**非法关键字**

<!-- doctest java/util/Locale/LocaleJob015.java#getUnicodeLocaleType-invalid -->
```java
{
    Locale loc = Locale.forLanguageTag("en-US-u-nu-thai");
    try {
        loc.getUnicodeLocaleType("n");
    } catch (IllegalArgumentException ex) {
        System.out.println("长度不对 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 长度不对 -> java.lang.IllegalArgumentException: Ill-formed Unicode locale key: n
    }
    try {
        loc.getUnicodeLocaleType("n-");
    } catch (IllegalArgumentException ex) {
        System.out.println("含非字母数字 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 含非字母数字 -> java.lang.IllegalArgumentException: Ill-formed Unicode locale key: n-
    }
    try {
        loc.getUnicodeLocaleType(null);
    } catch (NullPointerException ex) {
        System.out.println("key 为 null -> " + ex.getClass().getName());
// => key 为 null -> java.lang.NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getUnicodeLocaleType}}

## 参见

- {{Jref java.util.Locale#getUnicodeLocaleKeys}} —— 当前 Locale 有哪些关键字
- {{Jref java.util.Locale#getUnicodeLocaleAttributes}} —— 扩展里的属性集合
- {{Jref java.util.Locale#getExtension}} —— 按单字符键取原始扩展串
- [`Locale`](../index.md) —— 这个类型的全部成员
