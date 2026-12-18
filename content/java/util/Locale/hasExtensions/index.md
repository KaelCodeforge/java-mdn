---
title: hasExtensions()
compat: java.util.Locale#hasExtensions
---

# hasExtensions()

```java
public boolean hasExtensions()
```

## 描述

判断该 `Locale` 是否带有任何扩展。这里的扩展包括 BCP 47 的扩展子标签和私有使用（private use）子标签，只要 `u`、`x` 等任一扩展存在就返回 `true`。

## 返回值

返回 `boolean`：带任意扩展时返回 `true`，否则返回 `false`。普通的三段式 Locale（如 `Locale.US`、`Locale.ROOT`）返回 `false`；通过 `forLanguageTag` 或 `Builder` 加上 `-u-…` 或 `-x-…` 的 Locale 返回 `true`。

## 示例

**是否带扩展**

<!-- doctest java/util/Locale/LocaleJob015.java#hasExtensions-basic -->
```java
{
    System.out.println("US -> " + Locale.US.hasExtensions());
// => US -> false
    System.out.println("forLanguageTag(\"en-US-u-ca-gregory\") -> "
            + Locale.forLanguageTag("en-US-u-ca-gregory").hasExtensions());
// => forLanguageTag("en-US-u-ca-gregory") -> true
    System.out.println("forLanguageTag(\"en-US-x-private\") -> "
            + Locale.forLanguageTag("en-US-x-private").hasExtensions());
// => forLanguageTag("en-US-x-private") -> true
    System.out.println("forLanguageTag(\"en-US\") -> "
            + Locale.forLanguageTag("en-US").hasExtensions());
// => forLanguageTag("en-US") -> false
    System.out.println("ROOT -> " + Locale.ROOT.hasExtensions());
// => ROOT -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#hasExtensions}}

## 参见

- {{Jref java.util.Locale#stripExtensions}} —— 去掉扩展后的副本
- {{Jref java.util.Locale#getExtension}} —— 按单字符键取扩展值
- {{Jref java.util.Locale#getExtensionKeys}} —— 当前 Locale 的扩展键集合
- {{Jref java.util.Locale#getUnicodeLocaleKeys}} —— Unicode 区域关键字集合
- [`Locale`](../index.md) —— 这个类型的全部成员
