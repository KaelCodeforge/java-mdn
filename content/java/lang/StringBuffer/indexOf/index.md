---
title: indexOf()
compat: java.lang.StringBuffer#indexOf
---

# indexOf()

```java
public int indexOf(String string)
public int indexOf(String string, int fromIndex)
```

## 描述

`StringBuffer` 的 **`indexOf`** 在序列中从前向后查找指定子串首次出现的位置，返回子串第一个字符的下标；找不到返回 `-1`。它有两个重载：单参数版本从下标 0 开始找，双参数版本从 `fromIndex` 开始找。返回的是第一个字符的位置，不是结束位置，也不返回子串本身；要从后往前找最近一次出现的位置，见 {{Jref java.lang.StringBuffer#lastIndexOf-String}}。

单参数版本返回最小的 `k`，使得 `this.toString().startsWith(string, k)` 为 `true`。双参数版本返回最小的 `k`，满足 `k >= Math.min(fromIndex, this.length())` 且 `this.toString().startsWith(string, k)`；不存在这样的 `k` 时返回 `-1`。空串 `""` 在任何位置都算匹配，所以 `indexOf("")` 返回 `0`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>fromIndex</code></dt>
<dd>开始查找的下标（含）。为负数时等同于从 0 开始；大于等于 <code>length()</code> 时，非空子串直接返回 <code>-1</code>。</dd>
</dl>

## 返回值

返回 `int`：子串首次出现的下标（从 0 开始）；找不到返回 `-1`。两个重载返回值含义相同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

**从头查找与指定起点查找**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#indexOf-basic -->
```java
{
StringBuffer sb = new StringBuffer("banana");
System.out.println("indexOf(\"an\") -> " + sb.indexOf("an"));
// => indexOf("an") -> 1
System.out.println("indexOf(\"an\", 2) -> " + sb.indexOf("an", 2));
// => indexOf("an", 2) -> 3
System.out.println("indexOf(\"z\") -> " + sb.indexOf("z"));
// => indexOf("z") -> -1
System.out.println("indexOf(\"\") -> " + sb.indexOf(""));
// => indexOf("") -> 0
System.out.println("indexOf(\"a\", 100) -> " + sb.indexOf("a", 100));
// => indexOf("a", 100) -> -1
System.out.println("indexOf(\"a\", -5) -> " + sb.indexOf("a", -5));
// => indexOf("a", -5) -> 1

}
```
<!-- /doctest -->

**空串、超出末尾的起点与 null 子串**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#indexOf-empty -->
```java
{
StringBuffer sb = new StringBuffer("abc");
System.out.println("indexOf(\"\", 2) -> " + sb.indexOf("", 2));
// => indexOf("", 2) -> 2
System.out.println("indexOf(\"\", 10) -> " + sb.indexOf("", 10));
// => indexOf("", 10) -> 3
try {
    sb.indexOf(null);
} catch (NullPointerException ex) {
    System.out.println("null 子串 -> " + ex.getClass().getSimpleName());
// => null 子串 -> NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#indexOf-String, java.lang.StringBuffer#indexOf-String-int}}

## 参见

- {{Jref java.lang.StringBuffer#lastIndexOf-String}}：从后往前查找
- {{Jref java.lang.StringBuffer#charAt}}：查看找到位置上的字符
- {{Jref java.lang.StringBuffer#length}}：序列长度
- [`StringBuffer`](../index.md)：这个类型的全部成员
