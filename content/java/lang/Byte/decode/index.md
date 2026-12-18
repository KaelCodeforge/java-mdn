---
title: decode()
compat: java.lang.Byte#decode
---

# decode()

```java
public static Byte decode(String numberString)
```

## 描述

`Byte` 的静态方法 **`decode(String)`** 把字符串解码成 `Byte` 对象，自动识别十进制、十六进制（`0x`、`0X`、`#` 前缀）和八进制（前导 `0`）写法。

## 参数

<dl class="api-list">
<dt><code>numberString</code></dt>
<dd>要解码的字符串。可带一个 <code>+</code> 或 <code>-</code> 号，后接十进制数、<code>0x</code>/<code>0X</code>/<code>#</code> 开头的十六进制数，或 <code>0</code> 开头的八进制数。</dd>
</dl>

## 返回值

返回 `Byte` 对象（来自 `valueOf` 的缓存实例），保存解码得到的 `byte` 值。前缀之后的数字按对应进制解析（十进制 10、十六进制 16、八进制 8）；数字部分必须表示一个非负值，如果整个字符串以 `-` 开头则结果取负。字符串中不允许出现空白字符，数字之间也不接受下划线。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串无法按上述语法解析（如非法字符、空串、含空白或下划线、进制前缀后没有数字） | `NumberFormatException` |
| 解析出的数值超出 `byte` 范围（例如 `"128"` 或 `"0x80"`） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#decode-basic -->
```java
System.out.println("decode(\"123\") = " + Byte.decode("123"));
// => decode("123") = 123
System.out.println("decode(\"0x1F\") = " + Byte.decode("0x1F"));
// => decode("0x1F") = 31
System.out.println("decode(\"#1F\") = " + Byte.decode("#1F"));
// => decode("#1F") = 31
System.out.println("decode(\"010\")（八进制） = " + Byte.decode("010"));
// => decode("010")（八进制） = 8
System.out.println("decode(\"-0x10\") = " + Byte.decode("-0x10"));
// => decode("-0x10") = -16
System.out.println("decode(\"-128\") = " + Byte.decode("-128"));
// => decode("-128") = -128
try {
    Byte.decode("128");
} catch (NumberFormatException e) {
    System.out.println("decode(\"128\") -> " + e.getClass().getSimpleName());
// => decode("128") -> NumberFormatException
    System.out.println("消息: " + e.getMessage());
// => 消息: Value 128 out of range from input 128
}
try {
    Byte.decode("1_0");
} catch (NumberFormatException e) {
    System.out.println("decode(\"1_0\") -> " + e.getClass().getSimpleName());
// => decode("1_0") -> NumberFormatException
}
try {
    Byte.decode(" 12");
} catch (NumberFormatException e) {
    System.out.println("decode(\" 12\") -> " + e.getClass().getSimpleName());
// => decode(" 12") -> NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#decode}}

## 参见

- {{Jref java.lang.Byte#parseByte-String}} —— 按指定进制解析为原始 `byte`
- {{Jref java.lang.Byte#valueOf-String}} —— 只支持十进制的字符串装箱
- {{Jref java.lang.Byte#toString}} —— 转回十进制字符串
- [`Byte`](../index.md) —— 这个类型的全部成员
