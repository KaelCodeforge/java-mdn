---
title: reverse()
compat: java.lang.StringBuilder#reverse
---

# reverse()

```java
public StringBuilder reverse()
```

## 描述

`StringBuilder` 的 **`reverse`** 把当前字符序列原地反转为反序，返回当前对象本身。

设反转前该字符序列的字符长度为 `n`（按字符数计，不是按 `char` 值个数），反转后下标 `k` 处的字符等于原来下标 `n - k - 1` 处的字符。如果序列中含有代理对（增补字符由高代理后跟低代理组成），反转时会把代理对当作单个字符处理，不会把高低代理的顺序颠倒。需要注意的是，反转也可能把原本未配对的低代理和高代理拼成一个合法的代理对：例如反序的 `"\uDC00\uD800"` 反转后会变成 `"\uD800\uDC00"`，恰好是一个合法代理对。

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），不是新对象；反转是在原对象上进行的，调用之后再用之前的引用看到的就是反转后的内容。

## 示例

**基本反转与回文判断**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#reverse-basic -->
```java
{
    StringBuilder sb = new StringBuilder("hello");
    StringBuilder same = sb.reverse();
    System.out.println("reverse -> " + sb);
// => reverse -> olleh
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
    StringBuilder pal = new StringBuilder("level");
    String before = pal.toString();
    pal.reverse();
    System.out.println("回文 " + before + " 反转后相等 -> " + before.equals(pal.toString()));
// => 回文 level 反转后相等 -> true
    StringBuilder empty = new StringBuilder();
    System.out.println("空串 reverse -> [" + empty.reverse() + "]");
// => 空串 reverse -> []
}
```
<!-- /doctest -->

**代理对与孤立代理的处理**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#reverse-surrogate -->
```java
{
    StringBuilder sb = new StringBuilder("a\uD83D\uDE00b");
    sb.reverse();
    System.out.println("length -> " + sb.length());
// => length -> 4
    System.out.println("codePointCount -> " + sb.codePointCount(0, sb.length()));
// => codePointCount -> 3
    System.out.println("charAt(1) -> U+" + Integer.toHexString(sb.charAt(1)).toUpperCase());
// => charAt(1) -> U+D83D
    System.out.println("charAt(2) -> U+" + Integer.toHexString(sb.charAt(2)).toUpperCase());
// => charAt(2) -> U+DE00
    StringBuilder lone = new StringBuilder("\uDC00\uD800");
    lone.reverse();
    System.out.println("孤立代理反转后 codePointCount -> " + lone.codePointCount(0, lone.length()));
// => 孤立代理反转后 codePointCount -> 1
    System.out.println("码点 -> U+" + Integer.toHexString(lone.codePointAt(0)).toUpperCase());
// => 码点 -> U+10000
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#reverse}}

## 参见

- {{Jref java.lang.StringBuilder#delete}}：删除指定区间
- {{Jref java.lang.StringBuilder#toString}}：把结果转成不可变的 `String`
- {{Jref java.lang.StringBuilder#append}}：追加内容
- [`StringBuilder`](../index.md)：这个类型的全部成员
