---
title: decode()
compat: java.lang.Long#decode
---

# decode()

```java
public static Long decode(String numberString)
```

## 描述

把字符串**解码**成 `Long` 对象。与 `parseLong` 只认十进制不同，`decode` 按前缀自动识别进制：十进制、`0x` / `0X` / `#` 开头的十六进制、`0` 开头的八进制，还可以带正负号。

## 参数

<dl class="api-list">
<dt><code>numberString</code></dt>
<dd>要解码的字符串，可接受的形式有：<code>Sign DecimalNumeral</code>、<code>Sign 0x HexDigits</code>、<code>Sign 0X HexDigits</code>、<code>Sign # HexDigits</code>、<code>Sign 0 OctalDigits</code>，其中 <code>Sign</code> 是可选的一个 <code>-</code> 或 <code>+</code>。数字之间不允许下划线，字符串中不允许任何空白字符。</dd>
</dl>

## 返回值

返回一个 `Long` 对象，保存 `numberString` 所表示的 `long` 值。去掉可选的符号和进制前缀后，剩余字符按 `Long.parseLong` 用对应进制（10、16 或 8）解析；如果首字符是负号，结果取负。`"-9223372036854775808"` 能正确解码为 `Long.MIN_VALUE`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `numberString` 为空、含空格或下划线、前缀后没有数字、符号位置不对（如出现在进制前缀之后）、数值超出 `long` 范围 | `NumberFormatException` |

## 示例

**各种进制的正常解码**

<!-- doctest java/lang/Long/LongJob24.java#decode-basic -->
```java
System.out.println("decode(\"123\") = " + Long.decode("123"));
// => decode("123") = 123
System.out.println("decode(\"0x1F\") = " + Long.decode("0x1F"));
// => decode("0x1F") = 31
System.out.println("decode(\"#1F\") = " + Long.decode("#1F"));
// => decode("#1F") = 31
System.out.println("decode(\"017\") = " + Long.decode("017"));
// => decode("017") = 15
System.out.println("decode(\"-0x10\") = " + Long.decode("-0x10"));
// => decode("-0x10") = -16
System.out.println("decode(\"+123\") = " + Long.decode("+123"));
// => decode("+123") = 123
System.out.println("decode(\"-9223372036854775808\") = " + Long.decode("-9223372036854775808"));
// => decode("-9223372036854775808") = -9223372036854775808
```
<!-- /doctest -->

**非法格式抛 NumberFormatException**

<!-- doctest java/lang/Long/LongJob24.java#decode-invalid -->
```java
try {
    Long.decode("");
} catch (NumberFormatException ex) {
    System.out.println("decode(\"\") -> " + ex.getClass().getName());
// => decode("") -> java.lang.NumberFormatException
}
try {
    Long.decode(" 1");
} catch (NumberFormatException ex) {
    System.out.println("decode(\" 1\")（含空格）-> " + ex.getClass().getName());
// => decode(" 1")（含空格）-> java.lang.NumberFormatException
}
try {
    Long.decode("1_0");
} catch (NumberFormatException ex) {
    System.out.println("decode(\"1_0\")（不支持下划线）-> " + ex.getClass().getName());
// => decode("1_0")（不支持下划线）-> java.lang.NumberFormatException
}
try {
    Long.decode("9223372036854775808");
} catch (NumberFormatException ex) {
    System.out.println("decode(\"9223372036854775808\")（超出上限）-> " + ex.getClass().getName());
// => decode("9223372036854775808")（超出上限）-> java.lang.NumberFormatException
}
try {
    Long.decode("1-0");
} catch (NumberFormatException ex) {
    System.out.println("decode(\"1-0\")（符号位置不对）-> " + ex.getClass().getName());
// => decode("1-0")（符号位置不对）-> java.lang.NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#decode}}

## 参见

- {{Jref java.lang.Long#parseLong-String}}：只按十进制解析
- {{Jref java.lang.Long#parseLong-String-int}}：指定进制解析
- {{Jref java.lang.Long#valueOf-String}}：十进制字符串转 `Long`
- {{Jref java.lang.Long#getLong-String}}：系统属性也按 `decode` 的规则解释
- [`Long`](../index.md)：这个类型的全部成员
