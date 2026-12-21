---
title: digit()
compat: java.lang.Character#digit
---

# digit()

```java
public static int digit(char character, int radix)
public static int digit(int codePoint, int radix)
```

## 描述

`Character` 的 **`digit`** 方法返回字符在指定进制下的数值：`'0'` 到 `'9'`、拉丁字母（大小写及全角形式）以及 Unicode 十进制数字都按进制换算；进制不合法或该字符在该进制下不是有效数字时返回 `-1`。

一个字符是有效数字，当且仅当满足下面任意一条：

- `isDigit` 为 `true`，且它的 Unicode 十进制数字值（或其单字符分解后的值）小于 `radix`，此时得到该十进制数字值。
- 是大写拉丁字母 `'A'` 到 `'Z'`，且编码小于 `radix + 'A' - 10`，得到 `ch - 'A' + 10`。
- 是小写拉丁字母 `'a'` 到 `'z'`，且编码小于 `radix + 'a' - 10`，得到 `ch - 'a' + 10`。
- 是全角大写拉丁字母 `A`（`\uFF21`）到 `Z`（`\uFF3A`），且编码小于 `radix + '\uFF21' - 10`，得到 `ch - '\uFF21' + 10`。
- 是全角小写拉丁字母 `a`（`\uFF41`）到 `z`（`\uFF5A`），且编码小于 `radix + '\uFF41' - 10`，得到 `ch - '\uFF41' + 10`。

注意：`digit(char, int)` 不能处理增补字符，处理所有 Unicode 字符请用 `digit(int, int)` 重载。方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的 <code>char</code>。</dd>
<dt><code>codePoint</code></dt>
<dd>要转换的字符（Unicode 码点），可以表示增补字符。</dd>
<dt><code>radix</code></dt>
<dd>进制，合法范围是 <code>MIN_RADIX</code>（2）到 <code>MAX_RADIX</code>（36）。</dd>
</dl>

## 返回值

返回 `int`：该字符在指定进制下的数值。返回值是基本类型，不涉及返回原对象。若 `radix` 不在 `MIN_RADIX` 到 `MAX_RADIX` 之间，或字符不是该进制下的有效数字，返回 `-1`。

## 示例

**十进制、十六进制与全角字母**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#digit-basic -->
```java
System.out.println("digit('7', 10) -> " + Character.digit('7', 10));
// => digit('7', 10) -> 7
System.out.println("digit('7', 8)  -> " + Character.digit('7', 8));
// => digit('7', 8)  -> 7
System.out.println("digit('8', 8)  -> " + Character.digit('8', 8));
// => digit('8', 8)  -> -1
System.out.println("digit('a', 16) -> " + Character.digit('a', 16));
// => digit('a', 16) -> 10
System.out.println("digit('F', 16) -> " + Character.digit('F', 16));
// => digit('F', 16) -> 15
System.out.println("digit('Z', 36) -> " + Character.digit('Z', 36));
// => digit('Z', 36) -> 35
System.out.println("digit('A', 10) -> " + Character.digit('A', 10));
// => digit('A', 10) -> -1
System.out.println("digit('\\u0669', 10) -> " + Character.digit('\u0669', 10));
// => digit('\u0669', 10) -> 9
System.out.println("digit('\\uFF21', 16) -> " + Character.digit('\uFF21', 16));
// => digit('\uFF21', 16) -> 10
```
<!-- /doctest -->

**非法进制与增补字符**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#digit-radix-and-codepoint -->
```java
System.out.println("digit('1', 1)  -> " + Character.digit('1', 1));
// => digit('1', 1)  -> -1
System.out.println("digit('1', 37) -> " + Character.digit('1', 37));
// => digit('1', 37) -> -1
System.out.println("digit(0x1D7CE, 10) -> " + Character.digit(0x1D7CE, 10));
// => digit(0x1D7CE, 10) -> 0
System.out.println("digit((char) 0xD835, 10) -> " + Character.digit((char) 0xD835, 10));
// => digit((char) 0xD835, 10) -> -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#digit-char-int, java.lang.Character#digit-int-int}}

## 参见

- {{Jref java.lang.Character#forDigit}} —— `digit` 的逆操作：数值转字符
- {{Jref java.lang.Character#getNumericValue}} —— 取字符代表的数值（含罗马数字等）
- {{Jref java.lang.Character#isDigit}} —— 判断是否为 Unicode 十进制数字
- [`Character`](../index.md) —— 这个类型的全部成员
