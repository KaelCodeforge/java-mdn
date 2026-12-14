---
title: unordered()
compat: java.util.stream.BaseStream#unordered
generated: true
---

# unordered()

声明顺序无关，去重和 limit 能更快

`BaseStream` 的 `unordered` 是实例方法，不接收参数，返回 `S`。

```java
public abstract S unordered()
```

## 返回值

返回 `S`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.BaseStream#unordered}}

## 参见

- {{Jref java.util.stream.BaseStream#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.BaseStream#isParallel}} —— 同类的方法，放在一起看更清楚
- [`BaseStream`](../index.md) —— 这个类型的全部成员