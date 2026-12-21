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

- `parseInt(String string)`：把字符串参数解析为有符号**十进制**整数。字符串中的字符必须全是十进制数字，只有第一个字符可以是 ASCII 减号 `'-'`（`'\u002D'`）表示负值，或 ASCII 加号 `'+'`（`'\u002B'`）表示正值。返回得到的整数值，效果与把该字符串和进制 `10` 一起传给 `parseInt(String, int)` 完全相同。
- `parseInt(String string, int radix)`：按第二个参数指定的进制把字符串参数解析为有符号整数。字符串中的字符必须全是指定进制的数字（以 `Character.digit(char, int)` 是否返回非负值为准），只有第一个字符可以是 ASCII 减号 `'-'`（`'\u002D'`）或 ASCII 加号 `'+'`（`'\u002B'`）表示正负值。返回得到的整数值。

**所有非法输入一律 `NumberFormatException`**（运行时异常，不必显式捕获声明）：首尾空白、非法字符、超出 `int` 范围。要「宽松解析」先自己 `trim`。

官方给出的 `parseInt(String, int)` 示例：

| 调用 | 结果 |
|---|---|
| `parseInt("0", 10)` | `0` |
| `parseInt("473", 10)` | `473` |
| `parseInt("+42", 10)` | `42` |
| `parseInt("-0", 10)` | `0` |
| `parseInt("-FF", 16)` | `-255` |
| `parseInt("1100110", 2)` | `102` |
| `parseInt("2147483647", 10)` | `2147483647` |
| `parseInt("-2147483648", 10)` | `-2147483648` |
| `parseInt("2147483648", 10)` | 抛出 `NumberFormatException` |
| `parseInt("99", 8)` | 抛出 `NumberFormatException` |
| `parseInt("Kona", 10)` | 抛出 `NumberFormatException` |
| `parseInt("Kona", 27)` | `411787` |

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd><code>parseInt(String)</code>：包含要解析的 <code>int</code> 表示的字符串；<code>parseInt(String, int)</code>：包含要解析的整数表示的字符串。不能为 <code>null</code>，也不能是空串；不允许首尾空白。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，必须在 <code>Character.MIN_RADIX</code>（2）到 <code>Character.MAX_RADIX</code>（36）之间。</dd>
</dl>

## 返回值

返回解析出的 `int`：

- `parseInt(String string)`：返回参数所表示的十进制整数值。
- `parseInt(String string, int radix)`：返回字符串参数在指定进制下所表示的整数值。

两个重载都返回原始类型 `int`，不返回 `Integer` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串为 `null` 或长度为 0（`parseInt(String, int)`） | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX`（`parseInt(String, int)`） | `NumberFormatException` |
| 字符串中有字符不是指定进制的数字；首字符可以是 `'-'` 或 `'+'`，但前提是字符串长度大于 1（`parseInt(String, int)`） | `NumberFormatException` |
| 字符串表示的值不是 `int` 类型的值（超出 `int` 范围） | `NumberFormatException` |
| 字符串不包含可解析的整数（`parseInt(String)`） | `NumberFormatException` |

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
