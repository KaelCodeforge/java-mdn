---
title: isSpaceChar()
compat: java.lang.Character#isSpaceChar
---

# isSpaceChar()

```java
public static boolean isSpaceChar(char character)
public static boolean isSpaceChar(int codePoint)
```

## 描述

判断指定字符是否是 Unicode 空格字符。当且仅当 Unicode 标准把它规定为空格字符时，该字符才是空格字符：其一般类别为 `SPACE_SEPARATOR`、`LINE_SEPARATOR` 或 `PARAGRAPH_SEPARATOR`。注意它与 Java 空白字符的定义不同：制表符 `'\t'` 属于控制字符，返回 `false`；而不间断空格 `0xA0` 属于 `SPACE_SEPARATOR`，返回 `true`。`char` 重载无法处理增补字符，要支持全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是 Unicode 空格字符时返回 `true`，否则返回 `false`。普通空格 `' '`、不间断空格 `0x00A0`、行分隔符 `0x2028`、段分隔符 `0x2029`、全角空格 `0x3000` 都返回 `true`；字母和控制字符返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isSpaceChar-basic -->
```java
System.out.println("isSpaceChar(' ')     -> " + Character.isSpaceChar(' '));
// => isSpaceChar(' ')     -> true
System.out.println("isSpaceChar((char)0xA0) -> " + Character.isSpaceChar((char) 0xA0));
// => isSpaceChar((char)0xA0) -> true
System.out.println("isSpaceChar('\\t')   -> " + Character.isSpaceChar('\t'));
// => isSpaceChar('\t')   -> false
System.out.println("isSpaceChar(0x2028)  -> " + Character.isSpaceChar(0x2028));
// => isSpaceChar(0x2028)  -> true
System.out.println("isSpaceChar(0x2029)  -> " + Character.isSpaceChar(0x2029));
// => isSpaceChar(0x2029)  -> true
System.out.println("isSpaceChar(0x3000)  -> " + Character.isSpaceChar(0x3000));
// => isSpaceChar(0x3000)  -> true
System.out.println("isSpaceChar('a')     -> " + Character.isSpaceChar('a'));
// => isSpaceChar('a')     -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isSpaceChar-char, java.lang.Character#isSpaceChar-int}}

## 参见

- {{Jref java.lang.Character#isWhitespace-char}} —— 按 Java 空白规则判断
- {{Jref java.lang.Character#isSpace}} —— 已废弃的 ISO-LATIN-1 空白判断
- {{Jref java.lang.Character#getType-char}} —— 查看字符的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
