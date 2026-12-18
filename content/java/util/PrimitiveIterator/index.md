---
title: PrimitiveIterator
compat: java.util.PrimitiveIterator
---

# PrimitiveIterator

**`PrimitiveIterator`** 是 `Iterator` 面向原始类型的特化基接口：为 `int`、`long`、`double` 三种值分别提供了 `OfInt`、`OfLong`、`OfDouble` 三个子接口，让迭代原始类型数据时不必逐个装箱。

## 描述

```java
public interface PrimitiveIterator<T, T_CONS> extends java.util.Iterator<T>
```

类型参数有两个：

- `T`：这个迭代器返回的元素类型，必须是某个原始类型的**包装类型**，例如原始类型 `int` 对应 `Integer`；
- `T_CONS`：对应的原始类型消费者类型，必须是 `T` 所对应的 `Consumer` 的原始类型特化，例如 `Integer` 对应 `IntConsumer`。

本接口只声明了一个方法 {{Jref java.util.PrimitiveIterator#forEachRemaining}}，接收 `T_CONS` 类型的原始类型消费者；三个特化子接口分别补充了不装箱的取值方法：

| 子接口 | 元素类型 | 取值方法 | 原始类型消费者 |
|---|---|---|---|
| {{Jref java.util.PrimitiveIterator#OfInt}} | `int` | `nextInt()` | `IntConsumer` |
| {{Jref java.util.PrimitiveIterator#OfLong}} | `long` | `nextLong()` | `LongConsumer` |
| {{Jref java.util.PrimitiveIterator#OfDouble}} | `double` | `nextDouble()` | `DoubleConsumer` |

### 装箱路径与原始类型路径

三个特化子接口对从 `Iterator` 继承来的 {{Jref java.util.Iterator#next}} 和 {{Jref java.util.Iterator#forEachRemaining}} 提供了默认实现：它们会把原始类型的值**装箱**成对应的包装类实例。装箱可能抵消使用原始类型特化本来能省下的开销，所以要避免装箱时应当改用对应的原始类型方法。例如：

- 用 `PrimitiveIterator.OfInt#nextInt()` 而不是 `PrimitiveIterator.OfInt#next()`；
- 用 `PrimitiveIterator.OfInt#forEachRemaining(IntConsumer)` 而不是 `PrimitiveIterator.OfInt#forEachRemaining(Consumer)`。

`OfLong`、`OfDouble` 同理。

用基于装箱的方法 `next()` 和 `forEachRemaining()` 迭代原始值时，元素被转换成包装类后再被访问，但这**不影响**它们的访问顺序。

实现说明：如果把布尔系统属性 `org.openjdk.java.util.stream.tripwire` 设为 `true`，在原始类型特化上发生装箱时会报告诊断警告。

## 示例

<!-- doctest java/util/PrimitiveIterator/PrimitiveIteratorBasics.java#class-demo -->
```java
PrimitiveIterator.OfInt boxed = new IntRange(1, 4);
final StringBuilder boxedOut = new StringBuilder();
while (boxed.hasNext()) {
    Integer v = boxed.next();
    boxedOut.append(v).append('(').append(v.getClass().getSimpleName()).append(") ");
}
System.out.println("经 Iterator.next() 装箱: " + boxedOut.toString().trim());
// => 经 Iterator.next() 装箱: 1(Integer) 2(Integer) 3(Integer)
PrimitiveIterator.OfInt primitive = new IntRange(1, 4);
final StringBuilder primitiveOut = new StringBuilder();
while (primitive.hasNext()) {
    primitiveOut.append(primitive.nextInt()).append(' ');
}
System.out.println("经 nextInt() 不装箱: " + primitiveOut.toString().trim());
// => 经 nextInt() 不装箱: 1 2 3
```
<!-- /doctest -->

同一个 `OfInt` 实现分别走两条路径：经 `Iterator.next()` 取到的是装箱后的 `Integer`，经 `nextInt()` 取到的是原始类型 `int`，不产生包装对象。

## 成员一览

{{Members java.util.PrimitiveIterator}}

## 版本兼容性

{{Compat java.util.PrimitiveIterator}}

{{MemberCompat java.util.PrimitiveIterator}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Iterator`](../Iterator/index.md) —— 通用的正向迭代器
- [`java.util.function.IntConsumer`](../function/IntConsumer/index.md) · `LongConsumer` · `DoubleConsumer` —— 原始类型的消费者函数式接口
- [`Spliterator.OfInt`](../Spliterator/OfInt/index.md) —— 原始类型的分割迭代器
