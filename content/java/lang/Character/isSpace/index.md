---
title: isSpace()
compat: java.lang.Character#isSpace
---

# isSpace()

```java
public static boolean isSpace(char character)
```

## 描述

判断指定字符是否是 ISO-LATIN-1 空白字符。该方法**只**对五个字符返回 `true`：`'\t'`（U+0009 HORIZONTAL TABULATION）、`'\n'`（U+000A NEW LINE）、`'\f'`（U+000C FORM FEED）、`'\r'`（U+000D CARRIAGE RETURN）和 `' '`（U+0020 SPACE）。它已被废弃，请改用 `isWhitespace(char)`。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
</dl>

## 返回值

字符是上列五个 ISO-LATIN-1 空白字符之一时返回 `true`，否则返回 `false`。垂直制表符 `0x0B`、不间断空格 `0xA0` 等其他空白都返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isSpace-basic -->
```java
System.out.println("isSpace(' ')         -> " + Character.isSpace(' '));
// => isSpace(' ')         -> true
System.out.println("isSpace('\\t')       -> " + Character.isSpace('\t'));
// => isSpace('\t')       -> true
System.out.println("isSpace('\\n')       -> " + Character.isSpace('\n'));
// => isSpace('\n')       -> true
System.out.println("isSpace('\\f')       -> " + Character.isSpace('\f'));
// => isSpace('\f')       -> true
System.out.println("isSpace('\\r')       -> " + Character.isSpace('\r'));
// => isSpace('\r')       -> true
System.out.println("isSpace((char)0x0B)  -> " + Character.isSpace((char) 0x0B));
// => isSpace((char)0x0B)  -> false
System.out.println("isSpace((char)0xA0)  -> " + Character.isSpace((char) 0xA0));
// => isSpace((char)0xA0)  -> false
System.out.println("isSpace('a')         -> " + Character.isSpace('a'));
// => isSpace('a')         -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isSpace}}

## 参见

- {{Jref java.lang.Character#isWhitespace-char}} —— 替代方法，按 Java 空白规则判断
- {{Jref java.lang.Character#isSpaceChar-char}} —— 按 Unicode 空格类别判断
- {{Jref java.lang.Character#isISOControl-char}} —— 判断 ISO 控制字符
- [`Character`](../index.md) —— 这个类型的全部成员
