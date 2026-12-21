---
title: parseInt()
compat: java.lang.Integer#parseInt
---

# parseInt()

```java
public static int parseInt(String string) throws NumberFormatException
public static int parseInt(String string, int radix) throws NumberFormatException
```

## 描述

把字符串解析成 `int`，两个重载：纯十进制版本和显式进制版本。数字符串解析的**正统入口**。

**所有非法输入一律 `NumberFormatException`**（运行时异常，不必显式捕获声明）：首尾空白、非法字符、超出 `int` 范围。要「宽松解析」先自己 `trim`。

## 参数

`string` —— 待解析字符串，可带正负号，**不允许首尾空白**；`radix` —— 进制，2 ~ 36。

## 返回值

返回解析出的 `int`。两个重载都返回原始类型 `int`，不返回 `Integer` 对象。

## 示例

<!-- doctest java/lang/Integer/IntegerParse.java#parse-int -->
```java
System.out.println("parseInt(\"42\") = " + Integer.parseInt("42"));
// => parseInt("42") = 42
System.out.println("parseInt(\"-42\") = " + Integer.parseInt("-42"));
// => parseInt("-42") = -42
System.out.println("parseInt(\"+7\") = " + Integer.parseInt("+7"));
// => parseInt("+7") = 7
System.out.println("parseInt(\"ff\", 16) = " + Integer.parseInt("ff", 16));
// => parseInt("ff", 16) = 255
try {
    Integer.parseInt(" 42");
} catch (NumberFormatException e) {
    System.out.println("前后带空格不认，抛 NumberFormatException");
// => 前后带空格不认，抛 NumberFormatException
}
try {
    Integer.parseInt("2147483648");
} catch (NumberFormatException e) {
    System.out.println("2147483648 超出 int 范围，抛 NumberFormatException");
// => 2147483648 超出 int 范围，抛 NumberFormatException
}
```
<!-- /doctest -->

**参见**：[decode()](../decode/) —— 认 `0x` / `#` / 前导 0 记号；[valueOf()](../valueOf/) —— 解析结果装箱版（结果相同，返回对象）

## 版本兼容性

{{Compat java.lang.Integer#parseInt-String, java.lang.Integer#parseInt-String-int}}
