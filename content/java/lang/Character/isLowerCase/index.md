---
title: isLowerCase()
compat: java.lang.Character#isLowerCase
---

# isLowerCase()

```java
public static boolean isLowerCase(char character)
public static boolean isLowerCase(int codePoint)
```

## 描述

判断指定字符是否是小写字符。一个字符是小写字符，当且仅当 `Character.getType` 返回的一般类别是 `LOWERCASE_LETTER`，或者它具有 Unicode 标准定义的 `Other_Lowercase` 附加属性。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符（例如增补平面的 Deseret 小写字母），用 `int` 重载。本方法只判断大小写属性，不做大小写转换。

官方 javadoc 给出的典型小写字符示例包括：

- 拉丁小写字母 `a` 到 `z`；
- `'\u00DF'`、`'\u00E0'` 到 `'\u00F6'`、`'\u00F8'` 到 `'\u00FF'` 这些 Latin-1 字符。

此外还有许多其他 Unicode 字符也是小写字符。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是小写字符时返回 `true`，否则返回 `false`。小写拉丁字母、`ß` 等返回 `true`；大写字母、数字和汉字返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isLowerCase-basic -->
```java
System.out.println("isLowerCase('a')     -> " + Character.isLowerCase('a'));
// => isLowerCase('a')     -> true
System.out.println("isLowerCase('A')     -> " + Character.isLowerCase('A'));
// => isLowerCase('A')     -> false
System.out.println("isLowerCase('中')    -> " + Character.isLowerCase('中'));
// => isLowerCase('中')    -> false
System.out.println("isLowerCase('1')     -> " + Character.isLowerCase('1'));
// => isLowerCase('1')     -> false
System.out.println("isLowerCase(0x00DF)  -> " + Character.isLowerCase(0x00DF));
// => isLowerCase(0x00DF)  -> true
System.out.println("isLowerCase(0x10428) -> " + Character.isLowerCase(0x10428));
// => isLowerCase(0x10428) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isLowerCase-char, java.lang.Character#isLowerCase-int}}

## 参见

- {{Jref java.lang.Character#isUpperCase-char}} —— 判断大写字符
- {{Jref java.lang.Character#isTitleCase-char}} —— 判断标题格式字符
- {{Jref java.lang.Character#toLowerCase-char}} —— 转换成小写字符
- {{Jref java.lang.Character#getType-char}} —— 查看字符的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
