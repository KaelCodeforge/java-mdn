---
title: StringBuilder(...)
compat: java.lang.StringBuilder#constructors
---

# StringBuilder(...)

```java
public StringBuilder()
public StringBuilder(CharSequence sequence)
public StringBuilder(String string)
public StringBuilder(int capacity)
```

## 描述

`StringBuilder` 的四个构造器用来创建不同初始内容和初始容量的可变字符序列：无参构造器给出空构建器与容量 16；也可以指定初始容量、用 `String` 初始化，或用任意 `CharSequence` 初始化。

每个 `StringBuilder` 都有一个容量：只要字符长度不超过容量，就不必重新分配内部数组；超出时自动扩容。用字符串或字符序列初始化时，初始容量是 `16` 加上参数的长度。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>要复制的字符序列，构建器的初始内容与它相同；长度为 0 或负数时得到空构建器，容量为 16。</dd>
<dt><code>string</code></dt>
<dd>构建器的初始内容，初始容量是 <code>16</code> 加上该字符串的长度。</dd>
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

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#constructors-default -->
```java
{
    StringBuilder sb = new StringBuilder();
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

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#constructors-capacity -->
```java
{
    StringBuilder sb = new StringBuilder(64);
    System.out.println("length -> " + sb.length() + ", capacity -> " + sb.capacity());
// => length -> 0, capacity -> 64
    try {
        new StringBuilder(-1);
    } catch (NegativeArraySizeException ex) {
        System.out.println("负容量 -> " + ex.getClass().getName());
// => 负容量 -> java.lang.NegativeArraySizeException
    }
}
```
<!-- /doctest -->

**用字符串初始化**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#constructors-string -->
```java
{
    StringBuilder sb = new StringBuilder("hello");
    System.out.println("内容 -> " + sb + ", length -> " + sb.length() + ", capacity -> " + sb.capacity());
// => 内容 -> hello, length -> 5, capacity -> 21
    try {
        new StringBuilder((String) null);
    } catch (NullPointerException ex) {
        System.out.println("null 字符串 -> " + ex.getClass().getSimpleName());
// => null 字符串 -> NullPointerException
    }
}
```
<!-- /doctest -->

**用 CharSequence 初始化**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#constructors-charsequence -->
```java
{
    CharSequence seq = new StringBuffer("abc");
    StringBuilder sb = new StringBuilder(seq);
    System.out.println("内容 -> " + sb + ", length -> " + sb.length() + ", capacity -> " + sb.capacity());
// => 内容 -> abc, length -> 3, capacity -> 19
    StringBuilder empty = new StringBuilder("");
    System.out.println("空字符串 length -> " + empty.length() + ", capacity -> " + empty.capacity());
// => 空字符串 length -> 0, capacity -> 16
    try {
        new StringBuilder((CharSequence) null);
    } catch (NullPointerException ex) {
        System.out.println("null 序列 -> " + ex.getClass().getSimpleName());
// => null 序列 -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#StringBuilder, java.lang.StringBuilder#StringBuilder-CharSequence, java.lang.StringBuilder#StringBuilder-String, java.lang.StringBuilder#StringBuilder-int}}

## 参见

- {{Jref java.lang.StringBuilder#append-CharSequence}}：构造后追加内容
- {{Jref java.lang.StringBuilder#insert}}：在指定位置插入内容
- {{Jref java.lang.StringBuilder#toString}}：把内容转成字符串
- [`StringBuilder`](../index.md)：这个类型的全部成员
