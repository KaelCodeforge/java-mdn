---
title: isISOControl()
compat: java.lang.Character#isISOControl
---

# isISOControl()

```java
public static boolean isISOControl(char character)
public static boolean isISOControl(int codePoint)
```

## 描述

判断指定字符是否是 ISO 控制字符。一个字符的码值落在 `\u0000` 到 `\u001F` 或 `\u007F` 到 `\u009F` 范围内时，就被认为是 ISO 控制字符。`char` 重载无法处理增补字符，要支持全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是 ISO 控制字符时返回 `true`，否则返回 `false`。制表符 `\t`、换行 `\n` 等落在 `0x00` 到 `0x1F` 内的控制字符返回 `true`；空格 `' '`（`0x20`）和不间断空格（`0xA0`）返回 `false`。返回值是布尔值。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isISOControl-basic -->
```java
System.out.println("isISOControl('\\t')   -> " + Character.isISOControl('\t'));
// => isISOControl('\t')   -> true
System.out.println("isISOControl((char)0x1F) -> " + Character.isISOControl((char) 0x1F));
// => isISOControl((char)0x1F) -> true
System.out.println("isISOControl((char)0x7F) -> " + Character.isISOControl((char) 0x7F));
// => isISOControl((char)0x7F) -> true
System.out.println("isISOControl((char)0x9F) -> " + Character.isISOControl((char) 0x9F));
// => isISOControl((char)0x9F) -> true
System.out.println("isISOControl((char)0xA0) -> " + Character.isISOControl((char) 0xA0));
// => isISOControl((char)0xA0) -> false
System.out.println("isISOControl(' ')     -> " + Character.isISOControl(' '));
// => isISOControl(' ')     -> false
System.out.println("isISOControl(0x9F)    -> " + Character.isISOControl(0x9F));
// => isISOControl(0x9F)    -> true
System.out.println("isISOControl(0x100)   -> " + Character.isISOControl(0x100));
// => isISOControl(0x100)   -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isISOControl-char, java.lang.Character#isISOControl-int}}

## 参见

- {{Jref java.lang.Character#isWhitespace-char}} —— 判断是否为 Java 空白字符
- {{Jref java.lang.Character#isSpaceChar-char}} —— 判断是否为 Unicode 空格字符
- {{Jref java.lang.Character#isIdentifierIgnorable-char}} —— 判断是否可作为标识符中可忽略的控制字符
- [`Character`](../index.md) —— 这个类型的全部成员
