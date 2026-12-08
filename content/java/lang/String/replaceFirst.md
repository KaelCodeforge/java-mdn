---
title: String.replaceFirst()
compat: java.lang.String#replaceFirst
---

# String.replaceFirst()

`String` 的 **`replaceFirst(String regex, String replacement)`** 方法只替换**第一个**匹配正则 `regex` 的子串，其余保持原样。参数语义与 {{Jref java.lang.String#replaceAll}} 完全相同，区别只在次数。

## 语法

```java
public String replaceFirst(String regex, String replacement)
```

### 参数

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>；语法错误抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>replacement</code></dt>
<dd>替换文本，同样是正则语义：<code>$1</code> 是组引用，<code>\</code> 转义下一个字符。</dd>
</dl>

### 返回值

替换掉第一处匹配后的字符串。没有匹配时返回**原对象本身**；引用不存在的捕获组抛 `IndexOutOfBoundsException`；替换串里孤立的 `$` 抛 `IllegalArgumentException`。

## 描述

"第一个"是按匹配的**起始位置**算的，不是按最长/最短。匹配从左往右扫，碰到的第一个成功匹配就替换，然后把剩余部分原样拼上去——后面的匹配即使存在也不会被处理。

判断该用哪个方法：

| 需求 | 用 |
|---|---|
| 只换第一处 | `replaceFirst` |
| 换全部 | `replaceAll` |
| 换字面量、不关心次数 | {{Jref java.lang.String#replace-CharSequence-CharSequence}}（全部替换） |

正则的坑在这页同样存在：`"a.b.c".replaceFirst(".", "-")` 会把**第一个字符**换成 `-`（`.` 匹配任意字符），得到 `-.b.c`；要换第一个句号得写 `"\\."`。替换串里的 `$` 依然是组引用，写 `"$"` 单独一个字符会报 `Illegal group reference`。

`^` 这类零宽位置在 `replaceFirst` 下很实用：`"hello".replaceFirst("^", "#")` 只是加前缀。而空匹配的正则（如 `x*`）在 `replaceFirst` 里只会命中一次，`"abc".replaceFirst("x*", "-")` 得到 `-abc`，这点和 `replaceAll` 的 `-a-b-c-` 正好构成对照。

和 `replaceAll` 一样，这个方法每次调用都重新编译正则，没有缓存。

## 示例

### 只替换第一处

<!-- doctest java/lang/String/SliceReplace.java#replace-first-basic -->
```java
System.out.println("\"a1b2c3\".replaceFirst(\"\\\\d\", \"#\") -> " + "a1b2c3".replaceFirst("\\d", "#"));
// => "a1b2c3".replaceFirst("\\d", "#") -> a#b2c3
System.out.println("\"aaa\".replaceFirst(\"a\", \"b\") -> " + "aaa".replaceFirst("a", "b"));
// => "aaa".replaceFirst("a", "b") -> baa
System.out.println("\"a.b.c\".replaceFirst(\"\\\\.\", \"-\") -> " + "a.b.c".replaceFirst("\\.", "-"));
// => "a.b.c".replaceFirst("\\.", "-") -> a-b.c
System.out.println("同参数 replaceAll -> " + "a.b.c".replaceAll("\\.", "-"));
// => 同参数 replaceAll -> a-b-c
```
<!-- /doctest -->

### 零宽匹配、空匹配与组引用越界

<!-- doctest java/lang/String/SliceReplace.java#replace-first-empty -->
```java
System.out.println("插入开头 -> [" + "hello".replaceFirst("^", "#") + "]");
// => 插入开头 -> [#hello]
System.out.println("空匹配 replaceFirst -> [" + "abc".replaceFirst("x*", "-") + "]");
// => 空匹配 replaceFirst -> [-abc]
System.out.println("空匹配 replaceAll   -> [" + "abc".replaceAll("x*", "-") + "]");
// => 空匹配 replaceAll   -> [-a-b-c-]
try {
    "abc".replaceFirst("(a)", "$2");
} catch (IndexOutOfBoundsException e) {
    System.out.println("引用不存在的组 -> " + e.getClass().getSimpleName());
// => 引用不存在的组 -> IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#replaceFirst}}

## 参见

- {{Jref java.lang.String#replaceAll}} —— 替换全部匹配
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 字面量替换，不需要转义
- {{Jref java.lang.String#matches}} —— 只做整串匹配判断
