---
title: toLowerCase()
compat: java.lang.Character#toLowerCase
---

# toLowerCase()

```java
public static char toLowerCase(char character)
public static int toLowerCase(int codePoint)
```

## 描述

`Character` 的 **`toLowerCase`** 用 UnicodeData 文件中的大小写映射信息，把字符转成小写；没有小写映射时原样返回。

注意 `isLowerCase(toLowerCase(ch))` 对某些字符范围（尤其是符号或表意文字）并不总是返回 `true`。一般情况下做字符小写转换推荐用 `String.toLowerCase()`：`String` 的大小写方法能按区域设置映射、做上下文相关映射以及一对多映射，而 `Character` 做不到。`char` 重载无法处理增补字符，需要时请用 `int` 重载。本方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的字符（<code>char</code>）。</dd>
<dt><code>codePoint</code></dt>
<dd>要转换的字符（Unicode 码点）。</dd>
</dl>

## 返回值

有小写等价形式时返回对应的小写字符（`char` 重载返回 `char`，`int` 重载返回 `int`），否则返回字符本身。

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#toLowerCase-basic -->
```java
System.out.println("toLowerCase('A') -> " + Character.toLowerCase('A'));
// => toLowerCase('A') -> a
System.out.println("toLowerCase('a') -> " + Character.toLowerCase('a'));
// => toLowerCase('a') -> a
System.out.println("toLowerCase('中') -> " + Character.toLowerCase('中'));
// => toLowerCase('中') -> 中
System.out.println("toLowerCase('1') -> " + Character.toLowerCase('1'));
// => toLowerCase('1') -> 1
System.out.println("toLowerCase(0x00C9) -> " + (char) Character.toLowerCase(0x00C9)
        + "（U+" + Integer.toHexString(Character.toLowerCase(0x00C9)).toUpperCase() + "）");
// => toLowerCase(0x00C9) -> é（U+E9）
System.out.println("toLowerCase(0x0391) -> " + (char) Character.toLowerCase(0x0391) + "（希腊字母 Α 的小写）");
// => toLowerCase(0x0391) -> α（希腊字母 Α 的小写）
System.out.println("toLowerCase(0x1F600) -> " + Character.toLowerCase(0x1F600) + "（无映射，原样返回）");
// => toLowerCase(0x1F600) -> 128512（无映射，原样返回）
System.out.println("isLowerCase(toLowerCase('İ')) -> "
        + Character.isLowerCase(Character.toLowerCase('\u0130')));
// => isLowerCase(toLowerCase('İ')) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#toLowerCase-char, java.lang.Character#toLowerCase-int}}

## 参见

- {{Jref java.lang.Character#isLowerCase}} —— 判断小写
- {{Jref java.lang.Character#toUpperCase}} —— 转成大写
- {{Jref java.lang.Character#toTitleCase}} —— 转成标题格
- {{Jref java.lang.String#toLowerCase}} —— 推荐用于整段字符串的小写转换
- [`Character`](../index.md) —— 这个类型的全部成员
