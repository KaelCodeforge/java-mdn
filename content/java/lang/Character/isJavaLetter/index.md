---
title: isJavaLetter()
compat: java.lang.Character#isJavaLetter
---

# isJavaLetter()

```java
public static boolean isJavaLetter(char character)
```

## 描述

判断指定字符是否可以作为 Java 标识符的首字符。当且仅当满足下列任一条件时可以：`isLetter(ch)` 返回 `true`；`getType(ch)` 返回 `LETTER_NUMBER`；字符是货币符号（如 `'$'`）；字符是连接标点（如 `'_'`）。该方法已废弃，等价于 `isJavaIdentifierStart(char)`，新代码应直接调用后者。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
</dl>

## 返回值

字符可以作为 Java 标识符的首字符时返回 `true`，否则返回 `false`。结果与 `isJavaIdentifierStart(char)` 相同：字母、`'_'`、`'$'` 返回 `true`，数字 `'1'` 和空格返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isJavaLetter-basic -->
```java
System.out.println("isJavaLetter('a')    -> " + Character.isJavaLetter('a'));
// => isJavaLetter('a')    -> true
System.out.println("isJavaLetter('$')    -> " + Character.isJavaLetter('$'));
// => isJavaLetter('$')    -> true
System.out.println("isJavaLetter('_')    -> " + Character.isJavaLetter('_'));
// => isJavaLetter('_')    -> true
System.out.println("isJavaLetter('1')    -> " + Character.isJavaLetter('1'));
// => isJavaLetter('1')    -> false
System.out.println("isJavaLetter(' ')    -> " + Character.isJavaLetter(' '));
// => isJavaLetter(' ')    -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isJavaLetter}}

## 参见

- {{Jref java.lang.Character#isJavaIdentifierStart-char}} —— 推荐的替代方法
- {{Jref java.lang.Character#isJavaLetterOrDigit}} —— 已废弃的标识符后续字符判断
- {{Jref java.lang.Character#isLetter-char}} —— 判断是否为字母
- [`Character`](../index.md) —— 这个类型的全部成员
