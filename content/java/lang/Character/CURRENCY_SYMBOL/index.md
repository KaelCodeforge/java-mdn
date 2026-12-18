---
title: CURRENCY_SYMBOL
compat: java.lang.Character#CURRENCY_SYMBOL
---

# CURRENCY_SYMBOL

```java
public static final byte CURRENCY_SYMBOL
```

## 描述

Unicode 通用类别 `Sc`（Symbol, currency，货币符号）的类别常量。美元符号 `$` 等货币符号属于这一类，`Character.getType('$')` 返回这个值。

## 字段值

类型 `byte`，值为 `26`，表示通用类别 `Sc`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#currency-symbol-basic -->
```java
char sc = '$';
System.out.println("CURRENCY_SYMBOL = " + Character.CURRENCY_SYMBOL);
// => CURRENCY_SYMBOL = 26
System.out.println("'$' 的 getType = " + Character.getType(sc));
// => '$' 的 getType = 26
System.out.println("getType('$') == CURRENCY_SYMBOL -> "
        + (Character.getType(sc) == Character.CURRENCY_SYMBOL));
// => getType('$') == CURRENCY_SYMBOL -> true
System.out.println("'#' 的 getType = " + Character.getType('#')
        + "，是 Sc -> " + (Character.getType('#') == Character.CURRENCY_SYMBOL));
// => '#' 的 getType = 24，是 Sc -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#CURRENCY_SYMBOL}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#MATH_SYMBOL}}：另一类符号：数学符号
- [`Character`](../index.md)：这个类型的全部成员
