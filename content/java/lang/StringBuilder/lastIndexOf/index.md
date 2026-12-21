---
title: lastIndexOf()
compat: java.lang.StringBuilder#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(String string)
public int lastIndexOf(String string, int fromIndex)
```

## 描述

`StringBuilder` 的 **`lastIndexOf`** 返回指定子串在字符序列中**最后一次**出现的起始下标；找不到时返回 `-1`。有两个重载：一个在整个序列里查找，另一个只在下标不超过 `fromIndex` 的范围内查找。

单参数版本返回满足 `startsWith(string, k)` 的最大下标 `k`；空串 `""` 被认为出现在 `length()` 处，所以空串返回当前长度。双参数版本返回满足 `k <= Math.min(fromIndex, this.length())` 且 `startsWith(string, k)` 的最大下标 `k`；`fromIndex` 为负数时直接返回 `-1`，大于等于长度时按长度处理。方法只读取序列，不修改序列内容。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串。</dd>
<dt><code>fromIndex</code></dt>
<dd>搜索的起始位置上限：只考虑起始下标不大于该值的匹配；为负时找不到；超过 <code>length()</code> 时按长度处理。</dd>
</dl>

## 返回值

返回 `int`：子串最后一次出现的起始下标（从 0 开始）；找不到返回 `-1`。单参数版本查找空串返回 `length()`；双参数版本在 `fromIndex` 为负数时返回 `-1`。

## 示例

**从后往前查找**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#lastIndexOf-basic -->
```java
{
    StringBuilder sb = new StringBuilder("ababa");
    System.out.println("lastIndexOf(\"ba\") -> " + sb.lastIndexOf("ba"));
// => lastIndexOf("ba") -> 3
    System.out.println("lastIndexOf(\"ab\") -> " + sb.lastIndexOf("ab"));
// => lastIndexOf("ab") -> 2
    System.out.println("lastIndexOf(\"z\") -> " + sb.lastIndexOf("z"));
// => lastIndexOf("z") -> -1
    System.out.println("lastIndexOf(\"\") -> " + sb.lastIndexOf(""));
// => lastIndexOf("") -> 5
}
```
<!-- /doctest -->

**限定起始下标上限**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#lastIndexOf-fromIndex -->
```java
{
    StringBuilder sb = new StringBuilder("ababa");
    System.out.println("lastIndexOf(\"ba\", 2) -> " + sb.lastIndexOf("ba", 2));
// => lastIndexOf("ba", 2) -> 1
    System.out.println("lastIndexOf(\"ba\", 0) -> " + sb.lastIndexOf("ba", 0));
// => lastIndexOf("ba", 0) -> -1
    System.out.println("lastIndexOf(\"a\", 100) -> " + sb.lastIndexOf("a", 100));
// => lastIndexOf("a", 100) -> 4
    System.out.println("lastIndexOf(\"a\", -1) -> " + sb.lastIndexOf("a", -1));
// => lastIndexOf("a", -1) -> -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#lastIndexOf-String, java.lang.StringBuilder#lastIndexOf-String-int}}

## 参见

- {{Jref java.lang.StringBuilder#indexOf}}：查找第一次出现的位置
- {{Jref java.lang.String#charAt}}：按下标取单个字符
- [`StringBuilder`](../index.md)：这个类型的全部成员
