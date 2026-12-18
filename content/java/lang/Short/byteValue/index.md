---
title: byteValue()
compat: java.lang.Short#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

`Short` 的实例方法 **`byteValue()`** 把当前对象的值经窄化基本类型转换后作为 `byte` 返回，只保留低 8 位。

## 返回值

返回 `byte`。转换是窄化转换，超出 `byte` 范围（`-128 ~ 127`）的值只保留低 8 位，高位被截断：例如 `300` 变成 `44`，`128` 变成 `-128`，`32767`（`0x7FFF`）变成 `-1`。这个结果不会抛异常，也不会四舍五入。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#byteValue-basic -->
```java
System.out.println("300 的 byteValue = " + Short.valueOf((short) 300).byteValue());
// => 300 的 byteValue = 44
System.out.println("128 的 byteValue = " + Short.valueOf((short) 128).byteValue());
// => 128 的 byteValue = -128
System.out.println("-1 的 byteValue = " + Short.valueOf((short) -1).byteValue());
// => -1 的 byteValue = -1
System.out.println("0x1234 的低字节（十六进制） = 0x"
        + Integer.toHexString(Short.valueOf((short) 0x1234).byteValue() & 0xFF));
// => 0x1234 的低字节（十六进制） = 0x34
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#byteValue}}

## 参见

- {{Jref java.lang.Short#shortValue}} —— 无损取回原始 `short`
- {{Jref java.lang.Byte#byteValue}} —— `byte` 包装类对应的窄化取值方法
- [`Short`](../index.md) —— 这个类型的全部成员
