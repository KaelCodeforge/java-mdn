---
title: add()
compat: java.util.Queue#add
generated: true
---

# add()

入队，容量满了抛异常，所以一般用 offer

`Queue` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public abstract boolean add(E)
```

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Queue#add}}

## 参见

- {{Jref java.util.Queue#element}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Queue#offer}} —— 同类的方法，放在一起看更清楚
- [`Queue`](../index.md) —— 这个类型的全部成员