---
title: toString()
compat: java.lang.Integer#toString
---

# toString()

```java
public String toString()
public static String toString(int value)
public static String toString(int value, int radix)
```

## 描述

三个重载：实例版 `toString()` 转十进制、静态版 `toString(int)` 同样转十进制、带进制版 `toString(int, radix)` 转 2 ~ 36 进制。

**进制版带负号，`toXxxString` 一族不带**——这是两族方法最实质的区别。此外，`radix` 越界时不会抛异常，而是静默退回十进制。

## 参数

`value` —— 待转换的数；`radix` —— 目标进制，2 ~ 36。

## 返回值

三个重载都返回 `String`：

- `toString()` 与 `toString(int value)`：返回该 `int` 值的十进制字符串表示，负数带负号。
- `toString(int value, int radix)`：返回该 `int` 值在指定进制下的字符串表示，同样带负号。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring -->
```java
Integer z = Integer.valueOf(42);
System.out.println(z.toString());
// => 42
System.out.println("拼字符串时自动调用：" + ("值=" + z));
// => 拼字符串时自动调用：值=42
```
<!-- /doctest -->

`toString(int)` 与实例版结果一致，通常直接用静态版（不必装箱）：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-int -->
```java
System.out.println(Integer.toString(255));
// => 255
System.out.println(Integer.toString(-255));
// => -255
```
<!-- /doctest -->

**带进制的版本**：负数带负号，这是它和 [toHexString()](../toHexString/) 一族的本质差异。**radix 越界不出异常，静默退回十进制**——这是 javadoc 明文写的行为，写错了不会有任何提示：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-radix -->
```java
System.out.println("255 的十六进制：" + Integer.toString(255, 16));
// => 255 的十六进制：ff
System.out.println("-255 的十六进制带负号：" + Integer.toString(-255, 16));
// => -255 的十六进制带负号：-ff
System.out.println("5 的二进制：" + Integer.toString(5, 2));
// => 5 的二进制：101
System.out.println("进制越界不出异常，退回十进制：" + Integer.toString(5, 37));
// => 进制越界不出异常，退回十进制：5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toString, java.lang.Integer#toString-int, java.lang.Integer#toString-int-int}}
