---
title: String.endsWith()
compat: java.lang.String#endsWith
---

# String.endsWith()

`String` 的 **`endsWith()`** 方法判断本字符串是否以指定后缀**结尾**，区分大小写。

## 语法

```java
public boolean endsWith(String suffix)
```

### 参数

<dl class="api-list">
<dt><code>suffix</code></dt>
<dd>要检查的后缀。空串 <code>""</code> 永远返回 <code>true</code>；<code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

### 返回值

本字符串以 `suffix` 结尾返回 `true`，否则 `false`。后缀比本字符串长只是返回 `false`，不抛异常。

## 描述

JDK 里 `endsWith` 的实现只有一行：`return startsWith(suffix, value.length - suffix.length);`。所以它等价于一次 {{Jref java.lang.String#startsWith-String-int}} 调用，`toffset` 取 `length() - suffix.length()`。这个等价关系把边界情况都解释清楚了：

| 情况 | 结果 | 原因 |
|---|---|---|
| 空串后缀 | `true` | `toffset == length()`，空串在任何位置都算匹配 |
| 后缀比本串长 | `false` | `toffset` 算出来是负数，`startsWith` 对负偏移直接返回 `false` |
| 后缀为 `null` | 抛 `NullPointerException` | 先求 `suffix.length()` 就炸了 |

后缀必须贴着字符串末尾，不是"最后一个完整单词"：`"report.final.pdf".endsWith("report")` 是 `false`。按扩展名判断时也别忘了点号，`endsWith("pdf")` 会把 `"notpdf"` 也算命中。它不忽略大小写：`"IMG.JPG".endsWith(".jpg")` 是 `false`，需要先把两边 `toLowerCase()`。

## 示例

### 判断文件扩展名

<!-- doctest java/lang/String/Search.java#endsWith-basic -->
```java
String file = "report.final.pdf";
System.out.println("file.endsWith(\".pdf\")   -> " + file.endsWith(".pdf"));
// => file.endsWith(".pdf")   -> true
System.out.println("file.endsWith(\".docx\")  -> " + file.endsWith(".docx"));
// => file.endsWith(".docx")  -> false
System.out.println("file.endsWith(\"report\") -> " + file.endsWith("report"));
// => file.endsWith("report") -> false
System.out.println("file.endsWith(\"\")       -> " + file.endsWith(""));
// => file.endsWith("")       -> true
System.out.println("file.endsWith(file)     -> " + file.endsWith(file));
// => file.endsWith(file)     -> true
```
<!-- /doctest -->

### 与 startsWith 的等价关系

<!-- doctest java/lang/String/Search.java#endsWith-vs-startswith -->
```java
String s5 = "hello world";
String suffix = "world";
int offset = s5.length() - suffix.length();
System.out.println("s5.endsWith(\"world\")            -> " + s5.endsWith(suffix));
// => s5.endsWith("world")            -> true
System.out.println("s5.startsWith(\"world\", " + offset + ")        -> " + s5.startsWith(suffix, offset));
// => s5.startsWith("world", 6)        -> true
System.out.println("s5.startsWith(\"world\")          -> " + s5.startsWith(suffix));
// => s5.startsWith("world")          -> false
System.out.println("\"abc\".endsWith(\"abcd\")         -> " + "abc".endsWith("abcd"));
// => "abc".endsWith("abcd")         -> false
System.out.println("\"abc\".startsWith(\"abcd\")       -> " + "abc".startsWith("abcd"));
// => "abc".startsWith("abcd")       -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#endsWith}}

## 参见

- {{Jref java.lang.String#startsWith-String}} —— 判断开头
- {{Jref java.lang.String#startsWith-String-int}} —— `endsWith` 内部调用的就是它
- {{Jref java.lang.String#lastIndexOf-String}} —— 需要结尾那一段的下标时用它
- {{Jref java.lang.String#contains}} —— 判断"出现在任意位置"
