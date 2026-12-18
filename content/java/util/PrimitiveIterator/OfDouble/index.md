---
title: OfDouble
compat: java.util.PrimitiveIterator#OfDouble
---

# OfDouble

专用于 `double` 值的迭代器：在普通 `Iterator<Double>` 的基础上增加不装箱的 `nextDouble()`，并用 `DoubleConsumer` 提供不装箱的 `forEachRemaining`。

## 语法

```java
public static interface OfDouble extends java.util.PrimitiveIterator<java.lang.Double, java.util.function.DoubleConsumer>
```

## 描述

`OfDouble` 是 `PrimitiveIterator` 针对 `double` 的特化接口，`PrimitiveIterator<Double, DoubleConsumer>` 的类型参数正好对应：

- **需要实现的方法**：`hasNext()`（继承自 `Iterator`）和 `nextDouble()`，后者返回下一个 `double`，迭代结束时抛 `NoSuchElementException`；
- **`forEachRemaining(DoubleConsumer action)`**：默认实现反复调用 `action.accept(nextDouble())`，逐个处理剩余元素，不装箱；行为等价于 `while (hasNext()) action.accept(nextDouble());`；
- **`next()`**：继承自 `Iterator` 的版本被重写为默认方法，调用 `nextDouble()` 再把结果装箱成 `Double` 返回；
- **`forEachRemaining(Consumer<? super Double> action)`**：如果传入的动作本身就是 `DoubleConsumer`，直接转交给 `forEachRemaining(DoubleConsumer)`；否则把每个元素装箱后再交给它。

日常使用应优先调用 `nextDouble()` 和 `forEachRemaining(DoubleConsumer)`，避免装箱带来的开销；只有需要把迭代器当普通 `Iterator<Double>` 用时才走 `next()` 和 `forEachRemaining(Consumer)`，而装箱并不影响元素被访问的顺序。

JDK 内部提供了一个诊断开关：将布尔系统属性 `org.openjdk.java.util.stream.tripwire` 设为 `true` 时，在 `OfDouble` 这类原始类型特化上发生装箱会打印诊断警告。

## 示例

<!-- doctest java/util/PrimitiveIterator/PrimitiveIteratorBasics.java#of-double -->
```java
PrimitiveIterator.OfDouble doubles = new DoubleRange(1.5, 2.25);
System.out.println("nextDouble: " + doubles.nextDouble());
// => nextDouble: 1.5
System.out.println("下一个: " + doubles.nextDouble());
// => 下一个: 2.25
System.out.println("hasNext: " + doubles.hasNext());
// => hasNext: false
Double boxedDouble = new DoubleRange(3.5).next();
System.out.println("next() 装箱: " + boxedDouble + "，类型 " + boxedDouble.getClass().getSimpleName());
// => next() 装箱: 3.5，类型 Double
```
<!-- /doctest -->

实现 `PrimitiveIterator.OfDouble` 的自定义数组迭代器：用 `nextDouble()` 取原始类型值，用继承来的 `next()` 取到的则是装箱后的 `Double`。

## 版本兼容性

{{Compat java.util.PrimitiveIterator#OfDouble}}

## 参见

- {{Jref java.util.PrimitiveIterator#OfInt}} —— 专用于 `int` 的特化接口
- {{Jref java.util.PrimitiveIterator#OfLong}} —— 专用于 `long` 的特化接口
- {{Jref java.util.PrimitiveIterator#forEachRemaining}} —— 接口声明的原始类型消费方法
- [`PrimitiveIterator`](../index.md) —— 这个嵌套类型的所属接口
