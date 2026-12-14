---
title: iterator()
compat: java.util.List#iterator
generated: true
---

# iterator()

拿到迭代器，边遍历边删只能用它的 remove

`List` 的 `iterator` 是实例方法，不接收参数，返回 `Iterator<E>`。

```java
public abstract Iterator<E> iterator()
```

## 返回值

返回 `Iterator<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#iterator}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员