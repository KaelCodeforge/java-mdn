---
title: toConcurrentMap()
compat: java.util.stream.Collectors#toConcurrentMap
---

# toConcurrentMap()

```java
public static Collector<T, ?, ConcurrentMap<K, U>> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper)
public static Collector<T, ?, ConcurrentMap<K, U>> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction)
public static Collector<T, ?, M> toConcurrentMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction, java.util.function.Supplier<M> mapSupplier)
```

## 描述

`Collectors` 的 **`toConcurrentMap`** 返回一个并发且无序的收集器，把元素累积到 `ConcurrentMap`，键和值分别由 `keyMapper`、`valueMapper` 从元素计算，共 3 个重载：

- `toConcurrentMap(keyMapper, valueMapper)`：键重复时抛 `IllegalStateException`。
- `toConcurrentMap(keyMapper, valueMapper, mergeFunction)`：键重复时用 `mergeFunction` 合并新旧值。
- `toConcurrentMap(keyMapper, valueMapper, mergeFunction, mapSupplier)`：再用 `mapSupplier` 指定并发映射的实现（如 `ConcurrentSkipListMap::new`）。

返回的收集器带 `CONCURRENT` 与 `UNORDERED` 特性。前两个重载默认使用 `ConcurrentHashMap`，四参数重载的结果映射类型由 `mapSupplier` 决定。键的相等性按 `Object.equals` 判断：不带合并函数的重载遇到重复键会抛异常；带合并函数时，同一键的所有值会按合并函数归并。结果不保留元素的遇到顺序。

## 参数

<dl class="api-list">
<dt><code>keyMapper</code></dt>
<dd>从元素生成键的映射函数。</dd>
<dt><code>valueMapper</code></dt>
<dd>从元素生成值的映射函数。</dd>
<dt><code>mergeFunction</code></dt>
<dd>合并函数，用于处理同一个键对应的重复值；参数顺序与 <code>Map.merge</code> 一致，接收旧值和新值。</dd>
<dt><code>mapSupplier</code></dt>
<dd>返回新的空并发 <code>Map</code> 的工厂函数，决定结果映射的类型。</dd>
</dl>

## 返回值

返回一个并发、无序的收集器（带 `CONCURRENT` 与 `UNORDERED` 特性），收集结果是 `ConcurrentMap`：

- 前两个重载返回 `Collector<T, ?, ConcurrentMap<K, U>>`。
- 四参数重载返回 `Collector<T, ?, M>`，其中 `M extends ConcurrentMap<K, U>`，具体类型由 `mapSupplier` 决定。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| 使用不带合并函数的重载时出现重复键 | `IllegalStateException` | 消息为 `Duplicate key <值>` |
| `keyMapper` 返回 `null` | `NullPointerException` | `ConcurrentHashMap` 等并发映射实现不接受 `null` 键 |

## 示例

**基本用法**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#toConcurrentMap-basic -->
```java
ConcurrentMap<String, Integer> lengths = Stream.of("a", "bb", "ccc")
        .collect(Collectors.toConcurrentMap(s -> s, String::length));
System.out.println("结果是 ConcurrentMap = " + (lengths instanceof ConcurrentMap));
// => 结果是 ConcurrentMap = true
System.out.println("bb 的长度 = " + lengths.get("bb") + "，条目数 = " + lengths.size());
// => bb 的长度 = 2，条目数 = 3
```
<!-- /doctest -->

**重复键抛异常**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#toConcurrentMap-duplicate -->
```java
try {
    Stream.of("apple", "avocado")
            .collect(Collectors.toConcurrentMap(s -> s.charAt(0), s -> s));
} catch (IllegalStateException e) {
    System.out.println("键重复抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 键重复抛 IllegalStateException，消息: Duplicate key apple
}
```
<!-- /doctest -->

**用合并函数处理重复键**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#toConcurrentMap-merge -->
```java
ConcurrentMap<Character, String> merged = Stream.of("apple", "avocado", "banana")
        .collect(Collectors.toConcurrentMap(s -> s.charAt(0), s -> s, (a, b) -> a + "+" + b));
System.out.println("a 开头的合并值 = " + merged.get('a'));
// => a 开头的合并值 = apple+avocado
System.out.println("b 开头的值 = " + merged.get('b'));
// => b 开头的值 = banana
```
<!-- /doctest -->

**指定并发 Map 实现**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#toConcurrentMap-mapSupplier -->
```java
ConcurrentMap<Integer, String> sortedMap = Stream.of("bb", "a", "ccc")
        .collect(Collectors.toConcurrentMap(String::length, s -> s,
                (a, b) -> a + "," + b, ConcurrentSkipListMap::new));
System.out.println("ConcurrentSkipListMap 按长度排序 = " + sortedMap);
// => ConcurrentSkipListMap 按长度排序 = {1=a, 2=bb, 3=ccc}
```
<!-- /doctest -->

**键为 null**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Grouping.java#toConcurrentMap-null-key -->
```java
try {
    Stream.of("a").collect(Collectors.toConcurrentMap(s -> null, s -> s));
} catch (NullPointerException e) {
    System.out.println("键为 null 抛 " + e.getClass().getSimpleName());
// => 键为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU, java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator, java.util.stream.Collectors#toConcurrentMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator-Supplier}}

## 参见

- {{Jref java.util.stream.Collectors#toList}}：收集为列表
- {{Jref java.util.stream.Collectors#toCollection}}：收集为任意集合
- {{Jref java.util.stream.Collectors#groupingByConcurrent}}：并发的分组收集器
- [`Collectors`](../index.md)：这个类型的全部成员
