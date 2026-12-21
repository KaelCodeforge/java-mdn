---
title: isIdentifierIgnorable()
compat: java.lang.Character#isIdentifierIgnorable
---

# isIdentifierIgnorable()

```java
public static boolean isIdentifierIgnorable(char character)
public static boolean isIdentifierIgnorable(int codePoint)
```

## 描述

判断指定字符在 Java 标识符或 Unicode 标识符中是否应被视为可忽略字符。以下 Unicode 字符在两类标识符中可忽略：非空白的 ISO 控制字符（`\u0000` 到 `\u0008`、`\u000E` 到 `\u001B`、`\u007F` 到 `\u009F`），以及所有一般类别为 `FORMAT` 的字符。`char` 重载无法处理增补字符，要支持全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是可在 Java 或 Unicode 标识符中忽略的控制字符时返回 `true`，否则返回 `false`。上列控制字符范围和 `FORMAT` 类别字符（如从左到右标记 `0x200E`）返回 `true`；制表符 `'\t'`（属于空白）以及普通字母返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isIdentifierIgnorable-basic -->
```java
System.out.println("isIdentifierIgnorable((char)0x0000) -> " + Character.isIdentifierIgnorable((char) 0x0000));
// => isIdentifierIgnorable((char)0x0000) -> true
System.out.println("isIdentifierIgnorable('\\t')         -> " + Character.isIdentifierIgnorable('\t'));
// => isIdentifierIgnorable('\t')         -> false
System.out.println("isIdentifierIgnorable((char)0x000E) -> " + Character.isIdentifierIgnorable((char) 0x000E));
// => isIdentifierIgnorable((char)0x000E) -> true
System.out.println("isIdentifierIgnorable((char)0x001B) -> " + Character.isIdentifierIgnorable((char) 0x001B));
// => isIdentifierIgnorable((char)0x001B) -> true
System.out.println("isIdentifierIgnorable((char)0x001C) -> " + Character.isIdentifierIgnorable((char) 0x001C));
// => isIdentifierIgnorable((char)0x001C) -> false
System.out.println("isIdentifierIgnorable((char)0x007F) -> " + Character.isIdentifierIgnorable((char) 0x007F));
// => isIdentifierIgnorable((char)0x007F) -> true
System.out.println("isIdentifierIgnorable((char)0x009F) -> " + Character.isIdentifierIgnorable((char) 0x009F));
// => isIdentifierIgnorable((char)0x009F) -> true
System.out.println("isIdentifierIgnorable(0x200E)       -> " + Character.isIdentifierIgnorable(0x200E));
// => isIdentifierIgnorable(0x200E)       -> true
System.out.println("isIdentifierIgnorable('a')          -> " + Character.isIdentifierIgnorable('a'));
// => isIdentifierIgnorable('a')          -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isIdentifierIgnorable-char, java.lang.Character#isIdentifierIgnorable-int}}

## 参见

- {{Jref java.lang.Character#isJavaIdentifierPart-char}} —— 判断能否作为 Java 标识符的一部分
- {{Jref java.lang.Character#isUnicodeIdentifierPart-char}} —— 判断能否作为 Unicode 标识符的一部分
- {{Jref java.lang.Character#isISOControl-char}} —— 判断 ISO 控制字符
- [`Character`](../index.md) —— 这个类型的全部成员
