---
title: StringBuffer(...)
compat: java.lang.StringBuffer#constructors
---

# StringBuffer(...)

```java
public StringBuffer()
public StringBuffer(CharSequence sequence)
public StringBuffer(String string)
public StringBuffer(int capacity)
```

## 描述

`StringBuffer` 的四个构造器用来创建不同初始内容和初始容量的线程安全可变字符串缓冲：无参构造器给出空缓冲与容量 16；也可以指定初始容量、用 `String` 初始化，或用任意 `CharSequence` 初始化。

每个 `StringBuffer` 都有一个容量（`capacity()`）：只要字符长度不超过容量，就不必重新分配内部数组；超出时自动扩容。用字符串或字符序列初始化时，初始容量是 `16` 加上参数的长度。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>要复制的字符序列，缓冲的初始内容与它相同。长度为 0 或负数时得到空缓冲，容量为 16。</dd>
<dt><code>string</code></dt>
<dd>缓冲的初始内容，初始容量是 <code>16</code> 加上该字符串的长度。</dd>
<dt><code>capacity</code></dt>
<dd>初始容量（以字符数计），必须大于等于 0。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `capacity` 小于 0 | `NegativeArraySizeException` |
| `string` 或 `sequence` 为 `null` | `NullPointerException` |

## 示例

**无参构造器**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#constructors-default -->
```java
{
StringBuffer sb = new StringBuffer();
System.out.println("length -> " + sb.length());
// => length -> 0
System.out.println("capacity -> " + sb.capacity());
// => capacity -> 16
System.out.println("toString -> [" + sb + "]");
// => toString -> []

}
```
<!-- /doctest -->

**指定初始容量**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#constructors-capacity -->
```java
{
StringBuffer sb = new StringBuffer(64);
System.out.println("length -> " + sb.length() + "，capacity -> " + sb.capacity());
// => length -> 0，capacity -> 64
try {
    new StringBuffer(-1);
} catch (NegativeArraySizeException ex) {
    System.out.println("负容量 -> " + ex.getClass().getName());
// => 负容量 -> java.lang.NegativeArraySizeException
}

}
```
<!-- /doctest -->

**用字符串初始化**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#constructors-string -->
```java
{
StringBuffer sb = new StringBuffer("hello");
System.out.println("内容 -> " + sb + "，length -> " + sb.length() + "，capacity -> " + sb.capacity());
// => 内容 -> hello，length -> 5，capacity -> 21
try {
    new StringBuffer((String) null);
} catch (NullPointerException ex) {
    System.out.println("null 字符串 -> " + ex.getClass().getSimpleName());
// => null 字符串 -> NullPointerException
}

}
```
<!-- /doctest -->

**用 CharSequence 初始化**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#constructors-charsequence -->
```java
{
CharSequence seq = new StringBuilder("abc");
StringBuffer sb = new StringBuffer(seq);
System.out.println("内容 -> " + sb + "，length -> " + sb.length() + "，capacity -> " + sb.capacity());
// => 内容 -> abc，length -> 3，capacity -> 19
StringBuffer empty = new StringBuffer("");
System.out.println("空序列 length -> " + empty.length() + "，capacity -> " + empty.capacity());
// => 空序列 length -> 0，capacity -> 16

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#StringBuffer, java.lang.StringBuffer#StringBuffer-CharSequence, java.lang.StringBuffer#StringBuffer-String, java.lang.StringBuffer#StringBuffer-int}}

## 参见

- {{Jref java.lang.StringBuffer#capacity}}：查看构造时设定的容量
- {{Jref java.lang.StringBuffer#length}}：查看当前字符数
- {{Jref java.lang.StringBuffer#append-CharSequence}}：构造后追加内容
- [`StringBuffer`](../index.md)：这个类型的全部成员
