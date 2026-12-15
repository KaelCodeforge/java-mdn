---
title: findWithinHorizon()
compat: java.util.Scanner#findWithinHorizon
generated: true
---

# findWithinHorizon()

`Scanner` 的 `findWithinHorizon` 是实例方法，接收 2 个参数，返回 `String`，共 2 个重载。

```java
public String findWithinHorizon(java.util.regex.Pattern pattern, int horizon)
public String findWithinHorizon(String pattern, int horizon)
```

> 规范原文：Attempts to find the next occurrence of the specified pattern. This method searches through the input up to the specified search horizon, ignoring delimiters. If the pattern is found the scanner advances past the input that matched and returns the string that matched the pattern. If no such pattern is detected then the null is returned and the scanner's position remains unchanged. This method may…

> 其余重载：Attempts to find the next occurrence of a pattern constructed from the specified string, ignoring delimiters. An invocation of this method of the form findWithinHorizon(pattern) behaves in exactly the same way as the invocation findWithinHorizon(Pattern.compile(pattern, horizon))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>the pattern to scan for</dd>
<dt><code>horizon</code></dt>
<dd>the search horizon</dd>
</dl>

## 返回值

the text that matched the specified pattern

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |
| if horizon is negative | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#findWithinHorizon-Pattern-int, java.util.Scanner#findWithinHorizon-String-int}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员