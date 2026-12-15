---
title: skip()
compat: java.util.Scanner#skip
generated: true
---

# skip()

`Scanner` 的 `skip` 是实例方法，接收 1 个参数，返回 `Scanner`，共 2 个重载。

```java
public Scanner skip(java.util.regex.Pattern pattern)
public Scanner skip(String pattern)
```

> 规范原文：Skips input that matches the specified pattern, ignoring delimiters. This method will skip input if an anchored match of the specified pattern succeeds. If a match to the specified pattern is not found at the current position, then no input is skipped and a NoSuchElementException is thrown. Since this method seeks to match the specified pattern starting at the scanner's current position, patterns…

> 其余重载：Skips input that matches a pattern constructed from the specified string. An invocation of this method of the form skip(pattern) behaves in exactly the same way as the invocation skip(Pattern.compile(pattern))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>a string specifying the pattern to skip over</dd>
</dl>

## 返回值

this scanner

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified pattern is not found | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#skip-Pattern, java.util.Scanner#skip-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员