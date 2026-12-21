---
title: isUnicodeIdentifierPart()
compat: java.lang.Character#isUnicodeIdentifierPart
---

# isUnicodeIdentifierPart()

```java
public static boolean isUnicodeIdentifierPart(char character)
public static boolean isUnicodeIdentifierPart(int codePoint)
```

## 描述

判断指定字符能否作为 Unicode 标识符中除第一个字符以外的部分。当且仅当满足下列任一条件时可以：是字母；是连接标点（如 `'_'`）；是数字；是数字字母（如罗马数字字符）；是组合标记；是非间距标记；或 `isIdentifierIgnorable` 对它返回 `true`。与 Java 标识符规则不同，货币符号（如 `'$'`）不允许出现在 Unicode 标识符中。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符可以出现在 Unicode 标识符的首字符之后时返回 `true`，否则返回 `false`。字母、数字、`'_'`、汉字、可忽略控制字符和组合重音符号返回 `true`；`'$'` 与 `'-'` 返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isUnicodeIdentifierPart-basic -->
```java
System.out.println("isUnicodeIdentifierPart('a')     -> " + Character.isUnicodeIdentifierPart('a'));
// => isUnicodeIdentifierPart('a')     -> true
System.out.println("isUnicodeIdentifierPart('1')     -> " + Character.isUnicodeIdentifierPart('1'));
// => isUnicodeIdentifierPart('1')     -> true
System.out.println("isUnicodeIdentifierPart('_')     -> " + Character.isUnicodeIdentifierPart('_'));
// => isUnicodeIdentifierPart('_')     -> true
System.out.println("isUnicodeIdentifierPart('中')    -> " + Character.isUnicodeIdentifierPart('中'));
// => isUnicodeIdentifierPart('中')    -> true
System.out.println("isUnicodeIdentifierPart((char)0x0000) -> " + Character.isUnicodeIdentifierPart((char) 0x0000));
// => isUnicodeIdentifierPart((char)0x0000) -> true
System.out.println("isUnicodeIdentifierPart('$')     -> " + Character.isUnicodeIdentifierPart('$'));
// => isUnicodeIdentifierPart('$')     -> false
System.out.println("isUnicodeIdentifierPart('-')     -> " + Character.isUnicodeIdentifierPart('-'));
// => isUnicodeIdentifierPart('-')     -> false
System.out.println("isUnicodeIdentifierPart(0x0301)  -> " + Character.isUnicodeIdentifierPart(0x0301));
// => isUnicodeIdentifierPart(0x0301)  -> true
System.out.println("isUnicodeIdentifierPart(0x10428) -> " + Character.isUnicodeIdentifierPart(0x10428));
// => isUnicodeIdentifierPart(0x10428) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isUnicodeIdentifierPart-char, java.lang.Character#isUnicodeIdentifierPart-int}}

## 参见

- {{Jref java.lang.Character#isUnicodeIdentifierStart-char}} —— 判断能否作为 Unicode 标识符首字符
- {{Jref java.lang.Character#isJavaIdentifierPart-char}} —— Java 标识符的对应规则
- {{Jref java.lang.Character#isIdentifierIgnorable-char}} —— 判断可忽略字符
- {{Jref java.lang.Character#isLetterOrDigit-char}} —— 判断是否为字母或数字
- [`Character`](../index.md) —— 这个类型的全部成员
