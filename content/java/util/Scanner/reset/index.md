---
title: reset()
compat: java.util.Scanner#reset
generated: true
---

# reset()

`Scanner` 的 `reset` 是实例方法，不接收参数，返回 `Scanner`。

```java
public Scanner reset()
```

> 规范原文：Resets this scanner. Resetting a scanner discards all of its explicit state information which may have been changed by invocations of #useDelimiter, #useLocale, or #useRadix. An invocation of this method of the form scanner.reset() behaves in exactly the same way as the invocation &lt;blockquote&gt;&lt;pre&gt;scanner.useDelimiter("\\p{javaWhitespace+") .useLocale(Locale.getDefault(Locale.Category.…

## 返回值

this scanner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#reset}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员