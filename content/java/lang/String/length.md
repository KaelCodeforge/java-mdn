---
title: String.length()
compat: java.lang.String#length
---

# String.length()

`String` 的 **`length()`** 方法返回字符串的长度，单位是 UTF-16 **代码单元**（`char`）的个数，而不是"肉眼看到的字符数"。

## 语法

```java
public int length()
```

### 返回值

代码单元（`char`）的个数，类型 `int`，最小为 `0`。空串返回 `0`；方法不抛异常，返回值不会是负数。

## 描述

`String` 内部就是一个 `char` 序列，`length()` 返回序列元素个数，常数时间、无副作用。

关键在于单位是 16 位的 UTF-16 代码单元，而一个 Unicode 字符（code point）可能用 1 个或 2 个代码单元表示：

| 字符 | 码点 | `length()` | 说明 |
|---|---|---|---|
| `a` | U+0061 | 1 | ASCII |
| `中` | U+4E2D | 1 | 基本平面（BMP）内 |
| `😀` | U+1F600 | 2 | 需要代理对（surrogate pair） |
| `𠮷` | U+20BB7 | 2 | 同上，部分生僻汉字在 BMP 之外 |

所以 `length()` 数的是"下标上限"，不是"字符数"：

- 只关心有没有内容，用 {{Jref java.lang.String#isEmpty}}，它等价于 `length() == 0`。
- 要按真正的字符计数，用 {{Jref java.lang.String#codePointCount}}：`s.codePointCount(0, s.length())`。
- 遍历时下标上限永远是 `length()`，因为 {{Jref java.lang.String#charAt}}、`substring` 都按代码单元索引。

另外注意 `String` 用 `s.length()`（方法，带括号），数组用 `arr.length`（字段，不带括号）。两者写法不同，混用会编译失败。

## 示例

### 普通字符串、中文与空串

<!-- doctest java/lang/String/CharAccess.java#length-basic -->
```java
String ascii = "hello";
String han = "中文";
String empty = "";
System.out.println("\"hello\".length() -> " + ascii.length());
// => "hello".length() -> 5
System.out.println("\"中文\".length()  -> " + han.length());
// => "中文".length()  -> 2
System.out.println("\"\".length()      -> " + empty.length());
// => "".length()      -> 0
```
<!-- /doctest -->

### 代理对：length() 比肉眼字符数大

`"😀"` 只有 1 个字符，但 `length()` 是 2；`"𠮷野家"` 是 3 个汉字，`length()` 是 4。

<!-- doctest java/lang/String/CharAccess.java#length-surrogate -->
```java
String emojiOnly = "\uD83D\uDE00";
String rare = "\uD842\uDFB7野家";
System.out.println("emoji = " + emojiOnly + "，length() -> " + emojiOnly.length());
// => emoji = 😀，length() -> 2
System.out.println("rare  = " + rare + "，length() -> " + rare.length() + "（肉眼 3 个字符）");
// => rare  = 𠮷野家，length() -> 4（肉眼 3 个字符）
System.out.println("emoji.codePointCount(0, 2) -> " + emojiOnly.codePointCount(0, emojiOnly.length()));
// => emoji.codePointCount(0, 2) -> 1
System.out.println("rare.codePointCount(0, 4)  -> " + rare.codePointCount(0, rare.length()));
// => rare.codePointCount(0, 4)  -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#length}}

## 参见

- {{Jref java.lang.String#isEmpty}} —— 只判断是不是空串
- {{Jref java.lang.String#codePointCount}} —— 按码点计数，得到真正的字符数
- {{Jref java.lang.String#charAt}} —— 按代码单元下标取字符
- {{Jref java.lang.String#toCharArray}} —— 拿到等长的 `char[]`
