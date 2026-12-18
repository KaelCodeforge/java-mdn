---
title: OfDouble
compat: java.util.Spliterator#OfDouble
---

# OfDouble

`Spliterator.OfDouble` 是 `Spliterator` 里声明的嵌套接口，表示**专门遍历 `double` 值**的 Spliterator，避免每个元素都装箱成 `Double`。

## 语法

```java
public static interface OfDouble extends java.util.Spliterator$OfPrimitive<java.lang.Double, java.util.function.DoubleConsumer, java.util.Spliterator$OfDouble>
```

## 描述

它继承自 {{Jref java.util.Spliterator#OfPrimitive}} 的 `OfPrimitive<Double, DoubleConsumer, OfDouble>`，把三个类型参数都固定下来：`trySplit()` 返回 `OfDouble`，`tryAdvance(DoubleConsumer)` 接收基本类型消费者，`forEachRemaining(DoubleConsumer)` 的默认实现反复调用 `tryAdvance` 直到返回 `false`。

从 `Spliterator<Double>` 继承来的两个装箱版方法也有默认实现：`tryAdvance(Consumer<? super Double>)` 和 `forEachRemaining(Consumer<? super Double>)`。如果传入的 `action` 本身就是 `DoubleConsumer` 实例，会直接强转后转交给基本类型版本；否则把它适配成 `DoubleConsumer`，在调用时把参数装箱。装箱可能抵消基本类型特化带来的性能优势，所以应当优先使用接收 `DoubleConsumer` 的重载。

可以用 `Arrays.spliterator(double[])` 或 `Spliterators.spliterator(double[], int)` 这类工厂方法取得 `OfDouble` 实例。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#OfDouble-basic -->
```java
{
Spliterator.OfDouble sp = Arrays.spliterator(new double[]{1.5, 2.5, 3.0});
double[] sum = {0.0};
sp.forEachRemaining((DoubleConsumer) v -> sum[0] += v);
System.out.println("全部相加 -> " + sum[0]);
// => 全部相加 -> 7.0
Spliterator.OfDouble source = Arrays.spliterator(new double[]{1.0, 2.0, 3.0, 4.0});
Spliterator.OfDouble prefix = source.trySplit();
List<Double> prefixItems = new ArrayList<Double>();
prefix.forEachRemaining((DoubleConsumer) v -> prefixItems.add(v));
System.out.println("trySplit 前缀 -> " + prefixItems + "，原 spliterator 剩余 estimateSize=" + source.estimateSize());
// => trySplit 前缀 -> [1.0, 2.0]，原 spliterator 剩余 estimateSize=2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#OfDouble}}

## 参见

- {{Jref java.util.Spliterator#OfInt}}：`int` 值的特化
- {{Jref java.util.Spliterator#OfLong}}：`long` 值的特化
- {{Jref java.util.Spliterator#OfPrimitive}}：基本类型特化的通用形状
- {{Jref java.util.Spliterator#tryAdvance}}：逐个遍历
- {{Jref java.util.Spliterator#forEachRemaining}}：批量遍历剩余元素
- [`Spliterator`](../index.md)：这个接口的全部成员
