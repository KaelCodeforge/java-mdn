---
title: hasNextBoolean()
compat: java.util.Scanner#hasNextBoolean
generated: true
---

# hasNextBoolean()

`Scanner` 的 `hasNextBoolean` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean hasNextBoolean()
```

> 规范原文：Returns true if the next token in this scanner's input can be interpreted as a boolean value using a case insensitive pattern created from the string "true|false". The scanner does not advance past the input that matched

## 返回值

true if and only if this scanner's next token is a valid boolean value

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#hasNextBoolean}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员