---
title: add()
compat: java.util.Collection#add
generated: true
---

# add()

放一个元素进去，不允许重复的实现里已经有了会返回 false

`Collection` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public abstract boolean add(E)
```

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collection#add}}

## 参见

- {{Jref java.util.Collection#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collection#clear}} —— 同类的方法，放在一起看更清楚
- [`Collection`](../index.md) —— 这个类型的全部成员