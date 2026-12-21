---
title: getCodePoint()
compat: java.util.IllegalFormatCodePointException#getCodePoint
---

# getCodePoint()

```java
public int getCodePoint()
```

## 描述

返回导致异常的非法 Unicode 码点，即按 `Character.isValidCodePoint` 判定为无效的那个码点值。

返回值就是创建异常时传入的整数：`Formatter` 抛出异常时是 `%c` 转换收到的那个非法整数（例如 `0x110000` 或 `-1`），直接构造时是传给构造器的 `value`。本方法不做范围检查、不做格式化，原样返回保存的 `int`。

## 返回值

返回 `int`，即异常保存的非法码点值。该值可能超出 `0` 到 `0x10FFFF` 的合法范围，也可能是负数（例如 `-1`）；返回值与构造时的 `int` 参数数值相等。如果要以十六进制查看，可以用 `Integer.toHexString(e.getCodePoint())`，或直接读取 `getMessage()` 里已经格式化好的文本。

## 示例

**读取直接构造时传入的码点**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#getCodePoint-basic -->
```java
IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
System.out.println("getCodePoint() = " + e.getCodePoint());
// => getCodePoint() = 1114112
System.out.println("十六进制 = 0x" + Integer.toHexString(e.getCodePoint()));
// => 十六进制 = 0x110000
System.out.println("与构造参数相等: " + (e.getCodePoint() == 0x110000));
// => 与构造参数相等: true
```
<!-- /doctest -->

**从 Formatter 抛出的异常中读取码点**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#getCodePoint-from-formatter -->
```java
try {
    String.format("%c", -5);
} catch (IllegalFormatCodePointException e) {
    System.out.println("来自 %c 转换的非法码点: " + e.getCodePoint());
// => 来自 %c 转换的非法码点: -5
}
try {
    String.format("%c", (byte) -1);
} catch (IllegalFormatCodePointException e) {
    System.out.println("byte 参数 -1 也被视为非法码点: " + e.getCodePoint());
// => byte 参数 -1 也被视为非法码点: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IllegalFormatCodePointException#getCodePoint}}

## 参见

- {{Jref java.util.IllegalFormatCodePointException#getMessage}}：码点的十六进制消息文本
- {{Jref java.util.IllegalFormatCodePointException#IllegalFormatCodePointException}}：构造器
- [`IllegalFormatCodePointException`](../index.md)：这个类型的全部成员
