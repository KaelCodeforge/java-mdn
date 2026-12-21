---
title: getNumericValue()
compat: java.lang.Character#getNumericValue
---

# getNumericValue()

```java
public static int getNumericValue(char character)
public static int getNumericValue(int codePoint)
```

## 描述

`Character` 的 **`getNumericValue`** 方法返回指定 Unicode 字符所表示的 `int` 值（`char` 重载接受要转换的字符，`int` 重载接受要转换的字符，即 Unicode 码点）：数字字符返回对应数字，罗马数字等有数值的字符也返回其数值，拉丁字母 `A` 到 `Z`（含大小写与全角形式）按约定返回 10 到 35；没有数值返回 `-1`，数值不是非负整数（如分数）返回 `-2`。

例如，字符 `'\u216C'`（罗马数字五十）会返回值为 `50` 的 `int`。字母 A-Z 的大写（`'\u0041'` 到 `'\u005A'`）、小写（`'\u0061'` 到 `'\u007A'`）和全角变体（`'\uFF21'` 到 `'\uFF3A'` 以及 `'\uFF41'` 到 `'\uFF5A'`）具有 10 到 35 的数值；这是独立于 Unicode 规范的约定，Unicode 规范并未给这些 `char` 值分配数值。

注意 `char` 重载不能处理增补字符，要支持所有 Unicode 字符（包括增补字符）请用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的 <code>char</code>。</dd>
<dt><code>codePoint</code></dt>
<dd>要转换的字符（Unicode 码点），可以表示增补字符。</dd>
</dl>

## 返回值

返回 `int`，即该字符代表的数值，取值规则：

- 字符有可表示为非负整数的数值时，返回该数值。例如 `'7'` 返回 `7`，罗马数字五十 `'\u216C'` 返回 `50`。
- 大写 `A` 到 `Z`、小写 `a` 到 `z` 以及全角变体（`\uFF21` 到 `\uFF3A`、`\uFF41` 到 `\uFF5A`）的数值为 `10` 到 `35`；这是 Java 的约定，Unicode 规范本身并未给这些字母分配数值。
- 字符没有数值时返回 `-1`。
- 字符有数值但不能表示为非负整数（例如 `'\u00BD'` 这样的分数）时返回 `-2`。

返回值是基本类型，不涉及返回原对象。方法不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getNumericValue-basic -->
```java
System.out.println("getNumericValue('7')       -> " + Character.getNumericValue('7'));
// => getNumericValue('7')       -> 7
System.out.println("getNumericValue('A')       -> " + Character.getNumericValue('A'));
// => getNumericValue('A')       -> 10
System.out.println("getNumericValue('z')       -> " + Character.getNumericValue('z'));
// => getNumericValue('z')       -> 35
System.out.println("getNumericValue('\\u216C')  -> " + Character.getNumericValue('\u216C'));
// => getNumericValue('\u216C')  -> 50
System.out.println("getNumericValue('\\u00BD')  -> " + Character.getNumericValue('\u00BD'));
// => getNumericValue('\u00BD')  -> -2
System.out.println("getNumericValue('!')       -> " + Character.getNumericValue('!'));
// => getNumericValue('!')       -> -1
System.out.println("getNumericValue(0x1D7CE)   -> " + Character.getNumericValue(0x1D7CE));
// => getNumericValue(0x1D7CE)   -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#getNumericValue-char, java.lang.Character#getNumericValue-int}}

## 参见

- {{Jref java.lang.Character#digit}} —— 按进制取字符的数字值
- {{Jref java.lang.Character#forDigit}} —— 数值转字符
- {{Jref java.lang.Character#isDigit}} —— 判断是否为十进制数字
- [`Character`](../index.md) —— 这个类型的全部成员
