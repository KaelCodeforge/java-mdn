---
title: insert()
compat: java.lang.StringBuilder#insert
---

# insert()

```java
public StringBuilder insert(int destinationOffset, CharSequence charSequence)
public StringBuilder insert(int destinationOffset, CharSequence charSequence, int start, int end)
public StringBuilder insert(int offset, Object object)
public StringBuilder insert(int offset, String string)
public StringBuilder insert(int offset, boolean value)
public StringBuilder insert(int offset, char character)
public StringBuilder insert(int offset, char[] string)
public StringBuilder insert(int index, char[] string, int offset, int length)
public StringBuilder insert(int offset, double value)
public StringBuilder insert(int offset, float value)
public StringBuilder insert(int offset, int value)
public StringBuilder insert(int offset, long value)
```

## 描述

`StringBuilder` 的 **`insert`** 把指定数据转成字符串后插入到字符序列的指定偏移处，原来该位置及其后面的字符整体后移。共有 12 个重载，接受 `int`、`long`、`float`、`double`、`boolean`、`char`、`char[]`、`String`、`Object` 与 `CharSequence` 等类型，返回当前对象本身，可链式调用。

插入位置 `offset` 的合法范围是 `0` 到 `length()`（含）：`0` 表示插到最前面，`length()` 等价于 `append`。各重载的转换规则：

| 参数类型 | 插入的内容 |
|---|---|
| `boolean` | `String.valueOf(boolean)`，即 `"true"` 或 `"false"` |
| `char` | 该字符本身，长度增加 1 |
| `int`、`long`、`float`、`double` | 对应的十进制字符串表示 |
| `char[]` | 数组字符按顺序插入；带 `offset`、`length` 时只插入 `string[offset .. offset+length)` 这一段 |
| `String`、`Object` | 字符按顺序插入；`Object` 先经 `String.valueOf(object)` 转成字符串 |
| `CharSequence` | 字符按顺序插入；带 `start`、`end` 时插入子序列 `[start, end)`，等价于 `insert(dstOffset, s, 0, s.length())` |

同 `append` 一样，传入 `null` 的 `String`、`CharSequence`、`Object` 会插入四个字符 `"null"`；而 `char[]` 参数为 `null` 会抛出 `NullPointerException`。

各重载的官方行为说明：

- `insert(int, CharSequence)`：把 `charSequence` 的字符按顺序插入到 `destinationOffset` 处，原来位于该位置及其后的字符整体后移，序列长度增加 `charSequence` 的长度；其结果与调用 `insert(destinationOffset, charSequence, 0, charSequence.length())` 完全相同。`charSequence` 为 `null` 时插入四个字符 `"null"`。
- `insert(int, CharSequence, int, int)`：插入由 `start`、`end` 指定的子序列，原来位于目标位置及其后的字符整体后移，序列长度增加 `end - start`。插入后本序列下标 `k` 处的字符为：若 `k < dstOffset`，是原序列下标 `k` 处的字符；若 `dstOffset <= k < dstOffset + end - start`，是 `charSequence` 下标 `k + start - dstOffset` 处的字符；若 `k >= dstOffset + end - start`，是原序列下标 `k - (end - start)` 处的字符。`charSequence` 为 `null` 时，按它包含四个字符 `"null"` 来插入。
- `insert(int, String)`：若 `str` 为 `null`，插入四个字符 `"null"`。插入后新序列下标 `k` 处的字符为：若 `k < offset`，是旧序列下标 `k` 处的字符；若 `offset <= k < offset + str.length()`，是 `str` 下标 `k - offset` 处的字符；若 `k >= offset + str.length()`，是旧序列下标 `k - str.length()` 处的字符。
- `insert(int, Object)`、`insert(int, boolean)`、`insert(int, char)`、`insert(int, char[])`、`insert(int, double)`、`insert(int, float)`、`insert(int, int)`、`insert(int, long)`：整体效果等同于先用对应的 `String.valueOf(...)`（`char[]` 用 `String.valueOf(char[])`）把第二个参数转换为字符串，再把该字符串的字符插入到指定偏移处。
- `insert(int, char[], int, int)`：把 `string` 从 `offset` 开始、长度为 `length` 的子数组插入到本序列的 `index` 位置，本序列长度增加 `length` 个 `char`。

## 参数

<dl class="api-list">
<dt><code>destinationOffset</code></dt>
<dd><code>insert(int, CharSequence)</code> 与 <code>insert(int, CharSequence, int, int)</code> 中在本序列里的插入位置，合法范围 <code>0</code> 到 <code>length()</code>。</dd>
<dt><code>charSequence</code></dt>
<dd>要插入的 <code>CharSequence</code>；为 <code>null</code> 时插入 <code>"null"</code>。</dd>
<dt><code>start</code></dt>
<dd><code>CharSequence</code> 子序列的起始下标（含），不能为负，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd><code>CharSequence</code> 子序列的结束下标（不含），不能大于 <code>charSequence.length()</code>。</dd>
<dt><code>offset</code></dt>
<dd>在本序列里插入的位置，合法范围 <code>0</code> 到 <code>length()</code>；在 <code>insert(int, char[], int, int)</code> 中则是源数组中要插入部分的起始下标。</dd>
<dt><code>object</code></dt>
<dd>要插入的对象，效果等同于插入 <code>String.valueOf(object)</code>。</dd>
<dt><code>string</code></dt>
<dd>要插入的字符串（为 <code>null</code> 时插入 <code>"null"</code>）；在 <code>char[]</code> 重载中是源字符数组。</dd>
<dt><code>value</code></dt>
<dd>要插入的数值或布尔值（<code>int</code>、<code>long</code>、<code>float</code>、<code>double</code> 或 <code>boolean</code>），按对应的字符串形式插入。</dd>
<dt><code>character</code></dt>
<dd>要插入的单个字符。</dd>
<dt><code>index</code></dt>
<dd><code>insert(int, char[], int, int)</code> 中在本序列里的插入位置，合法范围 <code>0</code> 到 <code>length()</code>。</dd>
<dt><code>length</code></dt>
<dd>从字符数组中插入的字符个数，不能为负，且 <code>offset + length</code> 不能超过数组长度。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），不是新建的对象；12 个重载的返回值含义完全相同。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 插入偏移 `offset` / `destinationOffset` / `index` 小于 0 或大于 `length()` | `StringIndexOutOfBoundsException`（`CharSequence` 重载抛 `IndexOutOfBoundsException`；`insert(int, char)` 在偏移非法时实际抛的是其子类） |
| `insert(int, CharSequence, int, int)` 中 `start < 0`、`end < 0`、`start > end` 或 `end > charSequence.length()` | `IndexOutOfBoundsException` |
| `insert(int, char[], int, int)` 中 `offset < 0`、`length < 0` 或 `offset + length > string.length` | `StringIndexOutOfBoundsException` |
| `char[]` 参数为 `null` | `NullPointerException` |

## 示例

**各类型的插入与链式调用**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#insert-types -->
```java
{
    StringBuilder sb = new StringBuilder("ab");
    StringBuilder same = sb.insert(1, 42);
    System.out.println("insert int -> " + sb);
// => insert int -> a42b
    sb.insert(sb.length(), '!');
    System.out.println("insert char 到末尾 -> " + sb);
// => insert char 到末尾 -> a42b!
    sb.insert(0, true);
    System.out.println("insert boolean -> " + sb);
// => insert boolean -> truea42b!
    sb.insert(0, 10L).insert(0, 1.5f).insert(0, 2.5d)
            .insert(0, (Object) null).insert(0, new char[] {'x', 'y'});
    System.out.println("混合插入 -> " + sb);
// => 混合插入 -> xynull2.51.510truea42b!
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
}
```
<!-- /doctest -->

**传 null 插入 "null"**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#insert-null -->
```java
{
    StringBuilder sb = new StringBuilder("ab");
    sb.insert(1, (String) null);
    System.out.println("insert null String -> " + sb);
// => insert null String -> anullb
    sb.insert(0, (CharSequence) null);
    System.out.println("insert null CharSequence -> " + sb);
// => insert null CharSequence -> nullanullb
    sb.insert(0, (Object) null);
    System.out.println("insert null Object -> " + sb);
// => insert null Object -> nullnullanullb
}
```
<!-- /doctest -->

**插入 CharSequence 的子序列与越界检查**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#insert-charsequence-slice -->
```java
{
    StringBuilder sb = new StringBuilder("x");
    sb.insert(1, new StringBuilder("hello"), 1, 4);
    System.out.println("CharSequence 切片 -> " + sb);
// => CharSequence 切片 -> xell
    try {
        sb.insert(0, "abc", 2, 1);
    } catch (IndexOutOfBoundsException ex) {
        System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> IndexOutOfBoundsException
    }
    try {
        sb.insert(0, "abc", 0, 5);
    } catch (IndexOutOfBoundsException ex) {
        System.out.println("end > length -> " + ex.getClass().getSimpleName());
// => end > length -> IndexOutOfBoundsException
    }
    try {
        sb.insert(10, "abc", 0, 1);
    } catch (IndexOutOfBoundsException ex) {
        System.out.println("offset > length -> " + ex.getClass().getSimpleName());
// => offset > length -> IndexOutOfBoundsException
    }
}
```
<!-- /doctest -->

**插入字符数组的切片**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#insert-chararray-slice -->
```java
{
    StringBuilder sb = new StringBuilder("x");
    sb.insert(1, new char[] {'a', 'b', 'c', 'd'}, 1, 2);
    System.out.println("char[] 切片 -> " + sb);
// => char[] 切片 -> xbc
    try {
        sb.insert(1, new char[] {'a', 'b'}, 1, 5);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("offset + length 越界 -> " + ex.getClass().getSimpleName());
// => offset + length 越界 -> StringIndexOutOfBoundsException
    }
    try {
        sb.insert(5, new char[] {'a'}, 0, 1);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("index > length -> " + ex.getClass().getSimpleName());
// => index > length -> StringIndexOutOfBoundsException
    }
}
```
<!-- /doctest -->

**插入位置越界与在末尾插入**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#insert-bounds -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    try {
        sb.insert(-1, "x");
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("insert String offset < 0 -> " + ex.getClass().getSimpleName());
// => insert String offset < 0 -> StringIndexOutOfBoundsException
    }
    try {
        sb.insert(4, "x");
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("insert String offset > length -> " + ex.getClass().getSimpleName());
// => insert String offset > length -> StringIndexOutOfBoundsException
    }
    try {
        sb.insert(-1, "x".charAt(0));
    } catch (IndexOutOfBoundsException ex) {
        System.out.println("insert char offset < 0 -> " + ex.getClass().getName());
// => insert char offset < 0 -> java.lang.ArrayIndexOutOfBoundsException
    }
    sb.insert(sb.length(), 'z');
    System.out.println("offset == length 追加到末尾 -> " + sb);
// => offset == length 追加到末尾 -> abcz
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#insert-int-CharSequence, java.lang.StringBuilder#insert-int-CharSequence-int-int, java.lang.StringBuilder#insert-int-Object, java.lang.StringBuilder#insert-int-String, java.lang.StringBuilder#insert-int-boolean, java.lang.StringBuilder#insert-int-char, java.lang.StringBuilder#insert-int-char-2, java.lang.StringBuilder#insert-int-char-int-int, java.lang.StringBuilder#insert-int-double, java.lang.StringBuilder#insert-int-float, java.lang.StringBuilder#insert-int-int, java.lang.StringBuilder#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuilder#append}}：在末尾追加内容
- {{Jref java.lang.StringBuilder#delete}}：删除一段区间
- {{Jref java.lang.StringBuilder#replace}}：用新字符串替换一段区间
- [`StringBuilder`](../index.md)：这个类型的全部成员
