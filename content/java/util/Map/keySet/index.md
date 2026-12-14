---
title: keySet()
compat: java.util.Map#keySet
generated: true
---

# keySet()

拿到所有键的集合视图，想只遍历键就用它

`Map` 的 `keySet` 是实例方法，不接收参数，返回 `Set<K>`。

```java
public abstract Set<K> keySet()
```

## 返回值

返回 `Set<K>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#keySet}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员