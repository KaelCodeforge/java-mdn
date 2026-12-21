---
title: iterator()
compat: java.util.stream.LongStream#iterator
---

# iterator()

```java
public abstract PrimitiveIterator.OfLong iterator()
```

## 描述

返回遍历该流元素的 `PrimitiveIterator.OfLong`。

用 `hasNext()` 判断是否还有元素，用 `nextLong()` 取下一个 `long`（返回基本类型，不装箱）；继承的 `forEachRemaining(LongConsumer)` 可以批量消费剩余元素。

这是从 `BaseStream` 重写的终结操作：调用后流被消费，迭代器按流的遇到顺序返回元素（并行流的迭代器不保证遇到顺序）。需要手动控制步进、提前停止时用它；一次性遍历用 `forEach` 更方便。

## 返回值

返回该流的元素迭代器，类型为 `PrimitiveIterator.OfLong`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#iterator-basic -->
```java
PrimitiveIterator.OfLong it = LongStream.of(10L, 20L, 30L).iterator();
long iterSum = 0L;
StringBuilder seen = new StringBuilder();
while (it.hasNext()) {
    long v = it.nextLong();
    iterSum += v;
    seen.append(v).append(' ');
}
System.out.println("nextLong 依次取出：" + seen.toString().trim());
// => nextLong 依次取出：10 20 30
System.out.println("iterator 遍历求和 = " + iterSum);
// => iterator 遍历求和 = 60
PrimitiveIterator.OfLong it2 = LongStream.rangeClosed(1L, 3L).iterator();
long[] sum = {0L};
it2.forEachRemaining((long v) -> sum[0] += v);
System.out.println("forEachRemaining 求和 = " + sum[0]);
// => forEachRemaining 求和 = 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#iterator}}

## 参见

- {{Jref java.util.stream.LongStream#spliterator}}：并行遍历用的分割迭代器
- {{Jref java.util.stream.LongStream#forEach}}：对每个元素执行动作
- {{Jref java.util.stream.LongStream#toArray}}：直接把元素收集到数组
- [`LongStream`](../index.md) —— 这个类型的全部成员
