---
title: reducing()
compat: java.util.stream.Collectors#reducing
---

# reducing()

`Collectors` 的 **`reducing`** 返回一个用指定 `BinaryOperator` 对输入元素做归约的收集器，共 3 个重载：

- `reducing(op)`：反复用 `op` 合并元素，结果是 `Optional<T>`。
- `reducing(identity, op)`：以 `identity` 为初始值归约，结果是 `T`。
- `reducing(identity, mapper, op)`：每个元素先经过 `mapper` 映射为 `U`，再以 `identity` 为初始值用 `op` 归约，结果是 `U`。

```java
public static Collector<T, ?, Optional<T>> reducing(java.util.function.BinaryOperator<T> operation)
public static Collector<T, ?, T> reducing(T identity, java.util.function.BinaryOperator<T> operation)
public static Collector<T, ?, U> reducing(U identity, java.util.function.Function<? super T, ? extends U> mapper, java.util.function.BinaryOperator<U> operation)
```

## 参数

<dl class="api-list">
<dt><code>identity</code></dt>
<dd>归约的初始值（单位元），也是没有输入元素时返回的值。</dd>
<dt><code>mapper</code></dt>
<dd>作用在每个输入元素上的映射函数，把 <code>T</code> 变换成参与归约的 <code>U</code>。</dd>
<dt><code>operation</code></dt>
<dd>用于合并元素的二元运算（签名中的参数名为 <code>op</code>），类型是 <code>BinaryOperator</code>。</dd>
</dl>

## 返回值

三个重载分别返回：

- `reducing(op)` 返回 `Collector<T, ?, Optional<T>>`：非空流返回包含归约结果的 `Optional`，空流返回 `Optional.empty()`。
- `reducing(identity, op)` 返回 `Collector<T, ?, T>`：没有元素时返回 `identity`。
- `reducing(identity, mapper, op)` 返回 `Collector<T, ?, U>`：没有元素时返回 `identity`，此时 `mapper` 不会被调用。

## 说明

`reducing` 最适合作为多级归约的下游收集器，例如放进 `groupingBy` 或 `partitioningBy` 里对每一组单独归约。如果只是对一条普通流做归约，直接用 `Stream.reduce` 即可，不需要先建收集器。

## 示例

**单参数：结果为 Optional**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#reducing-one-arg -->
```java
Optional<Integer> max = Stream.of(3, 1, 4, 1, 5)
        .collect(Collectors.reducing(BinaryOperator.maxBy(Integer::compare)));
System.out.println("reducing 求最大 = " + max);
// => reducing 求最大 = Optional[5]
Optional<Integer> emptyReduced = Stream.<Integer>empty()
        .collect(Collectors.reducing((a, b) -> a + b));
System.out.println("空流 reducing = " + emptyReduced);
// => 空流 reducing = Optional.empty
```
<!-- /doctest -->

**双参数：带 identity**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#reducing-identity -->
```java
Integer sumWithIdentity = Stream.of(1, 2, 3).collect(Collectors.reducing(0, Integer::sum));
System.out.println("identity 0 求和 = " + sumWithIdentity);
// => identity 0 求和 = 6
System.out.println("空流返回 identity = " + Stream.<Integer>empty().collect(Collectors.reducing(100, Integer::sum)));
// => 空流返回 identity = 100
```
<!-- /doctest -->

**三参数：先映射再归约**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#reducing-mapper -->
```java
Integer mappedSum = Stream.of("a", "bb", "ccc")
        .collect(Collectors.reducing(0, String::length, Integer::sum));
System.out.println("映射后求和 = " + mappedSum);
// => 映射后求和 = 6
System.out.println("空流映射归约返回 identity = "
        + Stream.<String>empty().collect(Collectors.reducing(0, String::length, Integer::sum)));
// => 空流映射归约返回 identity = 0
```
<!-- /doctest -->

**作为分组的下游收集器**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#reducing-downstream -->
```java
List<Person> people = Arrays.asList(
        new Person("北京", 12000), new Person("上海", 15000), new Person("北京", 10000));
Map<String, Integer> salaryByCity = people.stream()
        .collect(Collectors.groupingBy(p -> p.city, TreeMap::new,
                Collectors.reducing(0, p -> p.salary, Integer::sum)));
System.out.println("按城市归约工资总和 = " + salaryByCity);
// => 按城市归约工资总和 = {上海=15000, 北京=22000}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#reducing-BinaryOperator, java.util.stream.Collectors#reducing-T-BinaryOperator, java.util.stream.Collectors#reducing-T-FunctionsuperT-extendsU-BinaryOperator}}

## 参见

- {{Jref java.util.stream.Collectors#counting}}：计数收集器
- {{Jref java.util.stream.Collectors#minBy}}：按比较器求最小值
- {{Jref java.util.stream.Collectors#maxBy}}：按比较器求最大值
- {{Jref java.util.stream.Collectors#groupingBy}}：按组分别归约
- [`Collectors`](../index.md)：这个类型的全部成员
