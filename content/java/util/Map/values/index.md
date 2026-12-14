---
title: values()
compat: java.util.Map#values
generated: true
---

# values()

拿到所有值的集合视图，值可以重复

`Map` 的 `values` 是实例方法，不接收参数，返回 `Collection<V>`。

```java
public abstract Collection<V> values()
```

## 返回值

返回 `Collection<V>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#values}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员