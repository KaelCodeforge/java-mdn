---
title: OfInt
compat: java.util.Spliterator#OfInt
---

# OfInt

`Spliterator.OfInt` 是 `Spliterator` 里声明的嵌套接口，表示**专门遍历 `int` 值**的 Spliterator，避免每个元素都装箱成 `Integer`。

## 语法

```java
public static interface OfInt extends java.util.Spliterator.OfPrimitive<java.lang.Integer, java.util.function.IntConsumer, java.util.Spliterator.OfInt>
```

## 描述

它继承自 {{Jref java.util.Spliterator#OfPrimitive}} 的 `OfPrimitive<Integer, IntConsumer, OfInt>`，把三个类型参数都固定下来：`trySplit()` 返回 `OfInt`，`tryAdvance(IntConsumer)` 接收基本类型消费者，`forEachRemaining(IntConsumer)` 的默认实现反复调用 `tryAdvance` 直到返回 `false`。

从 `Spliterator<Integer>` 继承来的两个装箱版方法也有默认实现：`tryAdvance(Consumer<? super Integer>)` 和 `forEachRemaining(Consumer<? super Integer>)`。如果传入的 `action` 本身就是 `IntConsumer` 实例，会直接强转后转交给基本类型版本；否则把它适配成 `IntConsumer`，在调用时把参数装箱。装箱可能抵消基本类型特化带来的性能优势，所以应当优先使用接收 `IntConsumer` 的重载。

可以用 `Arrays.spliterator(int[])` 或 `Spliterators.spliterator(int[], int)` 这类工厂方法取得 `OfInt` 实例；对基本类型数组的流操作底层也用它。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#OfInt-basic -->
```java
{
Spliterator.OfInt sp = Arrays.spliterator(new int[]{10, 20, 30, 40});
List<Integer> taken = new ArrayList<Integer>();
boolean has = sp.tryAdvance((IntConsumer) v -> taken.add(v));
System.out.println("tryAdvance 返回 " + has + "，取到 -> " + taken);
// => tryAdvance 返回 true，取到 -> [10]
Spliterator.OfInt prefix = sp.trySplit();
List<Integer> prefixItems = new ArrayList<Integer>();
prefix.forEachRemaining((IntConsumer) v -> prefixItems.add(v));
List<Integer> restItems = new ArrayList<Integer>();
sp.forEachRemaining((IntConsumer) v -> restItems.add(v));
System.out.println("trySplit 前缀 -> " + prefixItems + "，剩余 -> " + restItems);
// => trySplit 前缀 -> [20]，剩余 -> [30, 40]
System.out.println("含 SIZED | SUBSIZED | ORDERED -> "
        + sp.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED | Spliterator.ORDERED));
// => 含 SIZED | SUBSIZED | ORDERED -> true
Spliterator.OfInt boxed = Arrays.spliterator(new int[]{1, 2});
List<Integer> boxedItems = new ArrayList<Integer>();
boxed.tryAdvance((Consumer<Integer>) v -> boxedItems.add(v));
System.out.println("用 Consumer<Integer> 重载（装箱）-> " + boxedItems);
// => 用 Consumer<Integer> 重载（装箱）-> [1]
try {
    Arrays.spliterator(new int[]{1}).tryAdvance((IntConsumer) null);
} catch (NullPointerException ex) {
    System.out.println("IntConsumer 为 null -> NullPointerException");
// => IntConsumer 为 null -> NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#OfInt}}

## 参见

- {{Jref java.util.Spliterator#OfLong}}：`long` 值的特化
- {{Jref java.util.Spliterator#OfDouble}}：`double` 值的特化
- {{Jref java.util.Spliterator#OfPrimitive}}：基本类型特化的通用形状
- {{Jref java.util.Spliterator#tryAdvance}}：逐个遍历
- {{Jref java.util.Spliterator#forEachRemaining}}：批量遍历剩余元素
- [`Spliterator`](../index.md)：这个接口的全部成员
