---
title: String.matches()
compat: java.lang.String#matches
---

# String.matches()

`String` 的 **`matches()`** 方法判断**整串**是否与给定正则匹配，等价于 `Pattern.matches(regex, this)`。

## 语法

```java
public boolean matches(String regex)
```

### 参数

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>（抛 <code>NullPointerException</code>）；语法非法时抛 <code>PatternSyntaxException</code>，它是 <code>IllegalArgumentException</code> 的子类。</dd>
</dl>

### 返回值

整串完全匹配返回 `true`，否则 `false`。不匹配只是返回值，不是异常——异常只在正则本身写坏时发生。

## 描述

关键是"整串"：`matches` 要求正则吃掉**全部**字符，相当于把模式用 `\A` 和 `\z` 包起来（口语上常写成 `^...$`）。`"abc123".matches("\\d+")` 是 `false`，尽管里面确实有数字。

和 `Pattern` 的几个方法对照：

| 写法 | 匹配范围 | 例子 |
|---|---|---|
| `s.matches(regex)` / `matcher.matches()` | 整串 | `"abc123".matches("\\d+")` → `false` |
| `matcher.find()` | 任意子串 | `Pattern.compile("\\d+").matcher("abc123").find()` → `true` |
| `matcher.lookingAt()` | 从头开始匹配，但不必到结尾 | `Pattern.compile("\\d+").matcher("123abc").lookingAt()` → `true` |

所以"字符串里有没有数字"要用 `find()`，或者把模式写成 `".*\\d+.*"` 再 `matches`。`matches()` 每次调用都会**重新编译**正则，循环或高频路径里应当预编译——先 `Pattern.compile(regex)`，再 `p.matcher(s).matches()`；另外注意反斜杠要写两次，Java 字符串里 `\\d` 才是正则的 `\d`。

## 示例

### 整串匹配的含义

<!-- doctest java/lang/String/Compare.java#m-basic -->
```java
System.out.println("\"abc123\".matches(\"[a-z]+\\d+\") -> " + "abc123".matches("[a-z]+\\d+"));
// => "abc123".matches("[a-z]+\d+") -> true
System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
// => "abc123".matches("\d+") -> false
System.out.println("\"hello\".matches(\"hello\") -> " + "hello".matches("hello"));
// => "hello".matches("hello") -> true
```
<!-- /doctest -->

### 与 find() 的区别

<!-- doctest java/lang/String/Compare.java#m-full-vs-find -->
```java
System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
// => "abc123".matches("\d+") -> false
System.out.println("Pattern(\"\\d+\").matcher().find() -> " + Pattern.compile("\\d+").matcher("abc123").find());
// => Pattern("\d+").matcher().find() -> true
System.out.println("Pattern(\"\\d+\").matcher().matches() -> " + Pattern.compile("\\d+").matcher("abc123").matches());
// => Pattern("\d+").matcher().matches() -> false
System.out.println("\"abc\".matches(\"b\") -> " + "abc".matches("b"));
// => "abc".matches("b") -> false
System.out.println("Pattern(\"b\").matcher().find() -> " + Pattern.compile("b").matcher("abc").find());
// => Pattern("b").matcher().find() -> true
```
<!-- /doctest -->

### 正则语法错误

<!-- doctest java/lang/String/Compare.java#m-syntax -->
```java
try {
    "abc".matches("[a-");
} catch (PatternSyntaxException e) {
    System.out.println("非法正则 -> " + e.getClass().getSimpleName());
// => 非法正则 -> PatternSyntaxException
    System.out.println("getPattern() -> " + e.getPattern());
// => getPattern() -> [a-
    System.out.println("getIndex() -> " + e.getIndex());
// => getIndex() -> 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#matches}}

## 参见

- {{Jref java.lang.String#replaceFirst}} —— 按正则替换第一处匹配
- {{Jref java.lang.String#replaceAll}} —— 按正则替换全部匹配
- {{Jref java.lang.String#split-String}} —— 按正则切分字符串
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 不用正则的字面替换
