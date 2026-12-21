---
title: OTHER_SYMBOL
compat: java.lang.Character#OTHER_SYMBOL
---

# OTHER_SYMBOL

```java
public static final byte OTHER_SYMBOL
```

## 描述

`Character` 的 **`OTHER_SYMBOL`** 常量是 Unicode 通用类别「其他符号」（Other Symbol）的类别值，固定为 `28`。

## 字段值

类型 `byte`，编译期常量，值为 `28`，对应 Unicode 通用类别 `So`（Other_Symbol）。

其他符号指不属于数学符号、货币符号、修饰符号的符号字符，例如版权符号 `©`（U+00A9）、注册商标符号 `®`、度数符号 `°`、框线符号以及 emoji 等。相比之下，`'+'` 属于 `MATH_SYMBOL`，`'$'` 属于 `CURRENCY_SYMBOL`，`'^'` 属于 {{Jref java.lang.Character#MODIFIER_SYMBOL}}。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于其他符号。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#other-symbol-basic -->
```java
char so = '\u00A9';
System.out.println("OTHER_SYMBOL = " + Character.OTHER_SYMBOL);
// => OTHER_SYMBOL = 28
System.out.println(String.format("U+%04X 的 getType = ", (int) so) + Character.getType(so));
// => U+00A9 的 getType = 28
System.out.println("getType(U+00A9) == OTHER_SYMBOL -> "
        + (Character.getType(so) == Character.OTHER_SYMBOL));
// => getType(U+00A9) == OTHER_SYMBOL -> true
System.out.println("'+' 的 getType = " + Character.getType('+')
        + "，是 So 吗 -> " + (Character.getType('+') == Character.OTHER_SYMBOL));
// => '+' 的 getType = 25，是 So 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#OTHER_SYMBOL}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#MODIFIER_SYMBOL}}：修饰符号类别
- {{Jref java.lang.Character#OTHER_PUNCTUATION}}：其他标点类别
- [`Character`](../index.md)：这个类型的全部成员
