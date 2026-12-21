---
title: isJavaLetterOrDigit()
compat: java.lang.Character#isJavaLetterOrDigit
---

# isJavaLetterOrDigit()

```java
public static boolean isJavaLetterOrDigit(char character)
```

## 描述

判断指定字符能否作为 Java 标识符中除第一个字符以外的部分。只要满足下列任一条件即可：是字母；是货币符号（如 `'$'`）；是连接标点（如 `'_'`）；是数字；是数字字母（如罗马数字字符）；是组合标记；是非间距标记；或 `isIdentifierIgnorable` 对它返回 `true`。该方法已废弃，等价于 `isJavaIdentifierPart(char)`，新代码应直接调用后者。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
</dl>

## 返回值

字符可以出现在 Java 标识符的首字符之后时返回 `true`，否则返回 `false`。结果与 `isJavaIdentifierPart(char)` 相同：字母、数字、`'_'`、`'$'` 返回 `true`，`'-'` 和空格返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterIdentifierChecks004.java#isJavaLetterOrDigit-basic -->
```java
System.out.println("isJavaLetterOrDigit('a')  -> " + Character.isJavaLetterOrDigit('a'));
// => isJavaLetterOrDigit('a')  -> true
System.out.println("isJavaLetterOrDigit('1')  -> " + Character.isJavaLetterOrDigit('1'));
// => isJavaLetterOrDigit('1')  -> true
System.out.println("isJavaLetterOrDigit('_')  -> " + Character.isJavaLetterOrDigit('_'));
// => isJavaLetterOrDigit('_')  -> true
System.out.println("isJavaLetterOrDigit('$')  -> " + Character.isJavaLetterOrDigit('$'));
// => isJavaLetterOrDigit('$')  -> true
System.out.println("isJavaLetterOrDigit('-')  -> " + Character.isJavaLetterOrDigit('-'));
// => isJavaLetterOrDigit('-')  -> false
System.out.println("isJavaLetterOrDigit(' ')  -> " + Character.isJavaLetterOrDigit(' '));
// => isJavaLetterOrDigit(' ')  -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isJavaLetterOrDigit}}

## 参见

- {{Jref java.lang.Character#isJavaIdentifierPart-char}} —— 推荐的替代方法
- {{Jref java.lang.Character#isJavaLetter}} —— 已废弃的标识符首字符判断
- {{Jref java.lang.Character#isLetterOrDigit-char}} —— 判断是否为字母或数字
- [`Character`](../index.md) —— 这个类型的全部成员
