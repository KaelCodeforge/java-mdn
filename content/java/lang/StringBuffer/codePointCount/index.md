---
title: codePointCount()
compat: java.lang.StringBuffer#codePointCount
---

# codePointCount()

```java
public int codePointCount(int beginIndex, int endIndex)
```

## 描述

`StringBuffer` 的 **`codePointCount`** 返回指定文本范围内 Unicode 码点的个数。文本范围从 `beginIndex` 开始，到下标 `endIndex - 1` 的 `char` 结束，即以 `char` 计的长度是 `endIndex - beginIndex`。

范围里的未配对代理（unpaired surrogate）各自算作一个码点；配成对的代理对（增补字符）算作一个码点。因此对含 emoji 等增补字符的序列，`codePointCount` 的结果可能小于 `endIndex - beginIndex`。

## 参数

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>文本范围的起始下标（含），不能为负。</dd>
<dt><code>endIndex</code></dt>
<dd>文本范围的结束下标（不含），不能大于 <code>length()</code>，也不能小于 <code>beginIndex</code>。</dd>
</dl>

## 返回值

返回 `int`：该文本范围内的 Unicode 码点个数。空范围（`beginIndex == endIndex`）返回 `0`。参数越界或顺序颠倒时抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `beginIndex < 0`、`endIndex > length()` 或 `beginIndex > endIndex` | `IndexOutOfBoundsException` |

## 示例

**char 长度与码点数的差别**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointCount-basic -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("length -> " + sb.length());
// => length -> 4
System.out.println("codePointCount(0, length) -> " + sb.codePointCount(0, sb.length()));
// => codePointCount(0, length) -> 3
System.out.println("codePointCount(0, 1) -> " + sb.codePointCount(0, 1));
// => codePointCount(0, 1) -> 1
System.out.println("codePointCount(1, 3) -> " + sb.codePointCount(1, 3));
// => codePointCount(1, 3) -> 1
System.out.println("codePointCount(0, 3) -> " + sb.codePointCount(0, 3));
// => codePointCount(0, 3) -> 2
System.out.println("空区间 -> " + sb.codePointCount(2, 2));
// => 空区间 -> 0

}
```
<!-- /doctest -->

**未配对代理各算一个码点**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointCount-unpaired -->
```java
{
StringBuffer unpaired = new StringBuffer("A").append('\uDE00').append("B");
System.out.println("length -> " + unpaired.length());
// => length -> 3
System.out.println("codePointCount(0, length) -> " + unpaired.codePointCount(0, unpaired.length()));
// => codePointCount(0, length) -> 3

}
```
<!-- /doctest -->

**非法范围**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointCount-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.codePointCount(-1, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("beginIndex < 0 -> " + ex.getClass().getName());
// => beginIndex < 0 -> java.lang.IndexOutOfBoundsException
}
try {
    sb.codePointCount(2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("beginIndex > endIndex -> " + ex.getClass().getSimpleName());
// => beginIndex > endIndex -> IndexOutOfBoundsException
}
try {
    sb.codePointCount(0, 4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("endIndex > length -> " + ex.getClass().getSimpleName());
// => endIndex > length -> IndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#codePointCount}}

## 参见

- {{Jref java.lang.StringBuffer#offsetByCodePoints}}：按码点数移动下标
- {{Jref java.lang.StringBuffer#length}}：按 `char` 计的长度
- {{Jref java.lang.StringBuffer#codePointAt}}：读取单个码点
- [`StringBuffer`](../index.md)：这个类型的全部成员
