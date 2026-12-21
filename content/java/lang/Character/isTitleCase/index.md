---
title: isTitleCase()
compat: java.lang.Character#isTitleCase
---

# isTitleCase()

```java
public static boolean isTitleCase(char character)
public static boolean isTitleCase(int codePoint)
```

## 描述

判断指定字符是否是标题格式字符（titlecase character）。一个字符是标题格式字符，当且仅当 `Character.getType` 返回的一般类别是 `TITLECASE_LETTER`。有些字符看起来像一对拉丁字母，例如有大写形式“LJ”和小写形式“lj”，还有第三种形如“Lj”的书写形式，适合用于书名这类“首字母大写”的排版；`isTitleCase` 判断的正是这第三种形式。

官方列出的部分会返回 `true` 的 Unicode 字符：

- `LATIN CAPITAL LETTER D WITH SMALL LETTER Z WITH CARON`
- `LATIN CAPITAL LETTER L WITH SMALL LETTER J`
- `LATIN CAPITAL LETTER N WITH SMALL LETTER J`
- `LATIN CAPITAL LETTER D WITH SMALL LETTER Z`

还有许多其他 Unicode 字符同样是标题格式字符。

**注意：** `char` 重载无法处理增补字符（supplementary characters）。要覆盖全部 Unicode 字符（包括增补字符），请使用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是标题格式字符时返回 `true`，否则返回 `false`。例如 `LATIN CAPITAL LETTER D WITH SMALL LETTER Z WITH CARON`（`0x01C5`）返回 `true`，而它的大写形式 `0x01C4`、小写形式 `0x01C6` 以及普通字母 `'A'`、`'a'` 都返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isTitleCase-basic -->
```java
System.out.println("isTitleCase('A')     -> " + Character.isTitleCase('A'));
// => isTitleCase('A')     -> false
System.out.println("isTitleCase('a')     -> " + Character.isTitleCase('a'));
// => isTitleCase('a')     -> false
System.out.println("isTitleCase(0x01C5)  -> " + Character.isTitleCase(0x01C5));
// => isTitleCase(0x01C5)  -> true
System.out.println("isTitleCase((char)0x01C5) -> " + Character.isTitleCase((char) 0x01C5));
// => isTitleCase((char)0x01C5) -> true
System.out.println("isTitleCase(0x01C4)  -> " + Character.isTitleCase(0x01C4));
// => isTitleCase(0x01C4)  -> false
System.out.println("isTitleCase(0x01C6)  -> " + Character.isTitleCase(0x01C6));
// => isTitleCase(0x01C6)  -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isTitleCase-char, java.lang.Character#isTitleCase-int}}

## 参见

- {{Jref java.lang.Character#isLowerCase-char}} —— 判断小写字符
- {{Jref java.lang.Character#isUpperCase-char}} —— 判断大写字符
- {{Jref java.lang.Character#toTitleCase-char}} —— 转换成标题格式字符
- {{Jref java.lang.Character#getType-char}} —— 查看字符的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
