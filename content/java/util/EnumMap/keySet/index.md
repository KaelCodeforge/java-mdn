---
title: keySet()
compat: java.util.EnumMap#keySet
generated: true
---

# keySet()

`EnumMap` 的 `keySet` 是实例方法，不接收参数，返回 `Set<K>`。

```java
public Set<K> keySet()
```

> 规范原文：This field is initialized to contain an instance of the entry set view the first time this view is requested. The view is stateless, so there's no reason to create more than one

## 返回值

返回 `Set<K>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#keySet}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员