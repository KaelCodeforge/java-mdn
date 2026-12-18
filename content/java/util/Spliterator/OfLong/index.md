---
title: OfLong
compat: java.util.Spliterator#OfLong
---

# OfLong

`Spliterator.OfLong` 是 `Spliterator` 里声明的嵌套接口，表示**专门遍历 `long` 值**的 Spliterator，避免每个元素都装箱成 `Long`。

## 语法

```java
public static interface OfLong extends java.util.Spliterator.OfPrimitive<java.lang.Long, java.util.function.LongConsumer, java.util.Spliterator.OfLong>
```

## 描述

它继承自 {{Jref java.util.Spliterator#OfPrimitive}} 的 `OfPrimitive<Long, LongConsumer, OfLong>`，把三个类型参数都固定下来：`trySplit()` 返回 `OfLong`，`tryAdvance(LongConsumer)` 接收基本类型消费者，`forEachRemaining(LongConsumer)` 的默认实现反复调用 `tryAdvance` 直到返回 `false`。

从 `Spliterator<Long>` 继承来的两个装箱版方法也有默认实现：`tryAdvance(Consumer<? super Long>)` 和 `forEachRemaining(Consumer<? super Long>)`。如果传入的 `action` 本身就是 `LongConsumer` 实例，会直接强转后转交给基本类型版本；否则把它适配成 `LongConsumer`，在调用时把参数装箱。装箱可能抵消基本类型特化带来的性能优势，所以应当优先使用接收 `LongConsumer` 的重载。

可以用 `Arrays.spliterator(long[])` 或 `Spliterators.spliterator(long[], int)` 这类工厂方法取得 `OfLong` 实例。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#OfLong-basic -->
```java
{
Spliterator.OfLong sp = Arrays.spliterator(new long[]{1L, 2L, 3L});
long[] sum = {0L};
boolean has = sp.tryAdvance((LongConsumer) v -> sum[0] += v);
System.out.println("tryAdvance 返回 " + has + "，第一个值 " + sum[0]);
// => tryAdvance 返回 true，第一个值 1
sp.forEachRemaining((LongConsumer) v -> sum[0] += v);
System.out.println("剩余全部消费后总和 -> " + sum[0]);
// => 剩余全部消费后总和 -> 6
Spliterator.OfLong source = Arrays.spliterator(new long[]{10L, 20L, 30L, 40L});
Spliterator.OfLong prefix = source.trySplit();
List<Long> prefixItems = new ArrayList<Long>();
prefix.forEachRemaining((LongConsumer) v -> prefixItems.add(v));
System.out.println("trySplit 前缀 -> " + prefixItems + "，原 spliterator 剩余 -> " + source.estimateSize());
// => trySplit 前缀 -> [10, 20]，原 spliterator 剩余 -> 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#OfLong}}

## 参见

- {{Jref java.util.Spliterator#OfInt}}：`int` 值的特化
- {{Jref java.util.Spliterator#OfDouble}}：`double` 值的特化
- {{Jref java.util.Spliterator#OfPrimitive}}：基本类型特化的通用形状
- {{Jref java.util.Spliterator#tryAdvance}}：逐个遍历
- {{Jref java.util.Spliterator#forEachRemaining}}：批量遍历剩余元素
- [`Spliterator`](../index.md)：这个接口的全部成员
