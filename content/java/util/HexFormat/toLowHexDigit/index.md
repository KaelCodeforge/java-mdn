---
title: toLowHexDigit()
compat: java.util.HexFormat#toLowHexDigit
generated: true
---

# toLowHexDigit()

```java
public char toLowHexDigit(int value)
```

## 描述

返回数值低 8 位中低 4 位对应的十六进制字符

`HexFormat` 的 `toLowHexDigit` 是实例方法，接收 1 个参数，返回 `char`。

> 规范原文：Returns the hexadecimal character for the low 4 bits of the value considering it to be a byte. If the parameter #isUpperCase() is true the character returned for values 10-15 is uppercase "A-F", otherwise the character returned is lowercase "a-f". The values in the range 0-9 are returned as "0-9"

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a value, only the low 4 bits 0-3 of the value are used</dd>
</dl>

## 返回值

the hexadecimal character for the low 4 bits 0-3 of the value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#toLowHexDigit}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员