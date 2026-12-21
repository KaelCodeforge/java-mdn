---
title: toMap()
compat: java.util.stream.Collectors#toMap
---

# toMap()

```java
public static Collector<T, ?, Map<K, U>> toMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper)
public static Collector<T, ?, Map<K, U>> toMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction)
public static Collector<T, ?, M> toMap(java.util.function.Function<? super T, ? extends K> keyMapper, java.util.function.Function<? super T, ? extends U> valueMapper, java.util.function.BinaryOperator<U> mergeFunction, java.util.function.Supplier<M> mapSupplier)
```

## 描述

`Collectors` 的静态方法 **`toMap`** 返回一个收集器：对每个输入元素分别应用键映射函数和值映射函数，把结果累积进一个 `Map`。

三个重载逐层补充能力：

- **两参数版本**：按键映射和值映射生成 `HashMap`。如果映射后的键出现重复（按 `Object.equals` 判断），收集操作执行时抛 `IllegalStateException`。
- **三参数版本**：键重复时，对每个相同键的元素都应用值映射函数，再用 `mergeFunction` 合并两个值。`mergeFunction` 被当作 `Map.merge` 的合并函数使用，例如 `(first, second) -> first + ", " + second` 可以把重复值拼起来。
- **四参数版本**：在前者基础上由 `mapSupplier` 提供要放入结果的新空 `Map`，从而自己决定结果 `Map` 的实现类（如 `TreeMap::new`）。

结果 `Map` 的实现由重载决定：两参数和三参数版本使用 `HashMap`，四参数版本使用 `mapSupplier` 提供的 `Map`。

键或值本身常常就是输入元素，这时可以用 `Function.identity()`。返回的收集器不是并发的：并行流上合并阶段会把一个 `Map` 的键逐个并入另一个，代价可能较高；如果不要求保持结果顺序，可以考虑 `toConcurrentMap`。

## 参数

<dl class="api-list">
<dt><code>keyMapper</code></dt>
<dd>生成键的映射函数。</dd>
<dt><code>valueMapper</code></dt>
<dd>生成值的映射函数。</dd>
<dt><code>mergeFunction</code></dt>
<dd>合并函数，用于解决同一个键对应多个值时的冲突，语义与传给 <code>Map.merge(Object, Object, BiFunction)</code> 的合并函数相同。两参数重载没有这个参数，其内部合并函数遇到重复键直接抛异常。</dd>
<dt><code>mapSupplier</code></dt>
<dd>返回一个新的空 <code>Map</code>（结果将插入其中）的供应函数，仅四参数重载使用。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Map<K, U>>`（四参数重载返回 `Collector<T, ?, M>`）。收集结果为这样的 `Map`：键是对输入元素应用 `keyMapper` 的结果，值是对所有键相同的输入元素应用 `valueMapper` 并用 `mergeFunction` 合并后的结果。收集器本身不会返回原对象（每次 `collect` 都会新建一个 `Map`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 两参数重载遇到重复键 | `IllegalStateException` |
| `mergeFunction` 自身抛出异常 | 原样从收集操作中抛出 |

## 示例

**基本用法：键与值都来自输入元素**

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toMap-basic -->
```java
List<String> words = Arrays.asList("apple", "banana", "cherry");
Map<String, Integer> lengths = words.stream()
        .collect(Collectors.toMap(w -> w, String::length));
System.out.println("lengths.get(\"apple\") = " + lengths.get("apple"));
// => lengths.get("apple") = 5
System.out.println("lengths.get(\"banana\") = " + lengths.get("banana"));
// => lengths.get("banana") = 6
System.out.println("lengths.get(\"cherry\") = " + lengths.get("cherry"));
// => lengths.get("cherry") = 6
System.out.println("lengths.size() = " + lengths.size());
// => lengths.size() = 3
```
<!-- /doctest -->

**重复键：两参数重载抛 IllegalStateException**

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toMap-duplicate -->
```java
List<String> dup = Arrays.asList("a", "b", "a");
try {
    dup.stream().collect(Collectors.toMap(s -> s, String::length));
} catch (IllegalStateException e) {
    System.out.println("重复键 -> " + e.getClass().getSimpleName());
// => 重复键 -> IllegalStateException
    System.out.println("消息: " + e.getMessage());
// => 消息: Duplicate key 1
}
```
<!-- /doctest -->

**重复键：用合并函数处理冲突**

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toMap-merge -->
```java
List<String> items = Arrays.asList("apple", "avocado", "banana");
Map<String, String> grouped = items.stream()
        .collect(Collectors.toMap(
                s -> String.valueOf(s.charAt(0)),
                s -> s,
                (first, second) -> first + ", " + second));
System.out.println("a -> " + grouped.get("a"));
// => a -> apple, avocado
System.out.println("b -> " + grouped.get("b"));
// => b -> banana
System.out.println("grouped.size() = " + grouped.size());
// => grouped.size() = 2
```
<!-- /doctest -->

**自定义结果 Map：传入 TreeMap::new**

<!-- doctest java/util/stream/Collectors/CollectorsJob046.java#toMap-supplier -->
```java
List<String> fruits = Arrays.asList("banana", "apple", "cherry");
Map<String, Integer> sorted = fruits.stream()
        .collect(Collectors.toMap(
                s -> s,
                String::length,
                (first, second) -> first,
                TreeMap::new));
System.out.println("TreeMap 输出: " + sorted);
// => TreeMap 输出: {apple=5, banana=6, cherry=6}
System.out.println("Map 实现类: " + sorted.getClass().getSimpleName());
// => Map 实现类: TreeMap
Map<String, Integer> merged = Stream.of("a", "aa", "aaa").collect(
        Collectors.toMap(
                s -> String.valueOf(s.charAt(0)),
                String::length,
                (first, second) -> first + second,
                TreeMap::new));
System.out.println("合并重复键: " + merged);
// => 合并重复键: {a=6}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#toMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU, java.util.stream.Collectors#toMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator, java.util.stream.Collectors#toMap-FunctionsuperT-extendsK-FunctionsuperT-extendsU-BinaryOperator-Supplier}}

## 参见

- {{Jref java.util.stream.Collectors#toSet}} —— 收集到 `Set`
- {{Jref java.util.stream.Collectors#groupingBy}} —— 按键分组到多个集合
- {{Jref java.util.function.Function#identity}} —— 键或值就是元素本身时使用
- [`Collectors`](../index.md) —— 这个类型的全部成员
