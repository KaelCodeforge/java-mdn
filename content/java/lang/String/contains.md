---
title: String.contains()
compat: java.lang.String#contains
---

# String.contains()

`String` 的 **`contains()`** 方法判断本字符串里有没有指定的字符序列，有就返回 `true`。它是"能不能找到"的布尔版本，内部就是 `indexOf(s.toString()) >= 0`。

## 语法

```java
public boolean contains(CharSequence s)
```

### 参数

<dl class="api-list">
<dt><code>s</code></dt>
<dd>要查找的字符序列。类型是 <code>CharSequence</code>，<code>String</code>、<code>StringBuilder</code>、<code>StringBuffer</code>、<code>CharBuffer</code> 都能直接传；传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

### 返回值

找到返回 `true`，找不到返回 `false`。找不到不是异常——只有参数为 `null` 时才抛 `NullPointerException`。

## 描述

`contains` 做的事和 {{Jref java.lang.String#indexOf-String}} 完全一样，只是把"下标"压成了"布尔"：JDK 里的实现就是 `return indexOf(s.toString()) > -1;`。需要知道命中位置时用 `indexOf`，只想知道"有没有"时用 `contains`，意图更清楚。

几个容易忽略的点：

- **空串永远被包含**。`"abc".contains("")` 是 `true`，因为空串在每个位置都算匹配。
- **区分大小写**，不做任何归一化。`"Hello".contains("hello")` 是 `false`；要忽略大小写得两边先 `toLowerCase()`，或者改用带 `Pattern.CASE_INSENSITIVE` 的正则。
- **参数是 `CharSequence` 而不是 `String`**，这是它和 `indexOf(String)` 唯一的签名差异，好处是能直接传 `StringBuilder`，不必先 `toString()`。
- **字面匹配，不认正则**。`"axb".contains("a.b")` 是 `false`——点号就只是一个点。要正则用 {{Jref java.lang.String#matches}}。

## 示例

### 基本用法、大小写与空串

<!-- doctest java/lang/String/Search.java#contains-basic -->
```java
String s = "hello world";
System.out.println("s.contains(\"world\")  -> " + s.contains("world"));
// => s.contains("world")  -> true
System.out.println("s.contains(\"World\")  -> " + s.contains("World"));
// => s.contains("World")  -> false
System.out.println("s.contains(\"\")       -> " + s.contains(""));
// => s.contains("")       -> true
System.out.println("s.contains(\"hello world!\") -> " + s.contains("hello world!"));
// => s.contains("hello world!") -> false
System.out.println("s.contains(new StringBuilder(\"lo w\")) -> " + s.contains(new StringBuilder("lo w")));
// => s.contains(new StringBuilder("lo w")) -> true
System.out.println("等价写法 s.indexOf(\"world\") >= 0 -> " + (s.indexOf("world") >= 0));
// => 等价写法 s.indexOf("world") >= 0 -> true
```
<!-- /doctest -->

### 参数为 null

<!-- doctest java/lang/String/Search.java#contains-null -->
```java
String s2 = "hello";
try {
    s2.contains(null);
} catch (NullPointerException e) {
    System.out.println("s2.contains(null) -> NullPointerException");
// => s2.contains(null) -> NullPointerException
}
System.out.println("s2.contains(\"\")  -> " + s2.contains(""));
// => s2.contains("")  -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#contains}}

## 参见

- {{Jref java.lang.String#indexOf-String}} —— 同一个查找，返回下标而不是布尔
- {{Jref java.lang.String#startsWith-String}} / {{Jref java.lang.String#endsWith}} —— 只查首尾
- {{Jref java.lang.String#matches}} —— 用正则判断整串是否匹配
