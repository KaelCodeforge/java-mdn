---
title: findInLine()
compat: java.util.Scanner#findInLine
generated: true
---

# findInLine()

`Scanner` 的 `findInLine` 是实例方法，接收 1 个参数，返回 `String`，共 2 个重载。

```java
public String findInLine(java.util.regex.Pattern pattern)
public String findInLine(String pattern)
```

> 规范原文：Attempts to find the next occurrence of the specified pattern ignoring delimiters. If the pattern is found before the next line separator, the scanner advances past the input that matched and returns the string that matched the pattern. If no such pattern is detected in the input up to the next line separator, then null is returned and the scanner's position is unchanged. This method may block wai…

> 其余重载：Attempts to find the next occurrence of a pattern constructed from the specified string, ignoring delimiters. An invocation of this method of the form findInLine(pattern) behaves in exactly the same way as the invocation findInLine(Pattern.compile(pattern))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>the pattern to scan for</dd>
</dl>

## 返回值

the text that matched the specified pattern

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#findInLine-Pattern, java.util.Scanner#findInLine-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员