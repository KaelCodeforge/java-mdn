---
title: toLanguageTag()
compat: java.util.Locale#toLanguageTag
---

# toLanguageTag()

```java
public String toLanguageTag()
```

## 描述

返回表示该 `Locale` 的良构 IETF BCP 47 语言标签，例如 `en-US`、`zh-Hant-TW`、`th-TH-u-nu-thai`。需要把 Locale 当字符串交换时应该用这个方法，而不是 {{Jref java.util.Locale#toString}}。

该方法生成的标签**语法上一定良构**，但不一定是 IANA 子标签注册表里已注册的合法标签，例如 `new Locale("xx", "YY").toLanguageTag()` 返回 `"xx-YY"`。

## 返回值

返回 BCP 47 语言标签，类型是 `String`，各部分用 `-` 连接，按 language、script、region、variant、extensions、private use 的顺序输出。对于不符合 BCP 47 语法要求的字段，处理规则如下：

| 字段 | 不合规时的处理 |
|---|---|
| language | 为空或不是良构语言（如 `"a"`、`"e2"`）时输出为 `"und"`（未确定） |
| country | 不是良构地区（如 `"12"`、`"USA"`）时省略 |
| variant | 良构时每个子段作为一个子标签输出；子段都匹配 `[0-9a-zA-Z]{1,8}` 但整体不合规时，从第一个不合规子段起放进私有扩展 `x-lvariant-…`；有子段不匹配时截断，剩余部分同样放进 `x-lvariant-…` |

此外还做两种历史兼容转换：旧的 ISO 语言代码 `iw`、`ji`、`in` 分别转成 `he`、`yi`、`id`；语言 `no`、国家 `NO`、变体 `NY` 组合转成 `nn-NO`。

## 示例

**常见 Locale 的语言标签**

<!-- doctest java/util/Locale/LocaleJob015.java#toLanguageTag-basic -->
```java
{
    System.out.println("US -> " + Locale.US.toLanguageTag());
// => US -> en-US
    System.out.println("UK -> " + Locale.UK.toLanguageTag());
// => UK -> en-GB
    System.out.println("SIMPLIFIED_CHINESE -> " + Locale.SIMPLIFIED_CHINESE.toLanguageTag());
// => SIMPLIFIED_CHINESE -> zh-CN
    System.out.println("ENGLISH -> " + Locale.ENGLISH.toLanguageTag());
// => ENGLISH -> en
    System.out.println("new Locale(\"zh\", \"CN\") -> " + new Locale("zh", "CN").toLanguageTag());
// => new Locale("zh", "CN") -> zh-CN
    System.out.println("ROOT -> " + Locale.ROOT.toLanguageTag());
// => ROOT -> und
    System.out.println("forLanguageTag(\"zh-Hant-TW\") 往返 -> "
            + Locale.forLanguageTag("zh-Hant-TW").toLanguageTag());
// => forLanguageTag("zh-Hant-TW") 往返 -> zh-Hant-TW
    System.out.println("带扩展 en-US-u-ca-gregory -> "
            + Locale.forLanguageTag("en-US-u-ca-gregory").toLanguageTag());
// => 带扩展 en-US-u-ca-gregory -> en-US-u-ca-gregory
}
```
<!-- /doctest -->

**非良构字段的处理与特殊转换**

<!-- doctest java/util/Locale/LocaleJob015.java#toLanguageTag-special -->
```java
{
    System.out.println("旧代码 iw -> " + new Locale("iw").toLanguageTag());
// => 旧代码 iw -> he
    System.out.println("旧代码 ji -> " + new Locale("ji").toLanguageTag());
// => 旧代码 ji -> yi
    System.out.println("旧代码 in -> " + new Locale("in").toLanguageTag());
// => 旧代码 in -> id
    System.out.println("no_NO_NY -> " + new Locale("no", "NO", "NY").toLanguageTag());
// => no_NO_NY -> nn-NO
    System.out.println("空语言 -> " + new Locale("").toLanguageTag());
// => 空语言 -> und
    System.out.println("非法国家 USA 被省略 -> " + new Locale("en", "USA").toLanguageTag());
// => 非法国家 USA 被省略 -> en
    System.out.println("合法变体 POSIX -> " + new Locale("en", "US", "POSIX").toLanguageTag());
// => 合法变体 POSIX -> en-US-POSIX
    System.out.println("过短的变体 WIN 走私有扩展 -> " + new Locale("en", "US", "WIN").toLanguageTag());
// => 过短的变体 WIN 走私有扩展 -> en-US-x-lvariant-WIN
    System.out.println("xx_YY 只是格式合法 -> " + new Locale("xx", "YY").toLanguageTag());
// => xx_YY 只是格式合法 -> xx-YY
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#toLanguageTag}}

## 参见

- {{Jref java.util.Locale#forLanguageTag}} —— 从语言标签构造 Locale
- {{Jref java.util.Locale#toString}} —— 面向调试的旧式字符串表示
- {{Jref java.util.Locale#lookup}} —— 按语言范围匹配 Locale
- [`Locale`](../index.md) —— 这个类型的全部成员
