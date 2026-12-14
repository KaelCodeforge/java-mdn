---
title: nextBoolean()
compat: java.util.Scanner#nextBoolean
generated: true
---

# nextBoolean()

`Scanner` 的 `nextBoolean` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean nextBoolean()
```

> 规范原文：Scans the next token of the input into a boolean value and returns that value. This method will throw InputMismatchException if the next token cannot be translated into a valid boolean value. If the match is successful, the scanner advances past the input that matched

## 返回值

the boolean scanned from the input

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the next token is not a valid boolean | `InputMismatchException` |
| if input is exhausted | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextBoolean}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员