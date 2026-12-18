---
title: OfLong
compat: java.util.PrimitiveIterator#OfLong
---

# OfLong

专用于 `long` 值的迭代器：在普通 `Iterator<Long>` 的基础上增加不装箱的 `nextLong()`，并用 `LongConsumer` 提供不装箱的 `forEachRemaining`。

## 语法

```java
public static interface OfLong extends java.util.PrimitiveIterator<java.lang.Long, java.util.function.LongConsumer>
```

## 描述

`OfLong` 是 `PrimitiveIterator` 针对 `long` 的特化接口，`PrimitiveIterator<Long, LongConsumer>` 的类型参数正好对应：

- **需要实现的方法**：`hasNext()`（继承自 `Iterator`）和 `nextLong()`，后者返回下一个 `long`，迭代结束时抛 `NoSuchElementException`；
- **`forEachRemaining(LongConsumer action)`**：默认实现反复调用 `action.accept(nextLong())`，逐个处理剩余元素，不装箱；行为等价于 `while (hasNext()) action.accept(nextLong());`；
- **`next()`**：继承自 `Iterator` 的版本被重写为默认方法，调用 `nextLong()` 再把结果装箱成 `Long` 返回；
- **`forEachRemaining(Consumer<? super Long> action)`**：如果传入的动作本身就是 `LongConsumer`，直接转交给 `forEachRemaining(LongConsumer)`；否则把每个元素装箱后再交给它。

日常使用应优先调用 `nextLong()` 和 `forEachRemaining(LongConsumer)`，避免装箱带来的开销；只有需要把迭代器当普通 `Iterator<Long>` 用时才走 `next()` 和 `forEachRemaining(Consumer)`，而装箱并不影响元素被访问的顺序。

JDK 内部提供了一个诊断开关：将布尔系统属性 `org.openjdk.java.util.stream.tripwire` 设为 `true` 时，在 `OfLong` 这类原始类型特化上发生装箱会打印诊断警告。

## 示例

<!-- doctest java/util/PrimitiveIterator/PrimitiveIteratorBasics.java#of-long -->
```java
PrimitiveIterator.OfLong longs = new LongRange(100L, 102L);
System.out.println("nextLong: " + longs.nextLong());
// => nextLong: 100
System.out.println("下一个: " + longs.nextLong());
// => 下一个: 101
System.out.println("hasNext: " + longs.hasNext());
// => hasNext: false
Long boxedLong = new LongRange(5L, 6L).next();
System.out.println("next() 装箱: " + boxedLong + "，类型 " + boxedLong.getClass().getSimpleName());
// => next() 装箱: 5，类型 Long
```
<!-- /doctest -->

实现 `PrimitiveIterator.OfLong` 的自定义范围迭代器：用 `nextLong()` 取原始类型值，用继承来的 `next()` 取到的则是装箱后的 `Long`。

## 版本兼容性

{{Compat java.util.PrimitiveIterator#OfLong}}

## 参见

- {{Jref java.util.PrimitiveIterator#OfInt}} —— 专用于 `int` 的特化接口
- {{Jref java.util.PrimitiveIterator#OfDouble}} —— 专用于 `double` 的特化接口
- {{Jref java.util.PrimitiveIterator#forEachRemaining}} —— 接口声明的原始类型消费方法
- [`PrimitiveIterator`](../index.md) —— 这个嵌套类型的所属接口
