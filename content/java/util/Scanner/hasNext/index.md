---
title: hasNext()
compat: java.util.Scanner#hasNext
generated: true
---

# hasNext()

`Scanner` 的 `hasNext` 是实例方法，不接收参数，返回 `boolean`，共 3 个重载。

```java
public boolean hasNext()
public boolean hasNext(java.util.regex.Pattern pattern)
public boolean hasNext(String pattern)
```

> 规范原文：Returns true if this scanner has another token in its input. This method may block while waiting for input to scan. The scanner does not advance past any input

> 其余重载：Returns true if the next complete token matches the specified pattern. A complete token is prefixed and postfixed by input that matches the delimiter pattern. This method may block while waiting for input. The scanner does not advance past any input

> 其余重载：Returns true if the next token matches the pattern constructed from the specified string. The scanner does not advance past any input. An invocation of this method of the form hasNext(pattern) behaves in exactly the same way as the invocation hasNext(Pattern.compile(pattern))

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>the pattern to scan for</dd>
</dl>

## 返回值

- true if and only if this scanner has another token
- true if and only if this scanner has another token matching the specified pattern

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#hasNext, java.util.Scanner#hasNext-Pattern, java.util.Scanner#hasNext-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员