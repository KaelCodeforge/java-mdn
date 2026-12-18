---
title: iterator()
compat: java.util.stream.DoubleStream#iterator
---

# iterator()

```java
public abstract PrimitiveIterator.OfDouble iterator()
```

## 描述

`iterator` 返回一个用于遍历本流元素的基础类型迭代器 `PrimitiveIterator.OfDouble`。它是继承自 `BaseStream` 的终结操作：调用后本流被消费，不能再用于其它终结操作。

可用 `hasNext()`、`nextDouble()`（或 `next()`）逐个取出 `double` 元素，不需要装箱。迭代器按流的遇到顺序返回元素。若只需要遍历一遍并执行动作，`forEach` 或 `forEachOrdered` 更直接。

## 返回值

返回本流的元素迭代器 `PrimitiveIterator.OfDouble`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#iterator-basic -->
```java
PrimitiveIterator.OfDouble it = DoubleStream.of(1.5, 2.5, 3.5).iterator();
while (it.hasNext()) {
    System.out.println("下一个: " + it.nextDouble());
// => 下一个: 1.5
}
PrimitiveIterator.OfDouble it2 = DoubleStream.of(1.5, 2.5).iterator();
System.out.println("next: " + it2.next());
// => 下一个: 2.5
System.out.println("还有下一个: " + it2.hasNext());
// => 下一个: 3.5
// => next: 1.5
// => 还有下一个: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#iterator}}

## 参见

- {{Jref java.util.stream.DoubleStream#spliterator}}：返回可拆分的分割迭代器
- {{Jref java.util.stream.DoubleStream#forEach}}：对每个元素执行动作
- {{Jref java.util.stream.DoubleStream#toArray}}：收集成 <code>double[]</code>
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
