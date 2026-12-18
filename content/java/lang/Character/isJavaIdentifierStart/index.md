---
title: isJavaIdentifierStart()
compat: java.lang.Character#isJavaIdentifierStart
---

# isJavaIdentifierStart()

```java
public static boolean isJavaIdentifierStart(char character)
public static boolean isJavaIdentifierStart(int codePoint)
```

## 描述

判断指定字符能否作为 Java 标识符的首字符。当且仅当满足下列任一条件时可以：`isLetter(ch)` 返回 `true`；`getType(ch)` 返回 `LETTER_NUMBER`；字符是货币符号（如 `'$'`）；字符是连接标点（如 `'_'`）。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符可以作为 Java 标识符的首字符时返回 `true`，否则返回 `false`。字母、`'_'`、`'$'`、汉字，以及罗马数字这类 `LETTER_NUMBER` 类别字符（如 `0x216B`）返回 `true`；数字 `'1'`、空格和组合重音符号返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isJavaIdentifierStart-basic -->
```java
System.out.println("isJavaIdentifierStart('a')    -> " + Character.isJavaIdentifierStart('a'));
// => isJavaIdentifierStart('a')    -> true
System.out.println("isJavaIdentifierStart('_')    -> " + Character.isJavaIdentifierStart('_'));
// => isJavaIdentifierStart('_')    -> true
System.out.println("isJavaIdentifierStart('$')    -> " + Character.isJavaIdentifierStart('$'));
// => isJavaIdentifierStart('$')    -> true
System.out.println("isJavaIdentifierStart('中')   -> " + Character.isJavaIdentifierStart('中'));
// => isJavaIdentifierStart('中')   -> true
System.out.println("isJavaIdentifierStart(0x216B) -> " + Character.isJavaIdentifierStart(0x216B));
// => isJavaIdentifierStart(0x216B) -> true
System.out.println("isJavaIdentifierStart(0x10400) -> " + Character.isJavaIdentifierStart(0x10400));
// => isJavaIdentifierStart(0x10400) -> true
System.out.println("isJavaIdentifierStart('1')    -> " + Character.isJavaIdentifierStart('1'));
// => isJavaIdentifierStart('1')    -> false
System.out.println("isJavaIdentifierStart(' ')    -> " + Character.isJavaIdentifierStart(' '));
// => isJavaIdentifierStart(' ')    -> false
System.out.println("isJavaIdentifierStart(0x0301) -> " + Character.isJavaIdentifierStart(0x0301));
// => isJavaIdentifierStart(0x0301) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isJavaIdentifierStart-char, java.lang.Character#isJavaIdentifierStart-int}}

## 参见

- {{Jref java.lang.Character#isJavaIdentifierPart-char}} —— 判断能否作为标识符的后续字符
- {{Jref java.lang.Character#isJavaLetter}} —— 已废弃的等价判断
- {{Jref java.lang.Character#isLetter-char}} —— 判断是否为字母
- {{Jref java.lang.Character#isUnicodeIdentifierStart-char}} —— Unicode 标识符的对应规则
- [`Character`](../index.md) —— 这个类型的全部成员
