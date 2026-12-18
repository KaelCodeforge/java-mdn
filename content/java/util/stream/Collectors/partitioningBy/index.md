---
title: partitioningBy()
compat: java.util.stream.Collectors#partitioningBy
---

# partitioningBy()

```java
public static Collector<T, ?, Map<Boolean, List<T>>> partitioningBy(java.util.function.Predicate<? super T> predicate)
public static Collector<T, ?, Map<Boolean, D>> partitioningBy(java.util.function.Predicate<? super T> predicate, java.util.stream.Collector<? super T, A, D> downstream)
```

## 描述

`Collectors` 的 **`partitioningBy`** 返回一个按 `Predicate` 把输入元素分成两个分区的收集器，组织成 `Map<Boolean, List<T>>`，共 2 个重载：

- `partitioningBy(predicate)`：条件为 `true` 的元素放进 `true` 分区，其余放进 `false` 分区，每个分区是一个 `List`。
- `partitioningBy(predicate, downstream)`：对每个分区再用下游收集器归约，得到 `Map<Boolean, D>`。

结果映射**始终同时包含 `true` 和 `false` 两个键**：即使某个分区没有任何元素，也会保留对应键，值是对应下游收集器的初始结果（单参数时为空列表，求和时为 `0` 等）。对返回的 `Map` 的具体类型、可变性、可序列化性或线程安全性不作保证。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>用于分类的谓词，返回 <code>true</code> 的元素进入 <code>true</code> 分区。</dd>
<dt><code>downstream</code></dt>
<dd>下游收集器，对每个分区内的元素做归约，结果类型为 <code>D</code>。</dd>
</dl>

## 返回值

返回收集器，结果是 `Map<Boolean, ...>`：

- 单参数重载返回 `Collector<T, ?, Map<Boolean, List<T>>>`。
- 双参数重载返回 `Collector<T, ?, Map<Boolean, D>>`。

结果映射始终同时包含 `true` 和 `false` 两个键。

## 示例

**基本分区与固定两个键**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#partitioningBy-basic -->
```java
Map<Boolean, List<Integer>> evenOdd = Stream.of(1, 2, 3, 4, 5)
        .collect(Collectors.partitioningBy(n -> n % 2 == 0));
System.out.println("偶数 = " + evenOdd.get(true));
// => 偶数 = [2, 4]
System.out.println("奇数 = " + evenOdd.get(false));
// => 奇数 = [1, 3, 5]
System.out.println("键的个数 = " + evenOdd.size());
// => 键的个数 = 2
```
<!-- /doctest -->

**空流仍保留两个分区**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#partitioningBy-empty -->
```java
Map<Boolean, List<Integer>> emptyPart = Stream.<Integer>empty()
        .collect(Collectors.partitioningBy(n -> n > 0));
System.out.println("空流 true 分区 = " + emptyPart.get(true) + "，false 分区 = " + emptyPart.get(false));
// => 空流 true 分区 = []，false 分区 = []
System.out.println("true/false 两个键都在 = " + (emptyPart.containsKey(true) && emptyPart.containsKey(false)));
// => true/false 两个键都在 = true
```
<!-- /doctest -->

**带下游收集器**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#partitioningBy-downstream -->
```java
Map<Boolean, Long> countPart = Stream.of(1, 2, 3, 4, 5)
        .collect(Collectors.partitioningBy(n -> n % 2 == 0, Collectors.counting()));
System.out.println("偶数个数 = " + countPart.get(true) + "，奇数个数 = " + countPart.get(false));
// => 偶数个数 = 2，奇数个数 = 3

Map<Boolean, Integer> sumPart = Stream.of(1, 2, 3, 4, 5)
        .collect(Collectors.partitioningBy(n -> n > 3, Collectors.summingInt(n -> n)));
System.out.println("大于 3 的和 = " + sumPart.get(true) + "，其余的和 = " + sumPart.get(false));
// => 大于 3 的和 = 9，其余的和 = 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#partitioningBy-Predicate, java.util.stream.Collectors#partitioningBy-Predicate-CollectorsuperT-T-D}}

## 参见

- {{Jref java.util.stream.Collectors#groupingBy}}：按键任意分组
- {{Jref java.util.stream.Collectors#mapping}}：分区后先映射再收集
- {{Jref java.util.stream.Collectors#counting}}：统计每个分区的元素个数
- {{Jref java.util.stream.Collectors#summingInt}}：对每个分区求和
- [`Collectors`](../index.md)：这个类型的全部成员
