---
title: toUpperCase()
compat: java.lang.Character#toUpperCase
---

# toUpperCase()

```java
public static char toUpperCase(char character)
public static int toUpperCase(int codePoint)
```

## 描述

`Character` 的 **`toUpperCase`** 用 UnicodeData 文件中的大小写映射信息，把字符转成大写；没有大写映射时原样返回。

注意 `isUpperCase(toUpperCase(ch))` 对某些字符范围（尤其是符号或表意文字）并不总是返回 `true`。一般情况下做字符大写转换推荐用 `String.toUpperCase()`：`String` 的大小写方法能按区域设置映射、做上下文相关映射以及一对多映射，而 `Character` 做不到。`char` 重载无法处理增补字符，需要时请用 `int` 重载。本方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的字符（<code>char</code>）。</dd>
<dt><code>codePoint</code></dt>
<dd>要转换的字符（Unicode 码点）。</dd>
</dl>

## 返回值

有大写等价形式时返回对应的大写字符（`char` 重载返回 `char`，`int` 重载返回 `int`），否则返回字符本身。

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#toUpperCase-basic -->
```java
System.out.println("toUpperCase('a') -> " + Character.toUpperCase('a'));
// => toUpperCase('a') -> A
System.out.println("toUpperCase('A') -> " + Character.toUpperCase('A'));
// => toUpperCase('A') -> A
System.out.println("toUpperCase('中') -> " + Character.toUpperCase('中'));
// => toUpperCase('中') -> 中
System.out.println("toUpperCase('1') -> " + Character.toUpperCase('1'));
// => toUpperCase('1') -> 1
System.out.println("toUpperCase('é') -> " + Character.toUpperCase('\u00E9')
        + "（U+" + Integer.toHexString(Character.toUpperCase('\u00E9')).toUpperCase() + "）");
// => toUpperCase('é') -> É（U+C9）
System.out.println("toUpperCase(0x03B1) -> " + (char) Character.toUpperCase(0x03B1) + "（希腊字母 α 的大写）");
// => toUpperCase(0x03B1) -> Α（希腊字母 α 的大写）
System.out.println("toUpperCase(0x1F600) -> " + Character.toUpperCase(0x1F600) + "（无映射，原样返回）");
// => toUpperCase(0x1F600) -> 128512（无映射，原样返回）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#toUpperCase-char, java.lang.Character#toUpperCase-int}}

## 参见

- {{Jref java.lang.Character#isUpperCase}} —— 判断大写
- {{Jref java.lang.Character#toLowerCase}} —— 转成小写
- {{Jref java.lang.Character#toTitleCase}} —— 转成标题格
- {{Jref java.lang.String#toUpperCase}} —— 推荐用于整段字符串的大写转换
- [`Character`](../index.md) —— 这个类型的全部成员
