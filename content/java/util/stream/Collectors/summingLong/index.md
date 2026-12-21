---
title: summingLong()
compat: java.util.stream.Collectors#summingLong
---

# summingLong()

```java
public static Collector<T, ?, Long> summingLong(java.util.function.ToLongFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`summingLong`** 返回一个对每个输入元素应用 `long` 映射函数并求总和的收集器，结果为 `Long`。没有元素时结果为 `0`。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待相加的 <code>long</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Long>`，收集结果是所有映射值之和；输入为空时返回 `0L`。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summingLong-basic -->
```java
Long total = Stream.of(1_000_000_000L, 2_000_000_000L, 3_000_000_000L)
        .collect(Collectors.summingLong(x -> x));
System.out.println("long 总和 = " + total + "，类型 = " + total.getClass().getSimpleName());
// => long 总和 = 6000000000，类型 = Long
System.out.println("空流 = " + Stream.<Long>empty().collect(Collectors.summingLong(x -> x)));
// => 空流 = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summingLong}}

## 参见

- {{Jref java.util.stream.Collectors#summingInt}}：整数求和
- {{Jref java.util.stream.Collectors#summingDouble}}：双精度求和
- {{Jref java.util.stream.Collectors#averagingLong}}：求平均
- {{Jref java.util.stream.Collectors#summarizingLong}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
