---
title: insert()
compat: java.lang.StringBuffer#insert
---

# insert()

```java
public StringBuffer insert(int destinationOffset, CharSequence charSequence)
public StringBuffer insert(int destinationOffset, CharSequence charSequence, int start, int end)
public StringBuffer insert(int offset, Object object)
public StringBuffer insert(int offset, String string)
public StringBuffer insert(int offset, boolean value)
public StringBuffer insert(int offset, char character)
public StringBuffer insert(int offset, char[] string)
public StringBuffer insert(int index, char[] string, int offset, int length)
public StringBuffer insert(int offset, double value)
public StringBuffer insert(int offset, float value)
public StringBuffer insert(int offset, int value)
public StringBuffer insert(int offset, long value)
```

## 描述

`StringBuffer` 的 **`insert`** 把第二个参数转成字符串或字符序列，插入到指定的 `offset` 位置，原来在该位置及其后的字符整体后移；共 12 个重载，覆盖基本类型、`Object`、`String`、`char[]` 与 `CharSequence`。所有重载返回的都是**当前这个** `StringBuffer` 对象本身，可链式调用。插入失败抛出异常时，原序列保持不变。

`offset` 必须大于等于 0，且小于等于当前 `length()`（等于 `length()` 时相当于追加到末尾）。插入后序列变长，长度增加插入内容的长度：`char[]` 切片重载增加 `length` 个字符，`CharSequence` 子序列重载增加 `end - start` 个字符。各重载的取值规则：

| 参数类型 | 插入的内容 |
|---|---|
| `boolean` / `char` / `int` / `long` / `float` / `double` | 对应的字符串表示；`char` 直接插入该字符 |
| `String` / `Object` | 字符串本身；`Object` 先经 `String.valueOf(object)` 转换 |
| `char[]` | 数组中的字符；带 `offset`、`length` 的重载只插入 `string[offset .. offset+length)` 这一段 |
| `CharSequence` | 整个序列，等价于 `insert(destinationOffset, charSequence, 0, charSequence.length())`；带 `start`、`end` 时只插入子序列 `[start, end)` |

插入后新序列中字符的对应关系：

- `insert(int offset, String string)`：新序列中下标 `k` 的字符，当 `k < offset` 时是旧序列中下标 `k` 的字符；当 `offset <= k < offset + string.length()` 时是 `string` 中下标 `k - offset` 的字符；当 `k >= offset + string.length()` 时是旧序列中下标 `k - string.length()` 的字符。
- `insert(int destinationOffset, CharSequence charSequence, int start, int end)`：新序列中下标 `k` 的字符，当 `k < destinationOffset` 时是旧序列中下标 `k` 的字符；当 `destinationOffset <= k < destinationOffset + end - start` 时是 `charSequence` 中下标 `k + start - destinationOffset` 的字符；当 `k >= destinationOffset + end - start` 时是旧序列中下标 `k - (end - start)` 的字符。

`String`、`Object`、`CharSequence` 传 `null` 时插入四个字符 `"null"`（`insert(int, char[], int, int)` 的数组参数为 `null` 则抛 `NullPointerException`）。像 `insert(int, CharSequence, int, int)` 这种 `CharSequence` 重载在 `null` 时把参数当成内容为 `"null"` 的四字符序列，再按 `start`、`end` 取子序列。

## 参数

<dl class="api-list">
<dt><code>destinationOffset</code></dt>
<dd><code>CharSequence</code> 重载的插入位置，必须满足 <code>0 &lt;= destinationOffset &lt;= length()</code>。</dd>
<dt><code>charSequence</code></dt>
<dd>要插入的 <code>CharSequence</code>；为 <code>null</code> 时按 <code>"null"</code> 处理。</dd>
<dt><code>start</code></dt>
<dd><code>CharSequence</code> 子序列的起始下标（含），不能为负，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd><code>CharSequence</code> 子序列的结束下标（不含），不能为负，也不能大于 <code>charSequence.length()</code>。</dd>
<dt><code>offset</code></dt>
<dd>插入位置，范围是 <code>0</code> 到 <code>length()</code>；在 <code>insert(int, char[], int, int)</code> 中它表示源数组里要插入子数组的起始下标。</dd>
<dt><code>object</code></dt>
<dd>要插入的对象，效果等同于插入 <code>String.valueOf(object)</code>。</dd>
<dt><code>string</code></dt>
<dd>要插入的字符串（为 <code>null</code> 时插入 <code>"null"</code>），或要插入的字符数组。</dd>
<dt><code>value</code></dt>
<dd>要插入的数值（<code>boolean</code>、<code>int</code>、<code>long</code>、<code>float</code> 或 <code>double</code>），按对应的字符串形式插入。</dd>
<dt><code>character</code></dt>
<dd>要插入的单个字符。</dd>
<dt><code>index</code></dt>
<dd><code>insert(int, char[], int, int)</code> 中在序列里的插入位置，范围是 <code>0</code> 到 <code>length()</code>。</dd>
<dt><code>length</code></dt>
<dd><code>insert(int, char[], int, int)</code> 中要插入的字符个数，不能为负，且 <code>offset + length</code> 不能超过数组长度。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），而不是新建的缓冲区；插入后的内容直接反映在原对象上。12 个重载的返回值含义完全相同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `String`、`Object`、`boolean`、`int`、`long`、`float`、`double`、`char[]` 等重载中 `offset < 0` 或 `offset > length()` | `StringIndexOutOfBoundsException` |
| `CharSequence` 重载中 `destinationOffset` 非法，或 `start < 0`、`end < 0`、`start > end`、`end > charSequence.length()` | `IndexOutOfBoundsException` |
| `insert(int, char)` 中 `offset` 非法 | `IndexOutOfBoundsException`（底层数组复制越界时实际抛出 `ArrayIndexOutOfBoundsException`） |
| `insert(int, char[], int, int)` 中 `index` 非法，或 `offset < 0`、`length < 0`、`offset + length > string.length` | `StringIndexOutOfBoundsException` |
| 字符数组参数为 `null` | `NullPointerException` |

## 示例

**基本插入与返回原对象**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#insert-basic -->
```java
{
StringBuffer sb = new StringBuffer("start");
StringBuffer same = sb.insert(5, "le");
System.out.println("insert(5, \"le\") -> " + sb);
// => insert(5, "le") -> startle
System.out.println("返回原对象 -> " + (same == sb));
// => 返回原对象 -> true
sb.insert(0, '[').insert(sb.length(), ']');
System.out.println("插到头尾 -> " + sb);
// => 插到头尾 -> [startle]

}
```
<!-- /doctest -->

**插入各种类型**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#insert-types -->
```java
{
StringBuffer sb = new StringBuffer("abc");
sb.insert(1, 42);
System.out.println("插入 int -> " + sb);
// => 插入 int -> a42bc
sb.insert(0, true);
System.out.println("插入 boolean -> " + sb);
// => 插入 boolean -> truea42bc
sb.insert(sb.length(), 3.5d);
System.out.println("插入 double -> " + sb);
// => 插入 double -> truea42bc3.5
sb.insert(0, new char[] {'X', 'Y'});
System.out.println("插入 char[] -> " + sb);
// => 插入 char[] -> XYtruea42bc3.5

}
```
<!-- /doctest -->

**插入数组切片与 CharSequence 子序列**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#insert-slice -->
```java
{
StringBuffer sb = new StringBuffer("ab");
sb.insert(1, new char[] {'1', '2', '3', '4'}, 1, 2);
System.out.println("插入 char[] 切片 -> " + sb);
// => 插入 char[] 切片 -> a23b
sb.insert(sb.length(), new StringBuilder("hello"), 1, 3);
System.out.println("插入 CharSequence 子序列 -> " + sb);
// => 插入 CharSequence 子序列 -> a23bel

}
```
<!-- /doctest -->

**插入 null 的规则**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#insert-null -->
```java
{
StringBuffer sb = new StringBuffer("ab");
sb.insert(1, (String) null);
System.out.println("插入 null 字符串 -> " + sb);
// => 插入 null 字符串 -> anullb
sb.insert(0, (Object) null);
System.out.println("插入 null 对象 -> " + sb);
// => 插入 null 对象 -> nullanullb
sb.insert(sb.length(), (CharSequence) null);
System.out.println("插入 null CharSequence -> " + sb);
// => 插入 null CharSequence -> nullanullbnull
sb.insert(0, (CharSequence) null, 0, 2);
System.out.println("null 按 \"null\" 取前两个 -> " + sb);
// => null 按 "null" 取前两个 -> nunullanullbnull

}
```
<!-- /doctest -->

**非法位置与越界**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#insert-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.insert(4, "x");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offset > length -> " + ex.getClass().getName());
// => offset > length -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.insert(-1, 'x');
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offset < 0 -> " + ex.getClass().getName());
// => offset < 0 -> java.lang.ArrayIndexOutOfBoundsException
}
try {
    sb.insert(0, "hello", 3, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> IndexOutOfBoundsException
}
try {
    sb.insert(0, new char[] {'a', 'b'}, 1, 5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("char[] 切片越界 -> " + ex.getClass().getName());
// => char[] 切片越界 -> java.lang.StringIndexOutOfBoundsException
}
System.out.println("失败后不变 -> " + sb);
// => 失败后不变 -> abc

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#insert-int-CharSequence, java.lang.StringBuffer#insert-int-CharSequence-int-int, java.lang.StringBuffer#insert-int-Object, java.lang.StringBuffer#insert-int-String, java.lang.StringBuffer#insert-int-boolean, java.lang.StringBuffer#insert-int-char, java.lang.StringBuffer#insert-int-char-2, java.lang.StringBuffer#insert-int-char-int-int, java.lang.StringBuffer#insert-int-double, java.lang.StringBuffer#insert-int-float, java.lang.StringBuffer#insert-int-int, java.lang.StringBuffer#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuffer#append}}：总是在末尾追加
- {{Jref java.lang.StringBuffer#delete}}：删除一段字符
- {{Jref java.lang.StringBuffer#replace}}：替换一段字符
- [`StringBuffer`](../index.md)：这个类型的全部成员
