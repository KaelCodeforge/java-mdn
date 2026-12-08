---
title: String.startsWith()
compat: java.lang.String
---

# String.startsWith()

`startsWith` 一共有 2 个重载，判断本字符串（或从某个下标开始的那一段）是否以指定前缀**开头**，返回 `boolean`。

## 语法

```java
public boolean startsWith(String prefix)
public boolean startsWith(String prefix, int toffset)
```

### 参数

<dl class="api-list">
<dt><code>prefix</code></dt>
<dd>要检查的前缀，按字面比对，不认正则。<code>null</code> 抛 <code>NullPointerException</code>；空串 <code>""</code> 永远返回 <code>true</code>（<code>toffset</code> 越界时除外）。</dd>
<dt><code>toffset</code></dt>
<dd>比对在本字符串里的起始下标，从 0 开始。它是<strong>本字符串</strong>的下标，不是 <code>prefix</code> 的下标。越界时返回 <code>false</code>，不抛异常。</dd>
</dl>

### 返回值

区间 `[toffset, toffset + prefix.length())` 内的字符与 `prefix` 逐字符相同时返回 `true`，否则返回 `false`。单参数版本就是 `toffset = 0`。

## 通用规则

### 不匹配是 false，不是异常

返回值只有 `true` / `false` 两种，没有"找不到"这种第三态，也不给位置信息。前缀比本字符串长、`toffset` 越界（负数、加上前缀长度后超出 `length()`），一律返回 `false`，不抛 `StringIndexOutOfBoundsException`——这是它比 `s.substring(0, prefix.length()).equals(prefix)` 这种朴素写法省心的地方：不创建子串，越界也不炸。

想知道前缀之后还有什么、或者从第几个字符开始不同，得用 {{Jref java.lang.String#indexOf-String}} 或 `regionMatches` 自己去比。

### 区分大小写

比对是逐字符的精确相等：`"HTTP://a.com".startsWith("http")` 是 `false`。要忽略大小写，先把两边 `toLowerCase()` 归一，或者用 {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}}。

### 只认字面，不认正则

`startsWith` 里的每个字符都是普通字符，不认正则。按字面前缀判断和 {{Jref java.lang.String#matches}} 的正则判断要分清；要判断"以任意数字开头"这类模式，得自己写 `Pattern`。

### 和相邻方法的分工

| 方法 | 查哪里 | 例子 |
|---|---|---|
| `startsWith(prefix)` | 开头（`toffset = 0`） | `"https://a.com".startsWith("https://")` → `true` |
| `startsWith(prefix, toffset)` | 指定的偏移处 | `"xhttps".startsWith("https", 1)` → `true` |
| {{Jref java.lang.String#endsWith}} | 结尾 | `"a.pdf".endsWith(".pdf")` → `true` |
| {{Jref java.lang.String#contains}} | 任意位置 | `"a.pdf".contains("pdf")` → `true` |
| {{Jref java.lang.String#regionMatches-int-String-int-int}} | 任意位置的一段 | 需要给定两边的起点和长度 |

`endsWith(suffix)` 等于 `startsWith(suffix, length() - suffix.length())`——JDK 里 `endsWith` 的实现正是这一行，后缀比本串长时 `toffset` 为负，于是自然返回 `false`。

## 重载

### String.startsWith(String)

<span id="startsWith-String"></span>

```java
public boolean startsWith(String prefix)
```

比对从下标 `0` 开始的那一段，就是 `startsWith(prefix, 0)` 的固定写法。空串 `""` 永远返回 `true`——任何字符串都以空串开头；前缀等于本字符串本身时也返回 `true`。

<!-- doctest java/lang/String/Search.java#startsWith-basic -->
```java
String url = "https://example.com/docs";
System.out.println("url.startsWith(\"https://\") -> " + url.startsWith("https://"));
// => url.startsWith("https://") -> true
System.out.println("url.startsWith(\"http://\")  -> " + url.startsWith("http://"));
// => url.startsWith("http://")  -> false
System.out.println("url.startsWith(url)        -> " + url.startsWith(url));
// => url.startsWith(url)        -> true
System.out.println("url.startsWith(\"\")        -> " + url.startsWith(""));
// => url.startsWith("")        -> true
System.out.println("\"docs\".startsWith(url)     -> " + "docs".startsWith(url));
// => "docs".startsWith(url)     -> false
try {
    url.startsWith(null);
} catch (NullPointerException e) {
    System.out.println("url.startsWith(null)       -> NullPointerException");
// => url.startsWith(null)       -> NullPointerException
}
```
<!-- /doctest -->

### String.startsWith(String, int)

<span id="startsWith-String-int"></span>

```java
public boolean startsWith(String prefix, int toffset)
```

语义上等价于 `s.substring(toffset).startsWith(prefix)`，区别是不创建子串，越界也不抛异常。`toffset` 指的是**本字符串**的下标，不是 `prefix` 的下标，这是最常读错的地方。

| 情况 | 结果 |
|---|---|
| `toffset < 0` | `false` |
| `toffset + prefix.length() > length()` | `false` |
| `prefix` 为空串且 `toffset <= length()` | `true` |
| `prefix` 为空串且 `toffset > length()` | `false` |

<!-- doctest java/lang/String/Search.java#startsWith-toffset -->
```java
String s3 = "hello world";
System.out.println("s3.substring(6)              -> [" + s3.substring(6) + "]");
// => s3.substring(6)              -> [world]
System.out.println("s3.startsWith(\"world\", 6)   -> " + s3.startsWith("world", 6));
// => s3.startsWith("world", 6)   -> true
System.out.println("s3.startsWith(\"wor\", 6)     -> " + s3.startsWith("wor", 6));
// => s3.startsWith("wor", 6)     -> true
System.out.println("s3.startsWith(\"hello\", 0)   -> " + s3.startsWith("hello", 0));
// => s3.startsWith("hello", 0)   -> true
System.out.println("s3.startsWith(\"world\", 5)   -> " + s3.startsWith("world", 5));
// => s3.startsWith("world", 5)   -> false
System.out.println("s3.startsWith(\"world\", 7)   -> " + s3.startsWith("world", 7));
// => s3.startsWith("world", 7)   -> false
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#startsWith-toffset-edge -->
```java
String s4 = "abc";
System.out.println("abc.startsWith(\"ab\", -1)   -> " + s4.startsWith("ab", -1));
// => abc.startsWith("ab", -1)   -> false
System.out.println("abc.startsWith(\"abc\", 1)   -> " + s4.startsWith("abc", 1));
// => abc.startsWith("abc", 1)   -> false
System.out.println("abc.startsWith(\"\", 3)      -> " + s4.startsWith("", 3));
// => abc.startsWith("", 3)      -> true
System.out.println("abc.startsWith(\"\", 4)      -> " + s4.startsWith("", 4));
// => abc.startsWith("", 4)      -> false
System.out.println("abc.startsWith(\"abc\", 100) -> " + s4.startsWith("abc", 100));
// => abc.startsWith("abc", 100) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#startsWith-String, java.lang.String#startsWith-String-int}}

## 参见

- {{Jref java.lang.String#endsWith}} —— 判断后缀，本质是带上 `length() - suffix.length()` 的调用
- {{Jref java.lang.String#contains}} —— 不关心位置，只要"有没有"
- {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}} —— 可忽略大小写的一段比较
- {{Jref java.lang.String#indexOf-String-int}} —— 找子串的位置，而不是判断某处是否匹配
