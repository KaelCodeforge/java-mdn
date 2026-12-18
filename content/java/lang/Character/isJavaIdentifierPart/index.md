---
title: isJavaIdentifierPart()
compat: java.lang.Character#isJavaIdentifierPart
---

# isJavaIdentifierPart()

```java
public static boolean isJavaIdentifierPart(char character)
public static boolean isJavaIdentifierPart(int codePoint)
```

## 描述

判断指定字符能否作为 Java 标识符中除第一个字符以外的部分。只要满足下列任一条件即可：是字母；是货币符号（如 `'$'`）；是连接标点（如 `'_'`）；是数字；是数字字母（如罗马数字字符）；是组合标记；是非间距标记；或 `isIdentifierIgnorable` 对它返回 `true`。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符可以出现在 Java 标识符的首字符之后时返回 `true`，否则返回 `false`。字母、数字、`'_'`、`'$'`、汉字以及组合重音符号都返回 `true`；空格和 `'-'` 返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isJavaIdentifierPart-basic -->
```java
System.out.println("isJavaIdentifierPart('a')     -> " + Character.isJavaIdentifierPart('a'));
// => isJavaIdentifierPart('a')     -> true
System.out.println("isJavaIdentifierPart('1')     -> " + Character.isJavaIdentifierPart('1'));
// => isJavaIdentifierPart('1')     -> true
System.out.println("isJavaIdentifierPart('_')     -> " + Character.isJavaIdentifierPart('_'));
// => isJavaIdentifierPart('_')     -> true
System.out.println("isJavaIdentifierPart('$')     -> " + Character.isJavaIdentifierPart('$'));
// => isJavaIdentifierPart('$')     -> true
System.out.println("isJavaIdentifierPart('中')    -> " + Character.isJavaIdentifierPart('中'));
// => isJavaIdentifierPart('中')    -> true
System.out.println("isJavaIdentifierPart((char)0x0000) -> " + Character.isJavaIdentifierPart((char) 0x0000));
// => isJavaIdentifierPart((char)0x0000) -> true
System.out.println("isJavaIdentifierPart(' ')     -> " + Character.isJavaIdentifierPart(' '));
// => isJavaIdentifierPart(' ')     -> false
System.out.println("isJavaIdentifierPart('-')     -> " + Character.isJavaIdentifierPart('-'));
// => isJavaIdentifierPart('-')     -> false
System.out.println("isJavaIdentifierPart(0x0301)  -> " + Character.isJavaIdentifierPart(0x0301));
// => isJavaIdentifierPart(0x0301)  -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isJavaIdentifierPart-char, java.lang.Character#isJavaIdentifierPart-int}}

## 参见

- {{Jref java.lang.Character#isJavaIdentifierStart-char}} —— 判断能否作为标识符首字符
- {{Jref java.lang.Character#isJavaLetterOrDigit}} —— 已废弃的等价判断
- {{Jref java.lang.Character#isUnicodeIdentifierPart-char}} —— Unicode 标识符的对应规则
- {{Jref java.lang.Character#isIdentifierIgnorable-char}} —— 判断可忽略字符
- [`Character`](../index.md) —— 这个类型的全部成员
