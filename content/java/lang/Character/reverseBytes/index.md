---
title: reverseBytes()
compat: java.lang.Character#reverseBytes
---

# reverseBytes()

```java
public static char reverseBytes(char character)
```

## 描述

`Character` 的 **`reverseBytes`** 返回把指定 `char` 的两个字节顺序颠倒（等价于交换高低字节）后的值。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要颠倒字节顺序的 <code>char</code>。</dd>
</dl>

## 返回值

返回 `char`：把参数的高 8 位与低 8 位互换的结果。再调用一次 `reverseBytes` 会还原成原值。不抛异常。

## 示例

## 版本兼容性

{{Compat java.lang.Character#reverseBytes}}

## 参见

- {{Jref java.lang.Character#toChars}} —— 字符与 UTF-16 表示之间的转换
- [`Character`](../index.md) —— 这个类型的全部成员

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#reverseBytes-basic -->
```java
char a = 'A';
System.out.println("reverseBytes('A') -> (int) " + (int) Character.reverseBytes(a)
        + "，U+" + Integer.toHexString(Character.reverseBytes(a)).toUpperCase());
// => reverseBytes('A') -> (int) 16640，U+4100
char b = Character.reverseBytes('\u1234');
System.out.println("reverseBytes('\\u1234') -> U+" + Integer.toHexString(b).toUpperCase());
// => reverseBytes('\u1234') -> U+3412
System.out.println("reverseBytes(reverseBytes('\\u1234')) == '\\u1234' -> "
        + (Character.reverseBytes(b) == '\u1234'));
// => reverseBytes(reverseBytes('\u1234')) == '\u1234' -> true
System.out.println("reverseBytes('\\u00FF') -> U+"
        + Integer.toHexString(Character.reverseBytes('\u00FF')).toUpperCase());
// => reverseBytes('\u00FF') -> U+FF00
```
<!-- /doctest -->
