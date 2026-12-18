---
title: groupingByConcurrent()
compat: java.util.stream.Collectors#groupingByConcurrent
---

# groupingByConcurrent()

```java
public static Collector<T, ?, ConcurrentMap<K, List<T>>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier)
public static Collector<T, ?, ConcurrentMap<K, D>> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier, java.util.stream.Collector<? super T, A, D> downstream)
public static Collector<T, ?, M> groupingByConcurrent(java.util.function.Function<? super T, ? extends K> classifier, java.util.function.Supplier<M> mapFactory, java.util.stream.Collector<? super T, A, D> downstream)
```

## 描述

`Collectors` 的 **`groupingByConcurrent`** 返回一个**并发且无序**的分组收集器，按分类函数分组并把结果放进 `ConcurrentMap`，共 3 个重载：

- `groupingByConcurrent(classifier)`：按 `classifier` 分组，得到 `ConcurrentMap<K, List<T>>`。
- `groupingByConcurrent(classifier, downstream)`：分组后对每组用 `downstream` 归约，得到 `ConcurrentMap<K, D>`。
- `groupingByConcurrent(classifier, mapFactory, downstream)`：用 `mapFactory` 创建结果用的并发映射，例如 `ConcurrentSkipListMap::new` 让键按顺序排列。

并行流下，并发收集器可以让多个分片直接把元素写入同一个 `ConcurrentHashMap`，不需要再合并各分片的映射；代价是结果不保留元素的遇到顺序。若需要稳定的顺序，可用三参数重载传入 `ConcurrentSkipListMap::new`（按自然顺序排列键），或在收集完成后自行排序。

与 {{Jref java.util.stream.Collectors#groupingBy}} 一样，`classifier` 必须为每个元素返回非 `null` 的键。

对返回的 `Map` 与 `List` 的具体类型、可变性、可序列化性不作保证，对返回的 `List` 的线程安全性也不作保证。单参数形式使用 `ConcurrentHashMap`，因此键不能为 `null`。

## 参数

<dl class="api-list">
<dt><code>classifier</code></dt>
<dd>分类函数，把输入元素映射到分组键；返回的键决定元素进哪一组。</dd>
<dt><code>downstream</code></dt>
<dd>下游收集器，对每个分组内的元素做归约，结果类型为 <code>D</code>。</dd>
<dt><code>mapFactory</code></dt>
<dd>创建空并发 <code>ConcurrentMap</code> 的工厂函数，如 <code>ConcurrentHashMap::new</code> 或 <code>ConcurrentSkipListMap::new</code>。</dd>
</dl>

## 返回值

返回一个并发、无序的收集器（带 `CONCURRENT` 与 `UNORDERED` 特性），收集结果是 `ConcurrentMap`：

- 单参数重载返回 `Collector<T, ?, ConcurrentMap<K, List<T>>>`，等价于 `groupingByConcurrent(classifier, toList())`。
- 双参数重载返回 `Collector<T, ?, ConcurrentMap<K, D>>`，默认用 `ConcurrentHashMap`。
- 三参数重载返回 `Collector<T, ?, M>`，其中 `M extends ConcurrentMap<K, D>`，具体类型由 `mapFactory` 决定。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| `classifier` 对某个元素返回 `null` | `NullPointerException` | 消息为 `element cannot be mapped to a null key` |

## 示例

**单参数：并发分组**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingByConcurrent-basic -->
```java
ConcurrentMap<Integer, List<String>> byLen = Stream.of("a", "bb", "cc", "ddd")
        .collect(Collectors.groupingByConcurrent(String::length));
System.out.println("结果是 ConcurrentMap = " + (byLen instanceof ConcurrentMap));
// => 结果是 ConcurrentMap = true
System.out.println("排序后的键 = " + new TreeSet<>(byLen.keySet()));
// => 排序后的键 = [1, 2, 3]
System.out.println("长度 2 的组 = " + byLen.get(2));
// => 长度 2 的组 = [bb, cc]
```
<!-- /doctest -->

**双参数：分组后再归约**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingByConcurrent-downstream -->
```java
List<Person> peopleConcurrent = Arrays.asList(
        new Person("张三", "北京", 12000),
        new Person("李四", "上海", 15000),
        new Person("王五", "北京", 10000),
        new Person("赵六", "上海", 18000),
        new Person("钱七", "北京", 9000));
ConcurrentMap<Integer, Long> counts = Stream.of("a", "bb", "cc", "ddd")
        .collect(Collectors.groupingByConcurrent(String::length, Collectors.counting()));
System.out.println("长度 2 的个数 = " + counts.get(2));
// => 长度 2 的个数 = 2

ConcurrentMap<String, Set<Integer>> salaries = peopleConcurrent.stream()
        .collect(Collectors.groupingByConcurrent(p -> p.city,
                Collectors.mapping(p -> p.salary, Collectors.toSet())));
System.out.println("北京工资集合 = " + new TreeSet<>(salaries.get("北京")));
// => 北京工资集合 = [9000, 10000, 12000]
```
<!-- /doctest -->

**三参数：指定并发 Map 实现**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingByConcurrent-mapFactory -->
```java
ConcurrentMap<Integer, Long> sorted = Stream.of("ddd", "a", "bb", "cc")
        .collect(Collectors.groupingByConcurrent(String::length,
                ConcurrentSkipListMap::new, Collectors.counting()));
System.out.println("ConcurrentSkipListMap 按长度排序 = " + sorted);
// => ConcurrentSkipListMap 按长度排序 = {1=1, 2=2, 3=1}
```
<!-- /doctest -->

**分类键为 null**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingByConcurrent-null-key -->
```java
try {
    Stream.of("a").collect(Collectors.groupingByConcurrent(s -> (String) null));
} catch (NullPointerException e) {
    System.out.println("分类函数返回 null 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 分类函数返回 null 抛 NullPointerException，消息: element cannot be mapped to a null key
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK, java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK-CollectorsuperT-T-D, java.util.stream.Collectors#groupingByConcurrent-FunctionsuperT-extendsK-Supplier-CollectorsuperT-T-D}}

## 参见

- {{Jref java.util.stream.Collectors#groupingBy}}：非并发的分组收集器
- {{Jref java.util.stream.Collectors#toConcurrentMap}}：把元素收集为并发映射
- {{Jref java.util.stream.Collectors#mapping}}：分组后先映射再收集
- {{Jref java.util.stream.Collectors#counting}}：统计每组元素个数
- [`Collectors`](../index.md)：这个类型的全部成员
