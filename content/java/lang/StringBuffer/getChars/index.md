---
title: getChars()
compat: java.lang.StringBuffer#getChars
---

# getChars()

```java
public void getChars(int sourceBegin, int sourceEnd, char[] destination, int destinationBegin)
```

## 描述

`StringBuffer` 的 **`getChars`** 把序列中一段字符复制到目标字符数组里：从下标 `sourceBegin` 开始，到 `sourceEnd - 1` 结束，共复制 `sourceEnd - sourceBegin` 个字符。

被复制的字符写入 `destination` 中从 `destinationBegin` 开始的位置，最后一个字符落在 `destinationBegin + (sourceEnd - sourceBegin) - 1`。复制不会改变 `StringBuffer` 本身的内容；它是把缓冲内容批量搬进 `char[]` 的底层方式。

## 参数

<dl class="api-list">
<dt><code>sourceBegin</code></dt>
<dd>起始复制位置（含），不能为负。</dd>
<dt><code>sourceEnd</code></dt>
<dd>结束复制位置（不含），不能为负，不能大于 <code>length()</code>，也不能小于 <code>sourceBegin</code>。</dd>
<dt><code>destination</code></dt>
<dd>接收字符的目标数组。</dd>
<dt><code>destinationBegin</code></dt>
<dd>写入目标数组的起始偏移，不能为负，且偏移加复制个数不能超过数组长度。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `sourceBegin < 0`、`sourceEnd < 0`、`sourceEnd > length()` 或 `sourceBegin > sourceEnd` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |
| `destinationBegin < 0`，或 `destinationBegin + sourceEnd - sourceBegin > destination.length` | `IndexOutOfBoundsException`（数组复制越界时实际抛出 `ArrayIndexOutOfBoundsException`） |

## 示例

**复制到目标数组及带偏移写入**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#getChars-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello world");
char[] dst = new char[5];
sb.getChars(0, 5, dst, 0);
System.out.println("复制前 5 个 -> " + new String(dst));
// => 复制前 5 个 -> hello
char[] part = new char[7];
Arrays.fill(part, '.');
sb.getChars(6, 11, part, 2);
System.out.println("带偏移复制 -> " + new String(part));
// => 带偏移复制 -> ..world

}
```
<!-- /doctest -->

**源区间越界与目标数组放不下**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#getChars-invalid -->
```java
{
StringBuffer sb = new StringBuffer("hello");
char[] dst = new char[3];
try {
    sb.getChars(-1, 3, dst, 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("srcBegin < 0 -> " + ex.getClass().getSimpleName());
// => srcBegin < 0 -> StringIndexOutOfBoundsException
}
try {
    sb.getChars(4, 2, dst, 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("srcBegin > srcEnd -> " + ex.getClass().getSimpleName());
// => srcBegin > srcEnd -> StringIndexOutOfBoundsException
}
try {
    sb.getChars(0, 5, dst, 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("目标数组放不下 -> " + ex.getClass().getName());
// => 目标数组放不下 -> java.lang.ArrayIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

**目标偏移为负与 srcEnd 超过长度**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#getChars-dstBegin-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.getChars(0, 3, new char[3], -1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("dstBegin < 0 -> " + ex.getClass().getName());
// => dstBegin < 0 -> java.lang.ArrayIndexOutOfBoundsException
}
try {
    sb.getChars(0, 4, new char[10], 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("srcEnd > length() -> " + ex.getClass().getSimpleName());
// => srcEnd > length() -> StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#getChars}}

## 参见

- {{Jref java.lang.StringBuffer#charAt}}：逐个读取字符
- {{Jref java.lang.StringBuffer#subSequence}}：按区间取出新的字符序列
- {{Jref java.lang.StringBuffer#length}}：源区间的上界
- [`StringBuffer`](../index.md)：这个类型的全部成员
