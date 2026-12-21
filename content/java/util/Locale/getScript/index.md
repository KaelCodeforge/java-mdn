---
title: getScript()
compat: java.util.Locale#getScript
---

# getScript()

```java
public String getScript()
```

## 描述

返回该 `Locale` 的书写系统（script）代码：要么是空字符串，要么是 ISO 15924 的四字母代码，首字母大写、其余小写，例如 `"Latn"`、`"Cyrl"`、`"Hans"`。

用三参数构造器 `new Locale("zh", "CN")` 创建的 Locale 没有书写系统，返回 `""`；通过 `forLanguageTag("zh-Hant-TW")` 或 `Locale.Builder#setScript` 指定的才带 script，且会被归一成首字母大写的形式。

## 返回值

返回书写系统代码，类型是 `String`；未定义时返回 `""`。

## 示例

**读取与归一书写系统代码**

<!-- doctest java/util/Locale/LocaleJob015.java#getScript-basic -->
```java
{
    System.out.println("forLanguageTag(\"zh-Hant-TW\") -> "
            + Locale.forLanguageTag("zh-Hant-TW").getScript());
// => forLanguageTag("zh-Hant-TW") -> Hant
    System.out.println("forLanguageTag(\"sr-Cyrl-RS\") -> "
            + Locale.forLanguageTag("sr-Cyrl-RS").getScript());
// => forLanguageTag("sr-Cyrl-RS") -> Cyrl
    System.out.println("new Locale(\"zh\", \"CN\") -> [" + new Locale("zh", "CN").getScript() + "]");
// => new Locale("zh", "CN") -> []
    System.out.println("US -> [" + Locale.US.getScript() + "]");
// => US -> []
    Locale built = new Locale.Builder().setLanguage("zh").setScript("HANS").setRegion("CN").build();
    System.out.println("Builder setScript(\"HANS\") 归一 -> " + built.getScript());
// => Builder setScript("HANS") 归一 -> Hans
    System.out.println("Builder 构造结果 -> " + built);
// => Builder 构造结果 -> zh_CN_#Hans
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getScript}}

## 参见

- {{Jref java.util.Locale#getDisplayScript}} —— 书写系统的显示名称
- {{Jref java.util.Locale#getLanguage}} —— 语言代码
- {{Jref java.util.Locale#toLanguageTag}} —— 转成 BCP 47 语言标签
- [`Locale`](../index.md) —— 这个类型的全部成员
