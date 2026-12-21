---
title: toString()
compat: java.lang.Integer#toString
---

# toString()

```java
public String toString()
public static String toString(int value)
public static String toString(int value, int radix)
```

## 描述

三个重载：实例版 `toString()` 转十进制、静态版 `toString(int)` 同样转十进制、带进制版 `toString(int, radix)` 转 2 ~ 36 进制。

- `toString()`：返回表示此 `Integer` 值的 `String` 对象。值被转换为有符号十进制表示并以字符串返回，效果与把该整数值作为参数传给 `toString(int)` 完全相同。
- `toString(int value)`：返回表示指定整数的 `String` 对象。参数被转换为有符号十进制表示并以字符串返回，效果与把该参数和进制 `10` 作为参数传给 `toString(int, int)` 完全相同。
- `toString(int value, int radix)`：返回第一个参数在第二个参数所指定进制下的字符串表示。
  - 如果 `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX`，则改用进制 `10`。
  - 如果第一个参数为负，结果第一个字符是 ASCII 减号 `'-'`（`'\u002D'`）；如果第一个参数非负，结果中不出现符号字符。
  - 结果的其余字符表示第一个参数的绝对值。如果绝对值为零，由单个零字符 `'0'`（`'\u0030'`）表示；否则表示绝对值的第一个字符不会是零字符。
  - 使用的数字字符依次为 `0123456789abcdefghijklmnopqrstuvwxyz`（即 `'\u0030'` 到 `'\u0039'` 以及 `'\u0061'` 到 `'\u007A'`）。若 `radix` 为 N，则按上述顺序取前 N 个字符作为 N 进制数字。因此十六进制（进制 16）的数字是 `0123456789abcdef`。如果希望使用大写字母，可以对结果调用 `String.toUpperCase()`，例如 `Integer.toString(n, 16).toUpperCase()`。

**进制版带负号，`toXxxString` 一族不带**——这是两族方法最实质的区别。此外，`radix` 越界时不会抛异常，而是静默退回十进制。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为字符串的整数。</dd>
<dt><code>radix</code></dt>
<dd>字符串表示中使用的进制。</dd>
</dl>

## 返回值

三个重载都返回 `String`：

- `toString()` 与 `toString(int value)`：返回该 `int` 值在 base 10（十进制）下的字符串表示，负数带负号。
- `toString(int value, int radix)`：返回该 `int` 值在指定进制下的字符串表示，同样带负号。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring -->
```java
Integer z = Integer.valueOf(42);
System.out.println(z.toString());
// => 42
System.out.println("拼字符串时自动调用：" + ("值=" + z));
// => 拼字符串时自动调用：值=42
```
<!-- /doctest -->

`toString(int)` 与实例版结果一致，通常直接用静态版（不必装箱）：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-int -->
```java
System.out.println(Integer.toString(255));
// => 255
System.out.println(Integer.toString(-255));
// => -255
```
<!-- /doctest -->

**带进制的版本**：负数带负号，这是它和 [toHexString()](../toHexString/) 一族的本质差异。**radix 越界不出异常，静默退回十进制**——这是 javadoc 明文写的行为，写错了不会有任何提示：

<!-- doctest java/lang/Integer/IntegerBasics.java#tostring-radix -->
```java
System.out.println("255 的十六进制：" + Integer.toString(255, 16));
// => 255 的十六进制：ff
System.out.println("-255 的十六进制带负号：" + Integer.toString(-255, 16));
// => -255 的十六进制带负号：-ff
System.out.println("5 的二进制：" + Integer.toString(5, 2));
// => 5 的二进制：101
System.out.println("进制越界不出异常，退回十进制：" + Integer.toString(5, 37));
// => 进制越界不出异常，退回十进制：5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toString, java.lang.Integer#toString-int, java.lang.Integer#toString-int-int}}
