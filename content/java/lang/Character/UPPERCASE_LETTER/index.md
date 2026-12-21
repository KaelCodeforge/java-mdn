---
title: UPPERCASE_LETTER
compat: java.lang.Character#UPPERCASE_LETTER
---

# UPPERCASE_LETTER

```java
public static final byte UPPERCASE_LETTER
```

## 描述

`Character` 的 **`UPPERCASE_LETTER`** 是 `byte` 常量，对应 Unicode 通用类别 `Lu`（大写字母）。`getType` 对大写字母返回这个值。

## 字段值

类型 `byte`，值 `1`，修饰符 `public static final`，赋值后不可变。

`getType(c) == Character.UPPERCASE_LETTER` 比 `isUpperCase(c)` 更精确：前者只认 Unicode 通用类别 `Lu`，后者还会考虑 `Other_Uppercase` 等附加属性。要想判断「是不是字母」而不管大小写，用 `isAlphabetic`。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#UPPERCASE_LETTER-category -->
```java
System.out.println("Character.UPPERCASE_LETTER -> " + Character.UPPERCASE_LETTER);
// => Character.UPPERCASE_LETTER -> 1
System.out.println("getType('A') == UPPERCASE_LETTER -> "
        + (Character.getType('A') == Character.UPPERCASE_LETTER));
// => getType('A') == UPPERCASE_LETTER -> true
System.out.println("getType('a') == UPPERCASE_LETTER -> "
        + (Character.getType('a') == Character.UPPERCASE_LETTER));
// => getType('a') == UPPERCASE_LETTER -> false
System.out.println("getType('中') == UPPERCASE_LETTER -> "
        + (Character.getType('中') == Character.UPPERCASE_LETTER));
// => getType('中') == UPPERCASE_LETTER -> false
System.out.println("getType(0x1D400) == UPPERCASE_LETTER -> "
        + (Character.getType(0x1D400) == Character.UPPERCASE_LETTER));
// => getType(0x1D400) == UPPERCASE_LETTER -> true
```
<!-- /doctest -->

`'A'` 和增补平面的数学粗体大写 `A`（`U+1D400`）都属于 `UPPERCASE_LETTER`，小写字母与汉字不属于。

## 版本兼容性

{{Compat java.lang.Character#UPPERCASE_LETTER}}

## 参见

- {{Jref java.lang.Character#getType}} —— 按通用类别常量返回字符类型
- {{Jref java.lang.Character#LOWERCASE_LETTER}} —— 对应的大写字母类别 `Ll`
- {{Jref java.lang.Character#isUpperCase}} —— 更宽泛的大写判定
- {{Jref java.lang.Character#isAlphabetic}} —— 判断字符是否属于字母
- [`Character`](../index.md) —— 这个类型的全部成员
