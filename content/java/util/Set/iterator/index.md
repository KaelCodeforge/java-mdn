---
title: iterator()
compat: java.util.Set#iterator
generated: true
---

# iterator()

拿到迭代器，边遍历边删只能用它的 remove

`Set` 的 `iterator` 是实例方法，不接收参数，返回 `Iterator<E>`。

```java
public abstract Iterator<E> iterator()
```

## 返回值

返回 `Iterator<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Set#iterator}}

## 参见

- {{Jref java.util.Set#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Set#addAll}} —— 同类的方法，放在一起看更清楚
- [`Set`](../index.md) —— 这个类型的全部成员