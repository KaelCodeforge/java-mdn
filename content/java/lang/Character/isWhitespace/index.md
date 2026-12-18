---
title: isWhitespace()
compat: java.lang.Character#isWhitespace
---

# isWhitespace()

`Character` 的 **`isWhitespace`** 按 Java 的定义判断一个字符是否为空白字符。满足以下任一条件即为 `true`：

- 是 Unicode 空格字符（`SPACE_SEPARATOR`、`LINE_SEPARATOR` 或 `PARAGRAPH_SEPARATOR`），但不是不换行空格 `\u00A0`、`\u2007`、`\u202F`；
- 是 `\t`（U+0009）、`\n`（U+000A）、U+000B、`\f`（U+000C）、`\r`（U+000D）；
- 是 U+001C、U+001D、U+001E、U+001F 这四个控制字符。

```java
public static boolean isWhitespace(char character)
public static boolean isWhitespace(int codePoint)
```

`char` 重载无法处理增补字符，要判断全部 Unicode 字符请用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（<code>char</code>）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

是 Java 空白字符时返回 `true`，否则返回 `false`。两个重载都不抛异常。

注意它和 {{Jref java.lang.Character#isSpaceChar}} 的口径不同：`isSpaceChar` 只认 Unicode 空格类字符，不把 `\t`、`\n` 算进去；而本方法又把不换行空格排除在外。

## 示例

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#isWhitespace-basic -->
```java
System.out.println("isWhitespace(' ') -> " + Character.isWhitespace(' '));
// => isWhitespace(' ') -> true
System.out.println("isWhitespace('\\t') -> " + Character.isWhitespace('\t'));
// => isWhitespace('\t') -> true
System.out.println("isWhitespace('\\n') -> " + Character.isWhitespace('\n'));
// => isWhitespace('\n') -> true
System.out.println("isWhitespace('\\u000B') -> " + Character.isWhitespace('\u000B'));
// => isWhitespace('\u000B') -> true
System.out.println("isWhitespace('\\u3000') -> " + Character.isWhitespace('\u3000') + "（全角空格）");
// => isWhitespace('\u3000') -> true（全角空格）
System.out.println("isWhitespace('\\u00A0') -> " + Character.isWhitespace('\u00A0') + "（不换行空格不算）");
// => isWhitespace('\u00A0') -> false（不换行空格不算）
System.out.println("isWhitespace('\\u2007') -> " + Character.isWhitespace('\u2007') + "（figure space 不算）");
// => isWhitespace('\u2007') -> false（figure space 不算）
System.out.println("isWhitespace('a') -> " + Character.isWhitespace('a'));
// => isWhitespace('a') -> false
System.out.println("isWhitespace(0x3000) -> " + Character.isWhitespace(0x3000));
// => isWhitespace(0x3000) -> true
System.out.println("isWhitespace(0x1F600) -> " + Character.isWhitespace(0x1F600));
// => isWhitespace(0x1F600) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isWhitespace-char, java.lang.Character#isWhitespace-int}}

## 参见

- {{Jref java.lang.Character#isSpaceChar}} —— 只判断 Unicode 空格字符
- [`Character`](../index.md) —— 这个类型的全部成员
