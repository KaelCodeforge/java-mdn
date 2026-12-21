---
title: indexOf()
compat: java.lang.StringBuilder#indexOf
---

# indexOf()

```java
public int indexOf(String string)
public int indexOf(String string, int fromIndex)
```

## 描述

`StringBuilder` 的 **`indexOf`** 返回指定子串在字符序列中**第一次**出现的起始下标；找不到时返回 `-1`。有两个重载：一个从开头搜索，另一个从指定下标 `fromIndex` 开始搜索。

单参数版本返回满足 `this.toString().startsWith(string, k)` 的最小下标 `k`；双参数版本返回满足 `k >= Math.min(fromIndex, this.length())` 且 `startsWith(string, k)` 的最小下标，两者都不存在时返回 `-1`。`fromIndex` 为负数时按 0 处理，大于等于长度时按长度处理；空串 `""` 在任意位置都匹配，因此不带 `fromIndex` 时返回 0。方法只读取序列，不修改序列内容。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串。</dd>
<dt><code>fromIndex</code></dt>
<dd>开始搜索的下标；为负按 0 处理，超过 <code>length()</code> 按长度处理。</dd>
</dl>

## 返回值

返回 `int`：子串第一次出现的起始下标（从 0 开始）；找不到返回 `-1`。

- `indexOf(String)`：搜索空串 `""` 时返回 `0`。
- `indexOf(String, int)`：搜索空串 `""` 时返回 `Math.min(fromIndex, length())`（`fromIndex` 非负时）；空序列上也是 `0`。

## 示例

**从头查找**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#indexOf-basic -->
```java
{
    StringBuilder sb = new StringBuilder("ababa");
    System.out.println("indexOf(\"ba\") -> " + sb.indexOf("ba"));
// => indexOf("ba") -> 1
    System.out.println("indexOf(\"aba\") -> " + sb.indexOf("aba"));
// => indexOf("aba") -> 0
    System.out.println("indexOf(\"z\") -> " + sb.indexOf("z"));
// => indexOf("z") -> -1
    System.out.println("indexOf(\"\") -> " + sb.indexOf(""));
// => indexOf("") -> 0
    StringBuilder empty = new StringBuilder();
    System.out.println("空串 indexOf(\"\") -> " + empty.indexOf(""));
// => 空串 indexOf("") -> 0
}
```
<!-- /doctest -->

**从指定下标开始查找**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#indexOf-fromIndex -->
```java
{
    StringBuilder sb = new StringBuilder("ababa");
    System.out.println("indexOf(\"ba\", 2) -> " + sb.indexOf("ba", 2));
// => indexOf("ba", 2) -> 3
    System.out.println("indexOf(\"a\", 4) -> " + sb.indexOf("a", 4));
// => indexOf("a", 4) -> 4
    System.out.println("indexOf(\"a\", 10) -> " + sb.indexOf("a", 10));
// => indexOf("a", 10) -> -1
    System.out.println("indexOf(\"a\", -5) -> " + sb.indexOf("a", -5));
// => indexOf("a", -5) -> 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#indexOf-String, java.lang.StringBuilder#indexOf-String-int}}

## 参见

- {{Jref java.lang.StringBuilder#lastIndexOf}}：查找最后一次出现的位置
- {{Jref java.lang.String#charAt}}：按下标取单个字符
- {{Jref java.lang.StringBuilder#reverse}}：反转序列
- [`StringBuilder`](../index.md)：这个类型的全部成员
