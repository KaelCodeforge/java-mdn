---
title: MAX_RADIX
compat: java.lang.Character#MAX_RADIX
---

# MAX_RADIX

```java
public static final int MAX_RADIX
```

## 描述

字符串与数字相互转换时允许的最大进制数，常量的值是 `36`。`Character.digit`、`Character.forDigit` 以及 `Integer.toString(int, int)` 等方法的 `radix` 参数都不应超过这个值。

## 字段值

类型 `int`，值为 `36`。三十六进制用数字 `0` 到 `9` 和字母 `a` 到 `z`（不区分大小写）表示 0 到 35。最小进制见 `MIN_RADIX`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-radix-basic -->
```java
System.out.println("MAX_RADIX = " + Character.MAX_RADIX);
// => MAX_RADIX = 36
System.out.println("255 按 36 进制写出 -> " + Integer.toString(255, Character.MAX_RADIX));
// => 255 按 36 进制写出 -> 73
System.out.println("digit('Z', MAX_RADIX) -> " + Character.digit('Z', Character.MAX_RADIX));
// => digit('Z', MAX_RADIX) -> 35
System.out.println("forDigit(35, MAX_RADIX) -> " + Character.forDigit(35, Character.MAX_RADIX));
// => forDigit(35, MAX_RADIX) -> z
System.out.println("digit('1', MAX_RADIX + 1) -> "
        + Character.digit('1', Character.MAX_RADIX + 1));
// => digit('1', MAX_RADIX + 1) -> -1
System.out.println("forDigit(10, MAX_RADIX + 1) 的整数值 -> "
        + (int) Character.forDigit(10, Character.MAX_RADIX + 1));
// => forDigit(10, MAX_RADIX + 1) 的整数值 -> 0
try {
    Integer.valueOf("1", Character.MAX_RADIX + 1);
} catch (NumberFormatException e) {
    System.out.println("基数 37 解析数字抛: " + e.getClass().getSimpleName());
// => 基数 37 解析数字抛: NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_RADIX}}

## 参见

- {{Jref java.lang.Character#MIN_RADIX}}：允许的最小进制数
- {{Jref java.lang.Character#digit}}：把一个字符按给定进制转成数字
- {{Jref java.lang.Character#forDigit}}：把数字按给定进制转成字符
- [`Character`](../index.md)：这个类型的全部成员
