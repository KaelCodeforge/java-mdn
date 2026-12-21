---
title: getMessage()
compat: java.util.IllegalFormatCodePointException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回这个 throwable 的详细消息字符串（按 `Throwable.getMessage()` 的一般约定，它可能为 `null`；但 `IllegalFormatCodePointException` 重写了该方法，对本类实例总是返回非 `null` 的消息）：把保存的非法码点格式化为 `Code point = 0x...` 的说明文本。

该方法重写了 `Throwable.getMessage()`，返回 `String.format("Code point = %#x", c)` 的结果，其中 `c` 是创建异常时保存的非法码点。`%#x` 表示带 `0x` 前缀的小写十六进制：例如码点 `0x110000` 对应 `Code point = 0x110000`；负数按 32 位补码的十六进制输出，例如 `-1` 对应 `Code point = 0xffffffff`。

## 返回值

返回 `String`，内容固定为 `Code point = ` 加上非法码点的十六进制表示（带 `0x` 前缀，小写）。每次调用返回内容相同的字符串，不会是 `null`；即使构造器传入的码点为负数或超出合法范围，也照样格式化出消息。

## 示例

**不同码点对应的消息**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#getMessage-basic -->
```java
IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
System.out.println(e.getMessage());
// => Code point = 0x110000
IllegalFormatCodePointException negative = new IllegalFormatCodePointException(-1);
System.out.println(negative.getMessage());
// => Code point = 0xffffffff
System.out.println("两次读取内容一致: " + e.getMessage().equals(e.getMessage()));
// => 两次读取内容一致: true
```
<!-- /doctest -->

**Formatter 抛出时打印的消息**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#getMessage-from-formatter -->
```java
try {
    String.format("%c", 0x110000);
} catch (IllegalFormatCodePointException e) {
    System.out.println(e.getMessage());
// => Code point = 0x110000
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IllegalFormatCodePointException#getMessage}}

## 参见

- {{Jref java.util.IllegalFormatCodePointException#getCodePoint}}：读取原始的非法码点数值
- {{Jref java.util.IllegalFormatCodePointException#IllegalFormatCodePointException}}：构造器
- [`IllegalFormatCodePointException`](../index.md)：这个类型的全部成员
