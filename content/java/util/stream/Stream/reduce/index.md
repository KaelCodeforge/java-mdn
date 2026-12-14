---
title: reduce()
compat: java.util.stream.Stream#reduce
generated: true
---

# reduce()

把元素折叠成一个值：带种子的是累积，不带种子返回 Optional

`Stream` 的 `reduce` 是实例方法，接收 1 个参数，返回 `Optional<T>`，共 3 个重载。

```java
public abstract Optional<T> reduce(java.util.function.BinaryOperator<T>)
public abstract U reduce(U, java.util.function.BiFunction<U, ? super T, U>, java.util.function.BinaryOperator<U>)
public abstract T reduce(T, java.util.function.BinaryOperator<T>)
```

## 返回值

返回 `Optional<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#reduce-BinaryOperator, java.util.stream.Stream#reduce-T-BiFunctionU-superT-U-BinaryOperator, java.util.stream.Stream#reduce-T-BinaryOperator}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员