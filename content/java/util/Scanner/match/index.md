---
title: match()
compat: java.util.Scanner#match
generated: true
---

# match()

`Scanner` 的 `match` 是实例方法，不接收参数，返回 `MatchResult`。

```java
public MatchResult match()
```

> 规范原文：Returns the match result of the last scanning operation performed by this scanner. This method throws IllegalStateException if no match has been performed, or if the last match was not successful. The various nextmethods of Scanner make a match result available if they complete without throwing an exception. For instance, after an invocation of the #nextInt method that returned an int, this method…

## 返回值

a match result for the last match operation

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If no match result is available | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#match}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员