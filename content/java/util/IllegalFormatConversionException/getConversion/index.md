---
title: getConversion()
compat: java.util.IllegalFormatConversionException#getConversion
---

# getConversion()

```java
public char getConversion()
```

## 描述

返回不适用于该参数类型的格式转换符。

返回值是构造异常时传入的转换符字符，即格式说明符里 `%` 之后的转换字符，例如 `'d'`、`'f'`、`'c'`。对于 `String.format("%d", "abc")` 抛出的异常，它返回 `'d'`。

## 返回值

返回 `char`（基本类型，不是 `String`）；该字符就是构造时给定的转换符，不存在 `null`，也不涉及返回原对象身份的问题。

## 示例

<!-- doctest java/util/IllegalFormatConversionException/IllegalFormatConversionBasics.java#getConversion -->
```java
System.out.println("new('d', String.class).getConversion(): " + new IllegalFormatConversionException('d', String.class).getConversion());
// => new('d', String.class).getConversion(): d
System.out.println("new('c', Integer.class).getConversion(): " + new IllegalFormatConversionException('c', Integer.class).getConversion());
// => new('c', Integer.class).getConversion(): c
try {
    String.format("%d", "abc");
} catch (IllegalFormatConversionException ex) {
    System.out.println("真实异常的 getConversion(): " + ex.getConversion());
// => 真实异常的 getConversion(): d
}
```
<!-- /doctest -->

直接构造时原样返回传入的转换符；真实异常中，`%d` 配字符串得到的是 `d`。

## 版本兼容性

{{Compat java.util.IllegalFormatConversionException#getConversion}}

## 参见

- {{Jref java.util.IllegalFormatConversionException#getArgumentClass}} —— 与该转换符不匹配的参数类型
- {{Jref java.util.IllegalFormatConversionException#getMessage}} —— 转换符在诊断消息中的位置
- [`IllegalFormatConversionException`](../index.md) —— 这个类型的全部成员
