---
title: next()
compat: java.util.Scanner#next
generated: true
---

# next()

`Scanner` 的 `next` 是实例方法，不接收参数，返回 `String`，共 3 个重载。

```java
public String next()
public String next(java.util.regex.Pattern pattern)
public String next(String pattern)
```

> 规范原文：Finds and returns the next complete token from this scanner. A complete token is preceded and followed by input that matches the delimiter pattern. This method may block while waiting for input to scan, even if a previous invocation of #hasNext returned true

> 其余重载：Returns the next token if it matches the specified pattern. This method may block while waiting for input to scan, even if a previous invocation of #hasNext(Pattern) returned true. If the match is successful, the scanner advances past the input that matched the pattern

> 其余重载：Returns the next token if it matches the pattern constructed from the specified string. If the match is successful, the scanner advances past the input that matched the pattern. An invocation of this method of the form next(pattern) behaves in exactly the same way as the invocation next(Pattern.comp…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>the pattern to scan for</dd>
</dl>

## 返回值

the next token

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if no more tokens are available | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#next, java.util.Scanner#next-Pattern, java.util.Scanner#next-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员