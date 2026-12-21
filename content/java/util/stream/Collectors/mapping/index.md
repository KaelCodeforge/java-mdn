---
title: mapping()
compat: java.util.stream.Collectors#mapping
---

# mapping()

```java
public static Collector<T, ?, R> mapping(java.util.function.Function<? super T, ? extends U> mapper, java.util.stream.Collector<? super U, A, R> downstream)
```

## 描述

`Collectors` 的 **`mapping`** 把一个接收 `U` 的下游收集器适配成接收 `T` 的收集器：每个输入元素先经过 `mapper` 变换为 `U`，再交给 `downstream` 累积。它最常用于多级归约，例如作为 `groupingBy` 或 `partitioningBy` 的下游收集器，把每组元素先映射成需要的字段再收集。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>作用在每个输入元素上的映射函数，把 <code>T</code> 变换为下游收集器接受的 <code>U</code>。</dd>
<dt><code>downstream</code></dt>
<dd>接受映射后元素的下游收集器，结果类型为 <code>R</code>。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, R>`，最终结果的类型与 `downstream` 的结果类型相同；区别只在累积前每个元素先经过 `mapper` 变换。输入为空时映射函数不会被调用，直接得到下游收集器的空结果（例如下游是 `toList()` 时得到空列表）。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#mapping-basic -->
```java
List<String> upper = Stream.of("a", "bb")
        .collect(Collectors.mapping(String::toUpperCase, Collectors.toList()));
System.out.println("mapping 转大写再 toList = " + upper);
// => mapping 转大写再 toList = [A, BB]
System.out.println("mapping 空流 = "
        + Stream.<String>empty().collect(Collectors.mapping(String::toUpperCase, Collectors.toList())));
// => mapping 空流 = []
```
<!-- /doctest -->

**作为分组的下游收集器**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#mapping-downstream -->
```java
Map<Character, List<Integer>> lengthsByFirstLetter = Stream.of("apple", "avocado", "banana")
        .collect(Collectors.groupingBy(s -> s.charAt(0), TreeMap::new,
                Collectors.mapping(String::length, Collectors.toList())));
System.out.println("按首字母分组再映射长度 = " + lengthsByFirstLetter);
// => 按首字母分组再映射长度 = {a=[5, 7], b=[6]}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#mapping}}

## 参见

- {{Jref java.util.stream.Collectors#groupingBy}}：分组后对每组做映射
- {{Jref java.util.stream.Collectors#partitioningBy}}：分区后对每个分区做映射
- {{Jref java.util.stream.Collectors#toList}}：常用的下游收集器
- {{Jref java.util.stream.Collectors#collectingAndThen}}：在收集完成后再做变换
- [`Collectors`](../index.md)：这个类型的全部成员
