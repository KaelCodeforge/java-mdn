---
title: summingInt()
compat: java.util.stream.Collectors#summingInt
---

# summingInt()

```java
public static Collector<T, ?, Integer> summingInt(java.util.function.ToIntFunction<? super T> mapper)
```

## 描述

`Collectors` 的 **`summingInt`** 返回一个对每个输入元素应用 `int` 映射函数并求总和的收集器，结果为 `Integer`。没有元素时结果为 `0`。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>从元素中提取待相加的 <code>int</code> 值的函数。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Integer>`，收集结果是所有映射值之和；输入为空时返回 `0`。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summingInt-basic -->
```java
Integer totalLength = Stream.of("a", "bb", "ccc").collect(Collectors.summingInt(String::length));
System.out.println("长度总和 = " + totalLength + "，类型 = " + totalLength.getClass().getSimpleName());
// => 长度总和 = 6，类型 = Integer
System.out.println("空流 = " + Stream.<String>empty().collect(Collectors.summingInt(String::length)));
// => 空流 = 0
```
<!-- /doctest -->

**作为分组的下游收集器**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#summingInt-downstream -->
```java
Map<Character, Integer> lengthByLetter = Stream.of("apple", "avocado", "banana")
        .collect(Collectors.groupingBy(s -> s.charAt(0), TreeMap::new,
                Collectors.summingInt(String::length)));
System.out.println("按首字母分组求和 = " + lengthByLetter);
// => 按首字母分组求和 = {a=12, b=6}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#summingInt}}

## 参见

- {{Jref java.util.stream.Collectors#summingLong}}：长整数求和
- {{Jref java.util.stream.Collectors#summingDouble}}：双精度求和
- {{Jref java.util.stream.Collectors#averagingInt}}：求平均
- {{Jref java.util.stream.Collectors#summarizingInt}}：一次拿到汇总统计
- [`Collectors`](../index.md)：这个类型的全部成员
