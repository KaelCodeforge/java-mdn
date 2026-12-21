---
title: append()
compat: java.lang.Appendable#append
---

# append()

```java
public abstract Appendable append(CharSequence charSequence)
public abstract Appendable append(CharSequence charSequence, int start, int end)
public abstract Appendable append(char character)
```

## 描述

向本 `Appendable` 追加字符序列、字符序列的子序列或单个字符，共 3 个重载：

- `append(CharSequence)`：追加整个字符序列。
- `append(CharSequence, int, int)`：追加该字符序列从 `start` 到 `end`（不含）的子序列。
- `append(char)`：追加单个字符。

三个重载都返回 `Appendable`，实现类通常返回 `this`，所以可以链式调用，例如 `out.append("a").append('b').append("c")`。追加 `null` 的字符序列不会报错，而是追加四个字符 `null`（与 `String.valueOf(null)` 一致）。接口声明了受检异常 `IOException`；`StringBuilder`、`StringBuffer` 等内存实现覆盖时不再声明它，只有 `Writer` 这类可能发生 I/O 错误的实现才需要调用方处理。

## 参数

<dl class="api-list">
<dt><code>charSequence</code></dt>
<dd>要追加的字符序列。为 <code>null</code> 时追加四个字符 <code>"null"</code>。取决于实现类，整个序列不一定都会被追加：例如传入的是 <code>CharBuffer</code> 时，追加范围由它当时的 position 和 limit 决定。</dd>
<dt><code>start</code></dt>
<dd>子序列的起始下标（含），不能为负。</dd>
<dt><code>end</code></dt>
<dd>子序列的结束下标（不含），不能小于 <code>start</code>，也不能超过序列长度（<code>charSequence</code> 为 <code>null</code> 时按四个字符 <code>"null"</code> 计）。</dd>
<dt><code>character</code></dt>
<dd>要追加的单个字符。</dd>
</dl>

## 返回值

返回 `Appendable`，即这个 `Appendable` 的引用（规范原文是 “A reference to this Appendable”）；实现类通常直接返回 `this`，因此链式调用得到的仍是同一个对象。

执行中发生 I/O 错误或下标越界时不返回，直接抛出异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 写入过程发生 I/O 错误 | `IOException`（三个重载都声明；`StringBuilder` 等内存实现覆盖后不声明，永远不会抛） |
| `append(csq, start, end)` 中 `start` 或 `end` 为负，或 `start > end`，或 `end > csq.length()`（`csq` 为 `null` 时长度按 4 计） | `IndexOutOfBoundsException` |

## 示例

**追加字符序列**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-charsequence -->
```java
Appendable buffer = new StringBuilder();
buffer.append((CharSequence) null);
buffer.append("|");
buffer.append("abc");
System.out.println("null 追加成四个字符: " + buffer);
// => null 追加成四个字符: null|abc
```
<!-- /doctest -->

**追加子序列**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-subsequence -->
```java
StringBuilder sb = new StringBuilder();
sb.append("hello world", 6, 11);
System.out.println("截取子序列: " + sb);
// => 截取子序列: world
```
<!-- /doctest -->

`append(csq, start, end)` 等价于先取 `csq.subSequence(start, end)` 再追加，取的是 `[start, end)` 左闭右开区间。

**追加单个字符**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-char -->
```java
StringBuilder sb2 = new StringBuilder("ab");
sb2.append('c');
sb2.append('d');
System.out.println("追加字符: " + sb2);
// => 追加字符: abcd
```
<!-- /doctest -->

**链式调用与返回身份**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-chaining -->
```java
Appendable a = new StringBuilder();
Appendable same = a.append("x").append('y').append("z");
System.out.println("链式结果: " + a + "，返回的是自身: " + (a == same));
// => 链式结果: xyz，返回的是自身: true
```
<!-- /doctest -->

三个重载都返回对象自身，`==` 比较成立。

**下标越界**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-index-out-of-range -->
```java
StringBuilder sb3 = new StringBuilder();
try {
    sb3.append("abc", 2, 1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("start > end 抛出: " + e.getClass().getSimpleName());
// => start > end 抛出: IndexOutOfBoundsException
}
try {
    sb3.append("abc", 0, 4);
} catch (IndexOutOfBoundsException e) {
    System.out.println("end 超过长度抛出: " + e.getClass().getSimpleName());
// => end 超过长度抛出: IndexOutOfBoundsException
}
try {
    sb3.append("abc", -1, 2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("start 为负抛出: " + e.getClass().getSimpleName());
// => start 为负抛出: IndexOutOfBoundsException
}
```
<!-- /doctest -->

三种非法区间都抛 `IndexOutOfBoundsException`，这里是 `StringIndexOutOfBoundsException` 等子类，具体类型与消息随实现而异。

**Writer 实现**

<!-- doctest java/lang/Appendable/AppendableBasics.java#append-writer -->
```java
StringWriter writer = new StringWriter();
writer.append("编号=").append("7").append("，");
writer.append("片段", 0, 2);
System.out.println("StringWriter 结果: " + writer.toString());
// => StringWriter 结果: 编号=7，片段
System.out.println("append 返回的是 writer 自身: " + (writer.append("") == writer));
// => append 返回的是 writer 自身: true
```
<!-- /doctest -->

`StringWriter` 的 `append` 声明了 `IOException`，并使用 `Writer` 返回类型（协变覆盖），因此示例的 `main` 声明了 `throws IOException`。

## 版本兼容性

{{Compat java.lang.Appendable#append-CharSequence, java.lang.Appendable#append-CharSequence-int-int, java.lang.Appendable#append-char}}

## 参见

- [`Appendable`](../index.md) —— 这个接口的全部成员
