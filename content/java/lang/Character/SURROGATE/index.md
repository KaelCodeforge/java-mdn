---
title: SURROGATE
compat: java.lang.Character#SURROGATE
---

# SURROGATE

```java
public static final byte SURROGATE
```

## 描述

`Character` 的 **`SURROGATE`** 常量是 Unicode 通用类别「代理项」（Surrogate）的类别值，固定为 `19`。

## 字段值

类型 `byte`，编译期常量，值为 `19`，对应 Unicode 通用类别 `Cs`（Surrogate）。

它表示 UTF-16 代理码元所在的区域 `U+D800` 到 `U+DFFF` 上的字符类别。单独的代理码元并不是合法的 Unicode 字符，只是拼接补充字符时的半个码元，`Character.getType('\uD800')` 返回 `SURROGATE`。判断某个 `char` 是否为代理码元可用 {{Jref java.lang.Character#isSurrogate}}，判断是高代理还是低代理可用 `Character.isHighSurrogate`、`Character.isLowSurrogate`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#surrogate-basic -->
```java
char cs = '\uD800';
System.out.println("SURROGATE = " + Character.SURROGATE);
// => SURROGATE = 19
System.out.println(String.format("U+%04X 的 getType = ", (int) cs) + Character.getType(cs));
// => U+D800 的 getType = 19
System.out.println("getType('\\uD800') == SURROGATE -> "
        + (Character.getType(cs) == Character.SURROGATE));
// => getType('\uD800') == SURROGATE -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Cs 吗 -> " + (Character.getType('A') == Character.SURROGATE));
// => 'A' 的 getType = 1，是 Cs 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#SURROGATE}}

## 参见

- {{Jref java.lang.Character#isSurrogate}}：判断 `char` 是否为代理码元
- {{Jref java.lang.Character#isHighSurrogate}}：判断是否为高代理码元
- {{Jref java.lang.Character#isLowSurrogate}}：判断是否为低代理码元
- {{Jref java.lang.Character#MIN_SURROGATE}}：代理码元的下界 `U+D800`
- [`Character`](../index.md)：这个类型的全部成员
