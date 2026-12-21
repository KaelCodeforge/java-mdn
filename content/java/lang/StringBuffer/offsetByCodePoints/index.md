---
title: offsetByCodePoints()
compat: java.lang.StringBuffer#offsetByCodePoints
---

# offsetByCodePoints()

```java
public int offsetByCodePoints(int index, int codePointOffset)
```

## 描述

`StringBuffer` 的 **`offsetByCodePoints`** 返回序列中从给定下标 `index` 移动 `codePointOffset` 个码点之后的新下标。下标按 `char`（代码单元）计，移动量按 Unicode 码点计。

`index` 与 `codePointOffset` 之间的文本范围里，未配对的代理各自算作一个码点。`codePointOffset` 为正表示向后（向序列末尾）移动，为负表示向前（向序列开头）移动，为 0 时返回 `index`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>被偏移的起始下标（按 <code>char</code> 计），范围是 <code>0</code> 到 <code>length()</code>。</dd>
<dt><code>codePointOffset</code></dt>
<dd>移动的码点个数；正数向后移动，负数向前移动。</dd>
</dl>

## 返回值

返回 `int`：偏移后的新下标（按 `char` 计）。由于增补字符占两个 `char`，跨过增补字符时新下标会比按 `codePointOffset` 直接相加大 1。若 `index` 越界，或向前/向后可用的码点数不足以完成这次偏移，抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > length()` | `IndexOutOfBoundsException` |
| `codePointOffset` 为正，且从 `index` 开始到末尾的码点数少于 `codePointOffset` | `IndexOutOfBoundsException` |
| `codePointOffset` 为负，且 `index` 之前的码点数少于 `codePointOffset` 的绝对值 | `IndexOutOfBoundsException` |

## 示例

**双向按码点移动下标**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#offsetByCodePoints-basic -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("length -> " + sb.length());
// => length -> 4
System.out.println("offsetByCodePoints(0, 1) -> " + sb.offsetByCodePoints(0, 1));
// => offsetByCodePoints(0, 1) -> 1
System.out.println("offsetByCodePoints(0, 2) -> " + sb.offsetByCodePoints(0, 2));
// => offsetByCodePoints(0, 2) -> 3
System.out.println("offsetByCodePoints(0, 3) -> " + sb.offsetByCodePoints(0, 3));
// => offsetByCodePoints(0, 3) -> 4
System.out.println("从 3 回退 1 个码点 -> " + sb.offsetByCodePoints(3, -1));
// => 从 3 回退 1 个码点 -> 1
System.out.println("从末尾回退 3 个码点 -> " + sb.offsetByCodePoints(4, -3));
// => 从末尾回退 3 个码点 -> 0
System.out.println("偏移 0 原样返回 -> " + sb.offsetByCodePoints(1, 0));
// => 偏移 0 原样返回 -> 1

}
```
<!-- /doctest -->

**越界情况**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#offsetByCodePoints-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.offsetByCodePoints(-1, 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index < 0 -> " + ex.getClass().getName());
// => index < 0 -> java.lang.IndexOutOfBoundsException
}
try {
    sb.offsetByCodePoints(4, 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index > length -> " + ex.getClass().getSimpleName());
// => index > length -> IndexOutOfBoundsException
}
try {
    sb.offsetByCodePoints(0, 4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("向前超出 -> " + ex.getClass().getSimpleName());
// => 向前超出 -> IndexOutOfBoundsException
}
try {
    sb.offsetByCodePoints(3, -4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("向后超出 -> " + ex.getClass().getSimpleName());
// => 向后超出 -> IndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#offsetByCodePoints}}

## 参见

- {{Jref java.lang.StringBuffer#codePointCount}}：统计范围内的码点数
- {{Jref java.lang.StringBuffer#codePointAt}}：读取指定下标的码点
- {{Jref java.lang.StringBuffer#length}}：按 `char` 计的长度
- [`StringBuffer`](../index.md)：这个类型的全部成员
