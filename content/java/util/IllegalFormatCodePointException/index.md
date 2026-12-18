---
title: IllegalFormatCodePointException
compat: java.util.IllegalFormatCodePointException
---

# IllegalFormatCodePointException

**`IllegalFormatCodePointException`** 是把无效的 Unicode 码点传给 `Formatter` 时抛出的非受检异常。

## 描述

当传给 `Formatter` 的字符带有一个无效的 Unicode 码点（按 `Character.isValidCodePoint` 判定）时，抛出这个非受检（unchecked）异常。合法的码点必须在 `0` 到 `0x10FFFF`（即 `Character.MIN_CODE_POINT` 到 `Character.MAX_CODE_POINT`）之间；负数或大于 `0x10FFFF` 的值都是非法的。注意 `Character.isValidCodePoint` 只检查数值范围，不排除代理码位（例如 `0xD800` 也在这个范围内）。

```java
public class IllegalFormatCodePointException extends java.util.IllegalFormatException
```

它继承自 `IllegalFormatException`，后者又继承 `IllegalArgumentException`（最终继承 `RuntimeException`），属于非受检异常，不需要强制捕获或声明。典型触发点是 `Formatter` 的 `%c` 字符转换：当参数是 `Byte`、`Short` 或 `Integer` 且值不在合法码点范围内时，`Formatter` 就用该值构造并抛出本异常。例如 `String.format("%c", 0x110000)` 或 `String.format("%c", -1)` 都会抛出它。

**异常的构造与读取。** 异常持有一个非法码点整数：构造器接收它并原样保存，{{Jref java.util.IllegalFormatCodePointException#getCodePoint}} 返回这个值，{{Jref java.util.IllegalFormatCodePointException#getMessage}} 则返回形如 `Code point = 0x110000` 的十六进制说明。

**null 参数。** 除非另有说明，向本类的任何方法或构造器传入 `null` 参数都会导致抛出 `NullPointerException`。本类的构造器只接收 `int`，其他方法都不接收参数。

### 成员职责

- 构造：`IllegalFormatCodePointException(...)` 保存非法码点，构造器不校验范围。
- 读取码点：{{Jref java.util.IllegalFormatCodePointException#getCodePoint}} 返回保存的非法码点值。
- 异常消息：{{Jref java.util.IllegalFormatCodePointException#getMessage}} 返回 `Code point = 0x...` 格式的说明。

## 示例

**合法的 %c 与非法码点触发的异常**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#IllegalFormatCodePointException-class-overview -->
```java
System.out.println("合法码点 0x41: " + String.format("%c", 0x41));
// => 合法码点 0x41: A
try {
    String.format("%c", 0x110000);
} catch (IllegalFormatCodePointException e) {
    System.out.println("异常类型: " + e.getClass().getName());
// => 异常类型: java.util.IllegalFormatCodePointException
    System.out.println("getCodePoint() = " + e.getCodePoint());
// => getCodePoint() = 1114112
    System.out.println("getMessage() = " + e.getMessage());
// => getMessage() = Code point = 0x110000
    System.out.println("是 IllegalFormatException: " + (e instanceof IllegalFormatException));
// => 是 IllegalFormatException: true
    System.out.println("是 IllegalArgumentException: " + (e instanceof IllegalArgumentException));
// => 是 IllegalArgumentException: true
}
try {
    String.format("%c", -1);
} catch (IllegalFormatCodePointException e) {
    System.out.println("负数码点 -> getCodePoint() = " + e.getCodePoint() + "，消息 " + e.getMessage());
// => 负数码点 -> getCodePoint() = -1，消息 Code point = 0xffffffff
}
```
<!-- /doctest -->

{{Members java.util.IllegalFormatCodePointException}}

## 版本兼容性

{{Compat java.util.IllegalFormatCodePointException}}

{{MemberCompat java.util.IllegalFormatCodePointException}}

## 参见

- {{Jref java.util.IllegalFormatCodePointException#IllegalFormatCodePointException}}：构造器
- {{Jref java.util.IllegalFormatCodePointException#getCodePoint}}：读取非法码点
- {{Jref java.util.IllegalFormatCodePointException#getMessage}}：异常消息的十六进制格式
- [`Formatter`](../Formatter/index.md)：抛出本异常的格式化器
- [`IllegalFormatException`](../IllegalFormatException/index.md)：本异常的父类
- [`java.util`](../index.md)：本包全部类型
