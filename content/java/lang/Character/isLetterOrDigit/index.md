---
title: isLetterOrDigit()
compat: java.lang.Character#isLetterOrDigit
---

# isLetterOrDigit()

```java
public static boolean isLetterOrDigit(char character)
public static boolean isLetterOrDigit(int codePoint)
```

## 描述

判断指定字符是否是字母或数字。只要 `isLetter(ch)` 或 `isDigit(ch)` 对该字符返回 `true`，它就被认为是字母或数字。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是字母或数字时返回 `true`，否则返回 `false`。字母、ASCII 数字、汉字和全角数字返回 `true`；下划线 `'_'`、空格以及罗马数字这类 `LETTER_NUMBER` 类别字符返回 `false`，因为 `isLetter` 与 `isDigit` 都不把它们算作字母或数字。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isLetterOrDigit-basic -->
```java
System.out.println("isLetterOrDigit('a')     -> " + Character.isLetterOrDigit('a'));
// => isLetterOrDigit('a')     -> true
System.out.println("isLetterOrDigit('7')     -> " + Character.isLetterOrDigit('7'));
// => isLetterOrDigit('7')     -> true
System.out.println("isLetterOrDigit('中')    -> " + Character.isLetterOrDigit('中'));
// => isLetterOrDigit('中')    -> true
System.out.println("isLetterOrDigit('_')     -> " + Character.isLetterOrDigit('_'));
// => isLetterOrDigit('_')     -> false
System.out.println("isLetterOrDigit(' ')     -> " + Character.isLetterOrDigit(' '));
// => isLetterOrDigit(' ')     -> false
System.out.println("isLetterOrDigit(0xFF11)  -> " + Character.isLetterOrDigit(0xFF11));
// => isLetterOrDigit(0xFF11)  -> true
System.out.println("isLetterOrDigit(0x216B)  -> " + Character.isLetterOrDigit(0x216B));
// => isLetterOrDigit(0x216B)  -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isLetterOrDigit-char, java.lang.Character#isLetterOrDigit-int}}

## 参见

- {{Jref java.lang.Character#isLetter-char}} —— 判断是否为字母
- {{Jref java.lang.Character#isDigit-char}} —— 判断是否为数字
- {{Jref java.lang.Character#isJavaIdentifierPart-char}} —— 标识符字符规则更宽，还允许货币符号、下划线等
- {{Jref java.lang.Character#isUnicodeIdentifierPart-char}} —— Unicode 标识符的对应规则
- [`Character`](../index.md) —— 这个类型的全部成员
