---
title: toTitleCase()
compat: java.lang.Character#toTitleCase
---

# toTitleCase()

```java
public static char toTitleCase(char character)
public static int toTitleCase(int codePoint)
```

## 描述

`Character` 的 **`toTitleCase`** 用 UnicodeData 文件中的大小写映射信息，把字符转成标题格（titlecase）：
- 字符没有显式标题格映射、自身也不是标题格字符时，返回大写映射作为等价的标题格映射；
- 参数本身已是标题格字符时原样返回。

注意 `isTitleCase(toTitleCase(ch))` 对某些字符范围并不总是 `true`。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符请用 `int` 重载。典型场景是标题格字符 `ǅ`（U+01C5）与大小写 `Ǆ`、`ǆ` 三者互不相同。本方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的字符（<code>char</code>）。</dd>
<dt><code>codePoint</code></dt>
<dd>要转换的字符（Unicode 码点）。</dd>
</dl>

## 返回值

有标题格等价形式时返回对应的标题格字符（`char` 重载返回 `char`，`int` 重载返回 `int`），否则返回字符本身。

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#toTitleCase-basic -->
```java
System.out.println("toTitleCase('a') -> " + Character.toTitleCase('a'));
// => toTitleCase('a') -> A
System.out.println("toTitleCase('A') -> " + Character.toTitleCase('A'));
// => toTitleCase('A') -> A
System.out.println("toTitleCase('ǆ') -> " + Character.toTitleCase('\u01C6')
        + "（U+" + Integer.toHexString(Character.toTitleCase('\u01C6')).toUpperCase() + "）");
// => toTitleCase('ǆ') -> ǅ（U+1C5）
System.out.println("toTitleCase('ǅ') -> " + Character.toTitleCase('\u01C5')
        + "（已是标题格，原样返回）");
// => toTitleCase('ǅ') -> ǅ（已是标题格，原样返回）
System.out.println("toTitleCase('1') -> " + Character.toTitleCase('1'));
// => toTitleCase('1') -> 1
System.out.println("toTitleCase(0x01C6) -> U+" + Integer.toHexString(Character.toTitleCase(0x01C6)).toUpperCase());
// => toTitleCase(0x01C6) -> U+1C5
System.out.println("toTitleCase(0x01C5) -> U+" + Integer.toHexString(Character.toTitleCase(0x01C5)).toUpperCase());
// => toTitleCase(0x01C5) -> U+1C5
System.out.println("toTitleCase(0x1F600) -> " + Character.toTitleCase(0x1F600));
// => toTitleCase(0x1F600) -> 128512
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#toTitleCase-char, java.lang.Character#toTitleCase-int}}

## 参见

- {{Jref java.lang.Character#isTitleCase}} —— 判断标题格字符
- {{Jref java.lang.Character#toLowerCase}} —— 转成小写
- {{Jref java.lang.Character#toUpperCase}} —— 转成大写
- [`Character`](../index.md) —— 这个类型的全部成员
