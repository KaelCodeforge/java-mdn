---
title: forEachRemaining()
compat: java.util.PrimitiveIterator#forEachRemaining
---

# forEachRemaining()

```java
public abstract void forEachRemaining(T_CONS action)
```

## 描述

对每个剩余元素执行给定的动作，按迭代顺序依次处理，直到全部元素处理完或动作抛出异常。这里的 `action` 是**原始类型消费者**（如 `IntConsumer`），元素直接以原始类型传入，不经过装箱。

这是 `PrimitiveIterator` 声明的抽象方法，与方法签名里的类型参数 `T_CONS` 对应；各原始类型特化接口提供了同类型的默认实现：

- `OfInt`：`forEachRemaining(IntConsumer action)`，内部等价于 `while (hasNext()) action.accept(nextInt());`
- `OfLong`：`forEachRemaining(LongConsumer action)`，内部等价于 `while (hasNext()) action.accept(nextLong());`
- `OfDouble`：`forEachRemaining(DoubleConsumer action)`，内部等价于 `while (hasNext()) action.accept(nextDouble());`

各特化接口还重写了继承自 `Iterator` 的 `forEachRemaining(Consumer<? super T>)`：如果传入的动作本身就是对应的 `IntConsumer` / `LongConsumer` / `DoubleConsumer`，直接走原始类型版本；否则把动作包装成原始类型消费者，每取一个元素装箱再交给它。使用原始类型版本可以避免这部分装箱开销。

动作中抛出的错误或运行时异常会原样传给调用方，后续元素不再处理。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个剩余元素执行的动作，类型为对应原始类型的消费者（如 <code>IntConsumer</code>）。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 执行时抛出错误或运行时异常 | 原样传给调用方 |

## 示例

<!-- doctest java/util/PrimitiveIterator/PrimitiveIteratorBasics.java#forEach-remaining -->
```java
PrimitiveIterator.OfInt ints2 = new IntRange(1, 5);
System.out.println("先取一个: " + ints2.nextInt());
// => 先取一个: 1
final StringBuilder r1 = new StringBuilder();
ints2.forEachRemaining((int v) -> r1.append(v).append(' '));
System.out.println("IntConsumer 剩余: " + r1.toString().trim());
// => IntConsumer 剩余: 2 3 4
PrimitiveIterator<Integer, IntConsumer> base = new IntRange(6, 8);
final StringBuilder r2 = new StringBuilder();
base.forEachRemaining((IntConsumer) (v -> r2.append(v).append(' ')));
System.out.println("T_CONS 剩余: " + r2.toString().trim());
// => T_CONS 剩余: 6 7
PrimitiveIterator.OfInt boxedAction = new IntRange(9, 11);
final StringBuilder r3 = new StringBuilder();
boxedAction.forEachRemaining((Integer v) -> r3.append(v).append(' '));
System.out.println("Consumer 剩余: " + r3.toString().trim());
// => Consumer 剩余: 9 10
PrimitiveIterator.OfLong longs2 = new LongRange(20L, 22L);
final StringBuilder r4 = new StringBuilder();
longs2.forEachRemaining((long v) -> r4.append(v).append(' '));
System.out.println("LongConsumer 剩余: " + r4.toString().trim());
// => LongConsumer 剩余: 20 21
PrimitiveIterator.OfDouble doubles2 = new DoubleRange(0.5, 1.5);
final StringBuilder r5 = new StringBuilder();
doubles2.forEachRemaining((double v) -> r5.append(v).append(' '));
System.out.println("DoubleConsumer 剩余: " + r5.toString().trim());
// => DoubleConsumer 剩余: 0.5 1.5
try {
    new IntRange(1, 2).forEachRemaining((IntConsumer) null);
} catch (NullPointerException e) {
    System.out.println("action 为 null: " + e.getClass().getSimpleName());
// => action 为 null: NullPointerException
}
```
<!-- /doctest -->

这里对比了同一次迭代的几种写法：先取一个后用 `IntConsumer` 处理剩余元素；通过 `PrimitiveIterator<Integer, IntConsumer>` 调用本页的 `T_CONS` 版本；用 `Consumer<? super Integer>` 触发装箱路径；以及 `OfLong` / `OfDouble` 的原始类型消费者。传 `null` 动作会抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.PrimitiveIterator#forEachRemaining}}

## 参见

- {{Jref java.util.Iterator#forEachRemaining}} —— 接收 `Consumer` 的通用版本
- {{Jref java.util.PrimitiveIterator#OfInt}} · {{Jref java.util.PrimitiveIterator#OfLong}} · {{Jref java.util.PrimitiveIterator#OfDouble}} —— 各原始类型的特化接口
- [`PrimitiveIterator`](../index.md) —— 这个接口的全部成员
