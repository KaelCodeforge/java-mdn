---
title: String.replaceAll()
compat: java.lang.String#replaceAll
---

# String.replaceAll()

`String` 的 **`replaceAll(String regex, String replacement)`** 方法把所有匹配**正则表达式** `regex` 的子串替换成 `replacement`，返回结果。两个参数都是正则语义：第一个按正则解释，第二个里的 `$1` 是组引用。

## 语法

```java
public String replaceAll(String regex, String replacement)
```

### 参数

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>；语法错误抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>replacement</code></dt>
<dd>替换文本，<b>也是正则语义</b>：<code>$1</code> 引用第 1 个捕获组，<code>\</code> 转义下一个字符。不能为 <code>null</code>。</dd>
</dl>

### 返回值

替换后的字符串。没有任何匹配时返回**原对象本身**。正则语法错误抛 `PatternSyntaxException`；替换串里的组引用非法时抛 `IllegalArgumentException` 或 `IndexOutOfBoundsException`。

## 描述

**第一个坑是双反斜杠。** Java 字符串字面量里的 `\\` 是一个反斜杠，而正则里要写 `\.` 才能表示"字面的句号"。两层转义叠起来：源码里的 `"\\."` 是运行时的正则 `\.`（字面的句号），源码里的 `"\\\\"` 是运行时的正则 `\\`（字面的反斜杠）。

所以 `"a.b.c".replaceAll(".", "-")` 得到 `-----`——`.` 匹配任意字符，每个字符都被换掉；`"a.b.c".replaceAll("\\.", "-")` 才是 `a-b-c`。懒得数反斜杠时用 `Pattern.quote(s)`，它把任意字符串包成字面量正则，例如 `replaceAll(Pattern.quote("."), "-")`。只想做字面量替换，直接用 {{Jref java.lang.String#replace-CharSequence-CharSequence}}，压根不用管转义。

**第二个坑是替换串里的 `$` 和 `\`。** 它们不是普通字符：`$1` 取第 1 个组，`\` 让下一个字符失去特殊含义。

- `$` 后面没跟合法组号 → `IllegalArgumentException: Illegal group reference`
- 组号超出范围（正则里只有 1 个组，却写 `$2`）→ `IndexOutOfBoundsException: No group 2`
- `\1` 不是"第 1 组"，它表示转义字符 `1`，结果就是字面的 `1`
- 想输出字面的 `$` 或 `\`，写 `\$`、`\\`，或用 `Matcher.quoteReplacement(s)`

**性能。** 每次调用都会 `Pattern.compile(regex)` 再匹配一次，Java 8 里没有任何缓存。循环里对同一模式反复替换时，先在循环外 `Pattern.compile` 一次、再用 `matcher(...).replaceAll(...)`，能省掉重复编译。（`String.split`、`String.matches` 也是同样情况。）

**空匹配**的行为要留意：`x*` 能匹配空串，`"abc".replaceAll("x*", "-")` 得到 `-a-b-c-`，每个字符位置（含两端）各插一个。想在每行开头加前缀，用 `replaceAll("(?m)^", "> ")` 这类零宽匹配正是它的用途。

## 示例

### 正则元字符与双反斜杠

<!-- doctest java/lang/String/SliceReplace.java#replace-all-escape -->
```java
String dot = "a.b.c";
System.out.println("dot.replaceAll(\".\", \"-\")   -> " + dot.replaceAll(".", "-"));
// => dot.replaceAll(".", "-")   -> -----
System.out.println("dot.replaceAll(\"\\\\.\", \"-\") -> " + dot.replaceAll("\\.", "-"));
// => dot.replaceAll("\\.", "-") -> a-b-c
System.out.println("\"a1b22c\".replaceAll(\"\\\\d+\", \"#\") -> " + "a1b22c".replaceAll("\\d+", "#"));
// => "a1b22c".replaceAll("\\d+", "#") -> a#b#c
```
<!-- /doctest -->

### 捕获组与 `$` / `\`

<!-- doctest java/lang/String/SliceReplace.java#replace-all-groups -->
```java
String date = "2024-05-06";
System.out.println("$3/$2/$1 -> " + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "$3/$2/$1"));
// => $3/$2/$1 -> 06/05/2024
System.out.println("\\1      -> [" + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "\\1") + "]");
// => \1      -> [1]
System.out.println("\"a1b\".replaceAll(\"\\\\d\", \"\\\\$\") -> [" + "a1b".replaceAll("\\d", "\\$") + "]");
// => "a1b".replaceAll("\\d", "\\$") -> [a$b]
```
<!-- /doctest -->

### 空匹配与两类异常

<!-- doctest java/lang/String/SliceReplace.java#replace-all-empty -->
```java
System.out.println("\"abc\".replaceAll(\"x*\", \"-\")   -> " + "abc".replaceAll("x*", "-"));
// => "abc".replaceAll("x*", "-")   -> -a-b-c-
System.out.println("\"a  b\".replaceAll(\"\\\\s+\", \"_\") -> " + "a  b".replaceAll("\\s+", "_"));
// => "a  b".replaceAll("\\s+", "_") -> a_b
try {
    "a(b".replaceAll("(", "x");
} catch (PatternSyntaxException e) {
    System.out.println("坏正则 \"(\" -> " + e.getClass().getSimpleName());
// => 坏正则 "(" -> PatternSyntaxException
}
try {
    "abc".replaceAll("b", "$");
} catch (IllegalArgumentException e) {
    System.out.println("替换串 \"$\" -> " + e.getMessage());
// => 替换串 "$" -> Illegal group reference: group index is missing
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#replaceAll}}

## 参见

- {{Jref java.lang.String#replaceFirst}} —— 只替换第一个匹配
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 字面量替换，不需要转义
- {{Jref java.lang.String#matches}} —— 只判断整串是否匹配，不替换
- {{Jref java.lang.String#split-String}} —— 按正则拆分
