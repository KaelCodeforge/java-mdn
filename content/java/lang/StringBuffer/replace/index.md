---
title: replace()
compat: java.lang.StringBuffer#replace
---

# replace()

```java
public StringBuffer replace(int start, int end, String string)
```

## 描述

`StringBuffer` 的 **`replace`** 用指定字符串替换序列中从 `start` 到 `end - 1` 的子串（左闭右开区间）。

替换的子串从 `start` 开始，延伸到下标 `end - 1` 的字符；若 `end` 超出序列末尾，就替换到序列末尾。实现上先删除子串里的字符，再把指定字符串插到 `start` 处；替换后的内容比原区间长时，缓冲区会相应加长。`start == end` 时相当于在 `start` 处插入字符串。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>被替换区间的起始下标（含），不能为负，不能大于 <code>length()</code>，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd>被替换区间的结束下标（不含）。大于 <code>length()</code> 时按 <code>length()</code> 处理。</dd>
<dt><code>string</code></dt>
<dd>用来替换旧内容的新字符串。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），而不是新建的缓冲区；替换后的内容直接反映在原对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start < 0`、`start > length()` 或 `start > end` | `StringIndexOutOfBoundsException` |

## 示例

**替换区间、end 超出末尾与空区间**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#replace-basic -->
```java
{
StringBuffer sb = new StringBuffer("abcdef");
StringBuffer same = sb.replace(1, 4, "XY");
System.out.println("replace(1,4,\"XY\") -> " + sb);
// => replace(1,4,"XY") -> aXYef
System.out.println("返回原对象 -> " + (same == sb));
// => 返回原对象 -> true
StringBuffer sb2 = new StringBuffer("abcdef");
sb2.replace(2, 100, "Z");
System.out.println("end 超过 length -> " + sb2);
// => end 超过 length -> abZ
StringBuffer sb3 = new StringBuffer("abc");
sb3.replace(1, 1, "XY");
System.out.println("空区间即插入 -> " + sb3);
// => 空区间即插入 -> aXYbc

}
```
<!-- /doctest -->

**非法区间抛异常，失败时内容不变**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#replace-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.replace(-1, 2, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start < 0 -> " + ex.getClass().getName());
// => start < 0 -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.replace(2, 1, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> StringIndexOutOfBoundsException
}
try {
    sb.replace(4, 5, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > length -> " + ex.getClass().getSimpleName());
// => start > length -> StringIndexOutOfBoundsException
}
System.out.println("失败后不变 -> " + sb);
// => 失败后不变 -> abc

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#replace}}

## 参见

- {{Jref java.lang.StringBuffer#delete}}：只删除不插入
- {{Jref java.lang.StringBuffer#insert}}：在指定位置插入内容
- {{Jref java.lang.StringBuffer#setCharAt}}：替换单个字符
- [`StringBuffer`](../index.md)：这个类型的全部成员
