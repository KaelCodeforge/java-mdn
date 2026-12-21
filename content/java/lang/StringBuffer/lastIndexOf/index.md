---
title: lastIndexOf()
compat: java.lang.StringBuffer#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(String string)
public int lastIndexOf(String string, int fromIndex)
```

## 描述

`StringBuffer` 的 **`lastIndexOf`** 在序列中从后向前查找指定子串最后一次出现的位置，返回该子串第一个字符的下标；找不到返回 `-1`。它有两个重载：单参数版本从末尾开始找，双参数版本从 `fromIndex` 向前找。不返回子串本身；要从前往后找第一次出现的位置，见 {{Jref java.lang.StringBuffer#indexOf-String}}。

单参数版本返回最大的 `k`，使得 `this.toString().startsWith(string, k)` 为 `true`。空串 `""` 最靠右的出现位置被规定为 `this.length()`，所以 `lastIndexOf("")` 返回 `length()`。双参数版本返回最大的 `k`，满足 `k <= Math.min(fromIndex, this.length())` 且 `this.toString().startsWith(string, k)`；没有这样的 `k` 时返回 `-1`（`fromIndex` 为负数时也返回 `-1`）。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>fromIndex</code></dt>
<dd>从该下标开始向前查找（查找位置不能超过它）。大于 <code>length()</code> 时按 <code>length()</code> 处理；为负数时返回 <code>-1</code>。</dd>
</dl>

## 返回值

返回 `int`：子串最后一次出现的下标（从 0 开始）；找不到返回 `-1`。空串返回 `length()` 或不超过 `fromIndex` 的相应位置。两个重载返回值含义相同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

**从后向前查找与限制起点**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#lastIndexOf-basic -->
```java
{
StringBuffer sb = new StringBuffer("banana");
System.out.println("lastIndexOf(\"an\") -> " + sb.lastIndexOf("an"));
// => lastIndexOf("an") -> 3
System.out.println("lastIndexOf(\"a\") -> " + sb.lastIndexOf("a"));
// => lastIndexOf("a") -> 5
System.out.println("lastIndexOf(\"a\", 4) -> " + sb.lastIndexOf("a", 4));
// => lastIndexOf("a", 4) -> 3
System.out.println("lastIndexOf(\"a\", 100) -> " + sb.lastIndexOf("a", 100));
// => lastIndexOf("a", 100) -> 5
System.out.println("lastIndexOf(\"z\") -> " + sb.lastIndexOf("z"));
// => lastIndexOf("z") -> -1
System.out.println("lastIndexOf(\"\") -> " + sb.lastIndexOf(""));
// => lastIndexOf("") -> 6

}
```
<!-- /doctest -->

**空串与负起点**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#lastIndexOf-empty -->
```java
{
StringBuffer sb = new StringBuffer("abc");
System.out.println("lastIndexOf(\"\", 2) -> " + sb.lastIndexOf("", 2));
// => lastIndexOf("", 2) -> 2
System.out.println("lastIndexOf(\"\", 10) -> " + sb.lastIndexOf("", 10));
// => lastIndexOf("", 10) -> 3
System.out.println("lastIndexOf(\"\", -1) -> " + sb.lastIndexOf("", -1));
// => lastIndexOf("", -1) -> -1
System.out.println("lastIndexOf(\"a\", -1) -> " + sb.lastIndexOf("a", -1));
// => lastIndexOf("a", -1) -> -1

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#lastIndexOf-String, java.lang.StringBuffer#lastIndexOf-String-int}}

## 参见

- {{Jref java.lang.StringBuffer#indexOf-String}}：从前往后查找
- {{Jref java.lang.StringBuffer#charAt}}：查看找到位置上的字符
- {{Jref java.lang.StringBuffer#length}}：序列长度
- [`StringBuffer`](../index.md)：这个类型的全部成员
