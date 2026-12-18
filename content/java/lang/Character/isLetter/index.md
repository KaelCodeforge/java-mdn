---
title: isLetter()
compat: java.lang.Character#isLetter
---

# isLetter()

```java
public static boolean isLetter(char character)
public static boolean isLetter(int codePoint)
```

## 描述

判断指定字符是否是字母。只要 `Character.getType(ch)` 返回的一般类别是下列之一，该字符就算作字母：`UPPERCASE_LETTER`、`LOWERCASE_LETTER`、`TITLECASE_LETTER`、`MODIFIER_LETTER`、`OTHER_LETTER`。并非所有字母都有大小写之分，很多字符是字母但既不是大写、也不是小写或标题格式。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是字母时返回 `true`，否则返回 `false`。拉丁字母、汉字以及增补平面的字母（如 `0x10400`）返回 `true`；数字、标记字符（如组合重音 `0x0301`）、带圈字母等字母数字（如罗马数字 `0x216B`）返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isLetter-basic -->
```java
System.out.println("isLetter('a')       -> " + Character.isLetter('a'));
// => isLetter('a')       -> true
System.out.println("isLetter('Z')       -> " + Character.isLetter('Z'));
// => isLetter('Z')       -> true
System.out.println("isLetter('中')      -> " + Character.isLetter('中'));
// => isLetter('中')      -> true
System.out.println("isLetter('1')       -> " + Character.isLetter('1'));
// => isLetter('1')       -> false
System.out.println("isLetter('_')       -> " + Character.isLetter('_'));
// => isLetter('_')       -> false
System.out.println("isLetter(0x10400)   -> " + Character.isLetter(0x10400));
// => isLetter(0x10400)   -> true
System.out.println("isLetter(0x216B)    -> " + Character.isLetter(0x216B));
// => isLetter(0x216B)    -> false
System.out.println("isLetter(0x0301)    -> " + Character.isLetter(0x0301));
// => isLetter(0x0301)    -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isLetter-char, java.lang.Character#isLetter-int}}

## 参见

- {{Jref java.lang.Character#isDigit-char}} —— 判断是否为数字
- {{Jref java.lang.Character#isLetterOrDigit-char}} —— 判断是否为字母或数字
- {{Jref java.lang.Character#isJavaIdentifierStart-char}} —— 判断能否作为 Java 标识符首字符
- {{Jref java.lang.Character#isLowerCase-char}} —— 判断小写字母
- [`Character`](../index.md) —— 这个类型的全部成员
