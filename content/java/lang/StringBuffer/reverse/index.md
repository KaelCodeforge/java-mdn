---
title: reverse()
compat: java.lang.StringBuffer#reverse
---

# reverse()

```java
public StringBuffer reverse()
```

## 描述

`StringBuffer` 的 **`reverse`** 把当前字符序列替换成它的逆序。

逆转时，合法的代理对（高代理后紧跟低代理）被当作**一个字符**整体处理，因此高、低代理的顺序不会被颠倒。设逆转前按字符（不是按 `char`）计的长度为 n，则新序列下标 `k` 处的字符等于旧序列下标 `n - k - 1` 处的字符。

还有一个细节：逆转可能把原本未配对的低代理和高代理配成合法的代理对。例如逆转 `"\uDC00\uD800"` 会得到 `"\uD800\uDC00"`，这是一个合法的代理对。

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），不是新建的对象；逆转后的内容直接反映在原对象上，可以链式调用。

## 示例

**基本逆转与返回原对象**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#reverse-basic -->
```java
{
StringBuffer sb = new StringBuffer("abcdef");
StringBuffer same = sb.reverse();
System.out.println("reverse -> " + sb);
// => reverse -> fedcba
System.out.println("返回原对象 -> " + (same == sb));
// => 返回原对象 -> true
System.out.println("再 reverse 回来 -> " + sb.reverse());
// => 再 reverse 回来 -> abcdef

}
```
<!-- /doctest -->

**代理对不会被拆散，孤立代理可能配对**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#reverse-surrogate -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("初始 length -> " + sb.length());
// => 初始 length -> 4
sb.reverse();
System.out.println("逆转后内容 -> " + sb);
// => 逆转后内容 -> B😀A
System.out.println("逆转后 codePointAt(1) -> " + Integer.toHexString(sb.codePointAt(1)).toUpperCase());
// => 逆转后 codePointAt(1) -> 1F600
StringBuffer unpaired = new StringBuffer();
unpaired.append('\uDC00').append('\uD800');
unpaired.reverse();
System.out.println("孤立代理逆转后 codePointAt(0) -> "
        + Integer.toHexString(unpaired.codePointAt(0)).toUpperCase() + "（合法代理对）");
// => 孤立代理逆转后 codePointAt(0) -> 10000（合法代理对）

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#reverse}}

## 参见

- {{Jref java.lang.StringBuffer#charAt}}：按 `char` 访问逆转后的字符
- {{Jref java.lang.StringBuffer#codePointAt}}：按码点读取增补字符
- {{Jref java.lang.StringBuffer#replace}}：按区间替换内容
- [`StringBuffer`](../index.md)：这个类型的全部成员
