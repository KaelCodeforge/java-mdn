---
title: isDigit()
compat: java.lang.Character#isDigit
---

# isDigit()

```java
public static boolean isDigit(char character)
public static boolean isDigit(int codePoint)
```

## 描述

判断指定字符是否是数字。只要 `Character.getType(ch)` 返回的一般类别是 `DECIMAL_DIGIT_NUMBER`，它就是数字：除了 `'0'` 到 `'9'`，还包括阿拉伯-印度数字（`\u0660` 到 `\u0669`）、扩展阿拉伯-印度数字、天城文数字、全角数字（`\uFF10` 到 `\uFF19`）以及其他文字的十进制数字。`char` 重载无法处理增补字符，要覆盖全部 Unicode 码点，用 `int` 重载。返回的是布尔值，不是数值本身；要取数值请用 `digit` 或 `getNumericValue`。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是十进制数字（一般类别为 `DECIMAL_DIGIT_NUMBER`）时返回 `true`，否则返回 `false`。上标、分数这类 `OTHER_NUMBER` 类别返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isDigit-basic -->
```java
System.out.println("isDigit('7')         -> " + Character.isDigit('7'));
// => isDigit('7')         -> true
System.out.println("isDigit('a')         -> " + Character.isDigit('a'));
// => isDigit('a')         -> false
System.out.println("isDigit('\\u0661')    -> " + Character.isDigit(0x0661));
// => isDigit('\u0661')    -> true
System.out.println("isDigit(0xFF11)      -> " + Character.isDigit(0xFF11));
// => isDigit(0xFF11)      -> true
System.out.println("isDigit('²')         -> " + Character.isDigit('\u00B2'));
// => isDigit('²')         -> false
int mathDigit = 0x1D7CE;
System.out.println("isDigit(0x1D7CE)     -> " + Character.isDigit(mathDigit));
// => isDigit(0x1D7CE)     -> true
System.out.println("char 重载传高代理项     -> " + Character.isDigit(Character.toChars(mathDigit)[0]));
// => char 重载传高代理项     -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isDigit-char, java.lang.Character#isDigit-int}}

## 参见

- {{Jref java.lang.Character#digit-char-int}} —— 把数字字符转成指定进制的数值
- {{Jref java.lang.Character#forDigit}} —— 把数值反向转成数字字符
- {{Jref java.lang.Character#getType-char}} —— 查看字符的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
