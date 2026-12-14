---
title: size()
compat: java.util.WeakHashMap#size
generated: true
---

# size()

`WeakHashMap` 的 `size` 是实例方法，不接收参数，返回 `int`。

```java
public int size()
```

> 规范原文：Returns the number of key-value mappings in this map. This result is a snapshot, and may not reflect unprocessed entries that will be removed before next attempted access because they are no longer referenced

## 返回值

返回 `int`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.WeakHashMap#size}}

## 参见

- {{Jref java.util.WeakHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.WeakHashMap#containsKey}} —— 同类的方法，放在一起看更清楚
- [`WeakHashMap`](../index.md) —— 这个类型的全部成员