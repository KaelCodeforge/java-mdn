---
title: subSequence()
compat: java.lang.StringBuffer#subSequence
---

# subSequence()

```java
public CharSequence subSequence(int start, int end)
```

## 描述

`StringBuffer` 的 **`subSequence`** 返回当前序列的一个子序列：从 `start`（含）到 `end`（不含）的字符组成的新字符序列。调用 `sb.subSequence(start, end)` 的行为与 `sb.substring(start, end)` 完全相同，它存在是为了让 `StringBuffer` 实现 `CharSequence` 接口。

返回的是**新的**字符序列（实际类型是 `String`），不是原缓冲区的视图：之后再修改 `StringBuffer` 的内容，已经取出的子序列不会跟着变化。

`start` 或 `end` 为负、`end` 大于 `length()`、或 `start` 大于 `end` 时抛 `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`）。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>子序列的起始下标（含），不能为负，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd>子序列的结束下标（不含），不能为负，不能大于 <code>length()</code>，也不能小于 <code>start</code>。</dd>
</dl>

## 返回值

返回 `CharSequence`：由 `[start, end)` 范围内字符组成的新序列，长度为 `end - start`；与 `substring(start, end)` 等价，不会修改原 `StringBuffer`，实际类型是 `String`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start < 0`、`end < 0`、`end > length()` 或 `start > end` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**取出子序列且不随原缓冲区变化**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#subSequence-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello world");
CharSequence sub = sb.subSequence(0, 5);
System.out.println("subSequence(0,5) -> " + sub);
// => subSequence(0,5) -> hello
System.out.println("subSequence(6,11) -> " + sb.subSequence(6, 11));
// => subSequence(6,11) -> world
sb.setCharAt(0, 'H');
System.out.println("修改原缓冲后再看摘出来的序列 -> " + sub);
// => 修改原缓冲后再看摘出来的序列 -> hello
System.out.println("原缓冲 -> " + sb);
// => 原缓冲 -> Hello world

}
```
<!-- /doctest -->

**非法范围**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#subSequence-invalid -->
```java
{
StringBuffer sb = new StringBuffer("hello");
try {
    sb.subSequence(-1, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start < 0 -> " + ex.getClass().getName());
// => start < 0 -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.subSequence(2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> StringIndexOutOfBoundsException
}
try {
    sb.subSequence(0, 6);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("end > length -> " + ex.getClass().getSimpleName());
// => end > length -> StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#subSequence}}

## 参见

- {{Jref java.lang.StringBuffer#getChars}}：把区间复制进 `char[]`
- {{Jref java.lang.StringBuffer#delete}}：删除区间
- {{Jref java.lang.StringBuffer#length}}：序列长度
- [`StringBuffer`](../index.md)：这个类型的全部成员
