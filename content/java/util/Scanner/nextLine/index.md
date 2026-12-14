---
title: nextLine()
compat: java.util.Scanner#nextLine
generated: true
---

# nextLine()

`Scanner` 的 `nextLine` 是实例方法，不接收参数，返回 `String`。

```java
public String nextLine()
```

> 规范原文：Advances this scanner past the current line and returns the input that was skipped. This method returns the rest of the current line, excluding any line separator at the end. The position is set to the beginning of the next line. Since this method continues to search through the input looking for a line separator, it may buffer all of the input searching for the line to skip if no line separators…

## 返回值

the line that was skipped

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if no line was found | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextLine}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员