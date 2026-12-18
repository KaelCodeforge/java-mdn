---
title: getType()
compat: java.lang.Character#getType
---

# getType()

```java
public static int getType(char character)
public static int getType(int codePoint)
```

## 描述

`Character` 的 **`getType`** 方法返回一个 `int`，表示字符的 Unicode 通用类别（general category），取值是 `Character` 上的一批类别常量（如 `UPPERCASE_LETTER`、`DECIMAL_DIGIT_NUMBER`、`UNASSIGNED`）。

`char` 重载不能处理增补字符，对增补字符（如 `U+1F600`）请用 `int` 重载；代理项代码单元本身的类别是 `SURROGATE`。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要检测的 <code>char</code>。</dd>
<dt><code>codePoint</code></dt>
<dd>要检测的字符（Unicode 码点），可以表示增补字符。</dd>
</dl>

## 返回值

返回 `int`，字符的通用类别常量，例如：

| 字符 | 返回的常量 |
|---|---|
| `'A'` | `UPPERCASE_LETTER` |
| `'a'` | `LOWERCASE_LETTER` |
| `'7'` | `DECIMAL_DIGIT_NUMBER` |
| `'中'` | `OTHER_LETTER` |
| `' '` | `SPACE_SEPARATOR` |
| 未分配码点（如 `U+0378`） | `UNASSIGNED` |

返回值是基本类型，不涉及返回原对象。方法不抛异常。

## 示例

**常见字符的通用类别**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getType-basic -->
```java
System.out.println("getType('A') == UPPERCASE_LETTER -> "
        + (Character.getType('A') == Character.UPPERCASE_LETTER));
// => getType('A') == UPPERCASE_LETTER -> true
System.out.println("getType('a') == LOWERCASE_LETTER -> "
        + (Character.getType('a') == Character.LOWERCASE_LETTER));
// => getType('a') == LOWERCASE_LETTER -> true
System.out.println("getType('7') == DECIMAL_DIGIT_NUMBER -> "
        + (Character.getType('7') == Character.DECIMAL_DIGIT_NUMBER));
// => getType('7') == DECIMAL_DIGIT_NUMBER -> true
System.out.println("getType('中') == OTHER_LETTER -> "
        + (Character.getType('中') == Character.OTHER_LETTER));
// => getType('中') == OTHER_LETTER -> true
System.out.println("getType(' ') == SPACE_SEPARATOR -> "
        + (Character.getType(' ') == Character.SPACE_SEPARATOR));
// => getType(' ') == SPACE_SEPARATOR -> true
System.out.println("getType('\\u0378') == UNASSIGNED -> "
        + (Character.getType('\u0378') == Character.UNASSIGNED));
// => getType('\u0378') == UNASSIGNED -> true
```
<!-- /doctest -->

**增补字符与代理项**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getType-supplementary -->
```java
System.out.println("getType(0x1F600) == OTHER_SYMBOL -> "
        + (Character.getType(0x1F600) == Character.OTHER_SYMBOL));
// => getType(0x1F600) == OTHER_SYMBOL -> true
System.out.println("getType('\\uD83D') == SURROGATE -> "
        + (Character.getType('\uD83D') == Character.SURROGATE));
// => getType('\uD83D') == SURROGATE -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#getType-char, java.lang.Character#getType-int}}

## 参见

- {{Jref java.lang.Character#UNASSIGNED}} —— 未分配码点的类别常量
- {{Jref java.lang.Character#UPPERCASE_LETTER}} —— 大写字母的类别常量
- {{Jref java.lang.Character#isAlphabetic}} —— 基于通用类别的字母判断
- [`Character`](../index.md) —— 这个类型的全部成员
