---
title: append()
compat: java.lang.StringBuffer#append
---

# append()

`StringBuffer` 的 **`append`** 把指定数据转成字符串后追加到当前字符序列的末尾，共 13 个重载，覆盖基本类型、`String`、`StringBuffer`、`Object`、`CharSequence` 与 `char[]`。它永远返回**当前这个** `StringBuffer` 对象本身，因此可以链式调用。

```java
public StringBuffer append(CharSequence charSequence)
public StringBuffer append(CharSequence charSequence, int start, int end)
public StringBuffer append(Object object)
public StringBuffer append(String string)
public StringBuffer append(StringBuffer stringBuffer)
public StringBuffer append(boolean stringBuffer)
public StringBuffer append(char character)
public StringBuffer append(char[] array)
public StringBuffer append(char[] string, int offset, int length)
public StringBuffer append(double value)
public StringBuffer append(float value)
public StringBuffer append(int value)
public StringBuffer append(long value)
```

追加总是发生在末尾，等价于 `insert(length(), x)`。各重载的转换规则：

| 参数类型 | 追加的内容 |
|---|---|
| `boolean` | `String.valueOf(boolean)`，即 `"true"` 或 `"false"` |
| `char` | 该字符本身，长度增加 1 |
| `int` / `long` / `float` / `double` | 对应的十进制字符串表示 |
| `char[]` | 数组字符依次追加；带 `offset`、`length` 时只追加 `array[offset .. offset+length)` 这一段 |
| `String`、`StringBuffer`、`Object` | 字符依次追加；`Object` 先经 `String.valueOf(object)` 转成字符串 |
| `CharSequence` | 字符依次追加；带 `start`、`end` 时追加子序列 `[start, end)`，等价于 `append(s, 0, s.length())` |

传入 `null` 的 `String`、`StringBuffer`、`CharSequence` 或 `Object` 时，追加的四个字符是 `"null"`；`char[]` 为 `null` 则抛 `NullPointerException`。以源序列（如另一个 `StringBuffer` 或 `CharSequence`）追加时，方法只对**接收追加的目标对象**加锁，不会锁源序列；如果源序列在多个线程间共享，调用方要自行保证追加期间看到的是稳定内容。

## 参数

<dl class="api-list">
<dt><code>charSequence</code></dt>
<dd>要追加的 <code>CharSequence</code>；为 <code>null</code> 时追加 <code>"null"</code>。</dd>
<dt><code>start</code></dt>
<dd><code>CharSequence</code> 子序列的起始下标（含），不能为负，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd><code>CharSequence</code> 子序列的结束下标（不含），不能大于 <code>charSequence.length()</code>。</dd>
<dt><code>object</code></dt>
<dd>要追加的对象，效果等同于追加 <code>String.valueOf(object)</code>。</dd>
<dt><code>string</code></dt>
<dd>要追加的字符串；为 <code>null</code> 时追加 <code>"null"</code>。在 <code>append(char[], int, int)</code> 中它是源字符数组。</dd>
<dt><code>stringBuffer</code></dt>
<dd>要追加的 <code>StringBuffer</code>（为 <code>null</code> 时追加 <code>"null"</code>）；<code>append(boolean)</code> 的布尔值参数使用了同一个展示名。</dd>
<dt><code>character</code></dt>
<dd>要追加的单个字符。</dd>
<dt><code>array</code></dt>
<dd>要追加的字符数组，数组中的字符按顺序全部追加。</dd>
<dt><code>offset</code></dt>
<dd>字符数组中要追加的起始下标（含），不能为负。</dd>
<dt><code>length</code></dt>
<dd>从字符数组中追加的字符个数，不能为负，且 <code>offset + length</code> 不能超过数组长度。</dd>
<dt><code>value</code></dt>
<dd>要追加的数值（<code>int</code>、<code>long</code>、<code>float</code> 或 <code>double</code>），按对应的十进制字符串追加。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），而不是新建的对象；所以 `sb.append("a") == sb` 为 `true`，并且可以把多个 `append` 连成一条链。追加成功时返回的就是传入接收者本身。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `append(CharSequence, start, end)` 中 `start < 0`、`start > end` 或 `end > charSequence.length()` | `IndexOutOfBoundsException` |
| `append(char[], offset, length)` 中 `offset < 0`、`length < 0` 或 `offset + length > array.length` | `IndexOutOfBoundsException`（数组复制越界时实际抛出的是其子类） |
| `append(char[])` 的数组参数为 `null` | `NullPointerException` |

## 示例

**各类型的追加与链式调用**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#append-types -->
```java
{
StringBuffer sb = new StringBuffer();
StringBuffer same = sb.append("str").append('!').append(42).append(3L)
        .append(true).append(1.5f).append(2.5d);
System.out.println("结果 -> " + sb);
// => 结果 -> str!423true1.52.5
System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true

}
```
<!-- /doctest -->

**传 `null` 追加 `"null"`**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#append-null -->
```java
{
StringBuffer sb = new StringBuffer();
sb.append((String) null).append('|').append((StringBuffer) null).append('|')
        .append((CharSequence) null).append('|').append((Object) null);
System.out.println(sb);
// => null|null|null|null

}
```
<!-- /doctest -->

**追加字符数组及数组切片**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#append-array-slice -->
```java
{
StringBuffer sb = new StringBuffer("x");
sb.append(new char[] {'a', 'b', 'c', 'd'}, 1, 2);
System.out.println("char[] 切片 -> " + sb);
// => char[] 切片 -> xbc
StringBuffer all = new StringBuffer();
all.append(new char[] {'h', 'i'});
System.out.println("整个 char[] -> " + all);
// => 整个 char[] -> hi

}
```
<!-- /doctest -->

**追加 CharSequence 的子序列与越界检查**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#append-charsequence-slice -->
```java
{
StringBuffer sb = new StringBuffer("x");
sb.append(new StringBuilder("hello"), 1, 4);
System.out.println("CharSequence 切片 -> " + sb);
// => CharSequence 切片 -> xell
try {
    sb.append("abc", 2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> IndexOutOfBoundsException
}
try {
    sb.append("abc", 0, 5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("end > length -> " + ex.getClass().getSimpleName());
// => end > length -> IndexOutOfBoundsException
}

}
```
<!-- /doctest -->

**切片越界与 null 数组，失败时内容不变**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#append-array-oob -->
```java
{
StringBuffer sb = new StringBuffer("x");
try {
    sb.append(new char[] {'a', 'b'}, 1, 5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("偏移越界 -> " + ex.getClass().getName()
            + "，是 IndexOutOfBoundsException -> " + (ex instanceof IndexOutOfBoundsException));
// => 偏移越界 -> java.lang.ArrayIndexOutOfBoundsException，是 IndexOutOfBoundsException -> true
}
try {
    sb.append((char[]) null);
} catch (NullPointerException ex) {
    System.out.println("null 数组 -> " + ex.getClass().getSimpleName());
// => null 数组 -> NullPointerException
}
System.out.println("失败的调用没有改动内容 -> " + sb);
// => 失败的调用没有改动内容 -> x

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#append-CharSequence, java.lang.StringBuffer#append-CharSequence-int-int, java.lang.StringBuffer#append-Object, java.lang.StringBuffer#append-String, java.lang.StringBuffer#append-StringBuffer, java.lang.StringBuffer#append-boolean, java.lang.StringBuffer#append-char, java.lang.StringBuffer#append-char-2, java.lang.StringBuffer#append-char-int-int, java.lang.StringBuffer#append-double, java.lang.StringBuffer#append-float, java.lang.StringBuffer#append-int, java.lang.StringBuffer#append-long}}

## 参见

- {{Jref java.lang.StringBuffer#appendCodePoint}}：按 Unicode 码点追加
- {{Jref java.lang.StringBuffer#insert}}：在指定位置插入而不是追加到末尾
- {{Jref java.lang.StringBuffer#length}}：追加后查看长度变化
- [`StringBuffer`](../index.md)：这个类型的全部成员
