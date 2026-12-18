---
title: groupingBy()
compat: java.util.stream.Collectors#groupingBy
---

# groupingBy()

`Collectors` 的 **`groupingBy`** 返回一个按分类函数对输入元素分组的收集器，共 3 个重载：

- `groupingBy(classifier)`：把元素按 `classifier` 算出的键分组，得到 `Map<K, List<T>>`。
- `groupingBy(classifier, downstream)`：先按 `classifier` 分组，再对每一组用 `downstream` 收集器做归约，得到 `Map<K, D>`。
- `groupingBy(classifier, mapFactory, downstream)`：同上，但用 `mapFactory` 创建存放分组结果的 `Map`（例如 `TreeMap::new` 让键有序）。

```java
public static Collector<T, ?, Map<K, List<T>>> groupingBy(java.util.function.Function<? super T, ? extends K> classifier)
public static Collector<T, ?, Map<K, D>> groupingBy(java.util.function.Function<? super T, ? extends K> classifier, java.util.stream.Collector<? super T, A, D> downstream)
public static Collector<T, ?, M> groupingBy(java.util.function.Function<? super T, ? extends K> classifier, java.util.function.Supplier<M> mapFactory, java.util.stream.Collector<? super T, A, D> downstream)
```

## 参数

<dl class="api-list">
<dt><code>classifier</code></dt>
<dd>分类函数，把输入元素映射到分组键；返回的键决定元素进哪一组。</dd>
<dt><code>downstream</code></dt>
<dd>下游收集器，对每个分组内的元素做归约，结果类型为 <code>D</code>。</dd>
<dt><code>mapFactory</code></dt>
<dd>创建空 <code>Map</code> 的工厂函数，决定最终映射的类型（如 <code>TreeMap::new</code>）。</dd>
</dl>

## 返回值

返回收集器，收集结果是按分类键组织的 `Map`：

- 单参数重载返回 `Collector<T, ?, Map<K, List<T>>>`，等价于 `groupingBy(classifier, toList())`。
- 双参数重载返回 `Collector<T, ?, Map<K, D>>`，默认用 `HashMap` 存放分组。
- 三参数重载返回 `Collector<T, ?, M>`，其中 `M extends Map<K, D>`，由 `mapFactory` 决定具体类型。

对返回的 `Map`，接口不保证其具体类型（三参数重载除外）、可变性、可序列化性或线程安全性。返回的收集器**不是并发**收集器：并行流合并时会逐个把分片映射的键并入另一个映射，开销可能较大；如果不需要保留结果顺序，可以考虑 {{Jref java.util.stream.Collectors#groupingByConcurrent}}。

## 说明

分类函数返回的键不能为 `null`；对每组累积时键由 `classifier` 计算一次，同一组内的元素依次交给下游收集器。

常见的多级归约写法是配合 {{Jref java.util.stream.Collectors#mapping}}、{{Jref java.util.stream.Collectors#counting}}、{{Jref java.util.stream.Collectors#summingInt}} 等下游收集器，例如按城市分组后取每组的人名集合或工资总和。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| `classifier` 对某个元素返回 `null` | `NullPointerException` | 消息为 `element cannot be mapped to a null key` |

## 示例

**单参数：直接分组**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingBy-basic -->
```java
Map<Integer, List<String>> byLength = Stream.of("a", "bb", "cc", "ddd")
        .collect(Collectors.groupingBy(String::length));
System.out.println("长度 1 的组 = " + byLength.get(1));
// => 长度 1 的组 = [a]
System.out.println("长度 2 的组 = " + byLength.get(2));
// => 长度 2 的组 = [bb, cc]
System.out.println("不存在的键 = " + byLength.get(9));
// => 不存在的键 = null
System.out.println("排序后的键 = " + new TreeSet<>(byLength.keySet()));
// => 排序后的键 = [1, 2, 3]
```
<!-- /doctest -->

**双参数：分组后再归约**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingBy-downstream -->
```java
List<Person> peopleCount = Arrays.asList(
        new Person("张三", "北京", 12000),
        new Person("李四", "上海", 15000),
        new Person("王五", "北京", 10000),
        new Person("赵六", "上海", 18000),
        new Person("钱七", "北京", 9000));
Map<String, Long> countByCity = peopleCount.stream()
        .collect(Collectors.groupingBy(p -> p.city, Collectors.counting()));
System.out.println("北京人数 = " + countByCity.get("北京") + "，上海人数 = " + countByCity.get("上海"));
// => 北京人数 = 3，上海人数 = 2

Map<String, Integer> salaryByCity = peopleCount.stream()
        .collect(Collectors.groupingBy(p -> p.city, Collectors.summingInt(p -> p.salary)));
System.out.println("北京工资总和 = " + salaryByCity.get("北京"));
// => 北京工资总和 = 31000

Map<String, Set<String>> namesByCity = peopleCount.stream()
        .collect(Collectors.groupingBy(p -> p.city, Collectors.mapping(p -> p.name, Collectors.toSet())));
System.out.println("上海人名集合 = " + new TreeSet<>(namesByCity.get("上海")));
// => 上海人名集合 = [李四, 赵六]
```
<!-- /doctest -->

**三参数：指定 Map 实现**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingBy-mapFactory -->
```java
List<Person> peopleFactory = Arrays.asList(
        new Person("张三", "北京", 12000),
        new Person("李四", "上海", 15000),
        new Person("王五", "北京", 10000),
        new Person("赵六", "上海", 18000),
        new Person("钱七", "北京", 9000));
Map<String, Long> sortedByCity = peopleFactory.stream()
        .collect(Collectors.groupingBy(p -> p.city, TreeMap::new, Collectors.counting()));
System.out.println("TreeMap 按城市排序 = " + sortedByCity);
// => TreeMap 按城市排序 = {上海=2, 北京=3}

Map<Integer, List<String>> sortedByLength = Stream.of("ddd", "a", "bb", "cc")
        .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()));
System.out.println("按长度排序分组 = " + sortedByLength);
// => 按长度排序分组 = {1=[a], 2=[bb, cc], 3=[ddd]}
```
<!-- /doctest -->

**分类键为 null**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#groupingBy-null-key -->
```java
try {
    Stream.of("a").collect(Collectors.groupingBy(s -> (String) null));
} catch (NullPointerException e) {
    System.out.println("分类函数返回 null 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 分类函数返回 null 抛 NullPointerException，消息: element cannot be mapped to a null key
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#groupingBy-FunctionsuperT-extendsK, java.util.stream.Collectors#groupingBy-FunctionsuperT-extendsK-CollectorsuperT-T-D, java.util.stream.Collectors#groupingBy-FunctionsuperT-extendsK-Supplier-CollectorsuperT-T-D}}

## 参见

- {{Jref java.util.stream.Collectors#groupingByConcurrent}}：并发的分组收集器
- {{Jref java.util.stream.Collectors#partitioningBy}}：按条件分成 true/false 两组
- {{Jref java.util.stream.Collectors#mapping}}：分组后先映射再收集
- {{Jref java.util.stream.Collectors#counting}}：统计每组元素个数
- {{Jref java.util.stream.Collectors#toList}}：默认的分组下游收集器
- [`Collectors`](../index.md)：这个类型的全部成员
