---
title: subSequence()
compat: java.lang.CharSequence#subSequence
---

# subSequence()

```java
public abstract CharSequence subSequence(int start, int end)
```

## 描述

返回本序列的一个子序列，范围从 `start` 到 `end`（不含 `end`）。子序列以下标 `start` 处的 `char` 开头，以下标 `end - 1` 处的 `char` 结尾；返回序列的长度（以 `char` 计）为 `end - start`，因此当 `start == end` 时返回一个空序列。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>起始下标（包含）。</dd>
<dt><code>end</code></dt>
<dd>结束下标（不包含）。</dd>
</dl>

## 返回值

返回 `CharSequence`，即本序列的子序列：第一个 `char` 来自下标 `start`，最后一个 `char` 来自下标 `end - 1`。返回序列的 `char` 长度恰好是 `end - start`，所以 `start == end` 时返回空序列。

返回对象的实际类型由实现决定：`String` 的 `subSequence` 返回 `String`，其他实现可能返回自己的视图或新对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start` 或 `end` 为负数 | `IndexOutOfBoundsException` |
| `end` 大于 `length()` | `IndexOutOfBoundsException` |
| `start` 大于 `end` | `IndexOutOfBoundsException` |

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#subSequence-basic -->
```java
CharSequence subCs = "hello";
CharSequence sub = subCs.subSequence(1, 4);
System.out.println("subSequence(1, 4) -> '" + sub + "'，类型 -> " + sub.getClass().getSimpleName());
// => subSequence(1, 4) -> 'ell'，类型 -> String
CharSequence subEmpty = subCs.subSequence(2, 2);
System.out.println("start == end -> '" + subEmpty + "'，length() -> " + subEmpty.length());
// => start == end -> ''，length() -> 0
System.out.println("subSequence(0, length()) -> " + subCs.subSequence(0, subCs.length()));
// => subSequence(0, length()) -> hello
CharSequence subFromBuilder = new StringBuilder("abcdef").subSequence(2, 5);
System.out.println("StringBuilder subSequence(2, 5) -> " + subFromBuilder);
// => StringBuilder subSequence(2, 5) -> cde
try {
    subCs.subSequence(-1, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start < 0 -> " + ex.getClass().getName());
// => start < 0 -> java.lang.StringIndexOutOfBoundsException
}
try {
    subCs.subSequence(0, 6);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("end > length() -> " + ex.getClass().getName());
// => end > length() -> java.lang.StringIndexOutOfBoundsException
}
try {
    subCs.subSequence(3, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getName());
// => start > end -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#subSequence}}

## 参见

- {{Jref java.lang.CharSequence#charAt}} —— 取单个 `char`
- {{Jref java.lang.CharSequence#length}} —— `end` 的上限是 `length()`
- {{Jref java.lang.CharSequence#toString}} —— 把子序列转成 `String`
- [`CharSequence`](../index.md) —— 这个接口的全部成员
