---
title: appendCodePoint()
compat: java.lang.StringBuffer#appendCodePoint
---

# appendCodePoint()

```java
public StringBuffer appendCodePoint(int codePoint)
```

## 描述

`StringBuffer` 的 **`appendCodePoint`** 把一个 Unicode 码点（`int`）追加到序列末尾。码点在基本多文种平面（BMP）内时追加一个 `char`，增补码点时追加对应的代理对，因此序列长度增加 `Character.charCount(codePoint)`（1 或 2）。

整体效果等同于先用 `Character.toChars(codePoint)` 把码点转成 `char[]`，再调用 `append(char[])`。例如 `appendCodePoint(0x1F600)` 会追加一个由高、低代理两个 `char` 组成的表情符号，`length()` 增加 2。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要追加的 Unicode 码点，合法范围是 <code>0</code> 到 <code>0x10FFFF</code>。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），支持链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `codePoint` 不是合法的 Unicode 码点（小于 0 或大于 `0x10FFFF`） | `IllegalArgumentException` |

抛出异常时序列内容不变。

## 示例

**BMP 码点与增补码点**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#appendCodePoint-basic -->
```java
{
StringBuffer sb = new StringBuffer("A");
StringBuffer same = sb.appendCodePoint(0x1F600);
System.out.println("内容 -> " + sb);
// => 内容 -> A😀
System.out.println("length -> " + sb.length() + "，返回原对象 -> " + (same == sb));
// => length -> 3，返回原对象 -> true
System.out.println("codePointAt(1) -> " + sb.codePointAt(1));
// => codePointAt(1) -> 128512
StringBuffer bmp = new StringBuffer();
bmp.appendCodePoint('中');
System.out.println("BMP 码点 length -> " + bmp.length() + "，内容 -> " + bmp);
// => BMP 码点 length -> 1，内容 -> 中

}
```
<!-- /doctest -->

**非法码点抛 IllegalArgumentException**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#appendCodePoint-invalid -->
```java
{
StringBuffer sb = new StringBuffer("x");
try {
    sb.appendCodePoint(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("-1 -> " + ex.getClass().getSimpleName());
// => -1 -> IllegalArgumentException
}
try {
    sb.appendCodePoint(0x110000);
} catch (IllegalArgumentException ex) {
    System.out.println("0x110000 -> " + ex.getClass().getSimpleName());
// => 0x110000 -> IllegalArgumentException
}
System.out.println("失败后内容不变 -> " + sb);
// => 失败后内容不变 -> x

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#appendCodePoint}}

## 参见

- {{Jref java.lang.StringBuffer#append-char}}：按 `char` 追加单个 UTF-16 代码单元
- {{Jref java.lang.StringBuffer#codePointAt}}：读回指定下标的码点
- {{Jref java.lang.StringBuffer#length}}：增补码点会让长度增加 2
- [`StringBuffer`](../index.md)：这个类型的全部成员
