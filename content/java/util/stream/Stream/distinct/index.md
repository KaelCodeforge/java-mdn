---
title: distinct()
compat: java.util.stream.Stream#distinct
generated: true
---

# distinct()

按 equals 去重，保留第一次出现的位置

`Stream` 的 `distinct` 是实例方法，不接收参数，返回 `Stream<T>`。

```java
public abstract Stream<T> distinct()
```

## 返回值

返回 `Stream<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#distinct}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员