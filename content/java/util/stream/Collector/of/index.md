---
title: of()
compat: java.util.stream.Collector#of
---

# of()

```java
public static Collector<T, A, R> of(java.util.function.Supplier<A> supplier, java.util.function.BiConsumer<A, T> accumulator, java.util.function.BinaryOperator<A> combiner, java.util.function.Function<A, R> finisher, java.util.stream.Collector.Characteristics[] characteristics)
public static Collector<T, R, R> of(java.util.function.Supplier<R> supplier, java.util.function.BiConsumer<R, T> accumulator, java.util.function.BinaryOperator<R> combiner, java.util.stream.Collector.Characteristics[] characteristics)
```

## 描述

用给定的 supplier、accumulator、combiner（以及可选的 finisher）函数构造一个新的 `Collector`。两个重载的区别在于最终结果：

- **四参数重载**（只有 supplier、accumulator、combiner 与特性）：结果容器本身就是最终结果，返回的收集器总是带有 `IDENTITY_FINISH` 特性。不传特性时特性集合是 `[IDENTITY_FINISH]`；传了特性时会在传入特性的基础上再加入 `IDENTITY_FINISH`（例如传入 `UNORDERED` 得到 `[UNORDERED, IDENTITY_FINISH]`）。
- **五参数重载**（多一个 finisher 函数）：先把中间容器 `A` 交给 finisher 转换得到 `R`。返回的收集器只带有调用方显式传入的特性，不传入时特性集合为空。注意这个重载不会自动加上 `IDENTITY_FINISH`。

两个重载返回的收集器的 `characteristics()` 都是不可修改的集合。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>新收集器的供应函数：每次调用返回一个新的可变结果容器（相当于 {{Jref java.util.stream.Collector#supplier}}）。</dd>
<dt><code>accumulator</code></dt>
<dd>新收集器的累加函数：把单个元素并入容器（相当于 {{Jref java.util.stream.Collector#accumulator}}）。</dd>
<dt><code>combiner</code></dt>
<dd>新收集器的合并函数：并行时合并两个部分容器（相当于 {{Jref java.util.stream.Collector#combiner}}）。</dd>
<dt><code>finisher</code></dt>
<dd>最终转换函数（即 finisher），把中间容器 <code>A</code> 转换成最终结果 <code>R</code>；只有五参数重载才有这个参数。</dd>
<dt><code>characteristics</code></dt>
<dd>收集器的特性，可变参数，可以省略；只传特性参数时它紧跟在 <code>combiner</code>（或 <code>finisher</code>）之后。数组本身不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个新的 `Collector<T, A, R>`；四参数重载返回的收集器中间容器与最终结果同为 `R`（签名即 `Collector<T, R, R>`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 任何一个参数为 `null`（包括特性数组） | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/Collector/CollectorJob081.java#of-basic -->
```java
Collector<String, ?, TreeSet<String>> intoTreeSet = Collector.of(
        (Supplier<TreeSet<String>>) TreeSet::new,
        TreeSet::add,
        (left, right) -> {
            left.addAll(right);
            return left;
        },
        Collector.Characteristics.UNORDERED);
System.out.println("四参 of 收进 TreeSet -> " + Stream.of("c", "a", "b").collect(intoTreeSet));
// => 四参 of 收进 TreeSet -> [a, b, c]
System.out.println("四参 of 自动带 IDENTITY_FINISH -> "
        + intoTreeSet.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
// => 四参 of 自动带 IDENTITY_FINISH -> true
System.out.println("四参 of 再带 UNORDERED -> " + intoTreeSet.characteristics());
// => 四参 of 再带 UNORDERED -> [UNORDERED, IDENTITY_FINISH]
Collector<String, List<String>, List<String>> sorted = Collector.of(
        ArrayList::new,
        List::add,
        (left, right) -> {
            left.addAll(right);
            return left;
        },
        (Function<List<String>, List<String>>) sortedList -> {
            Collections.sort(sortedList);
            return sortedList;
        },
        Collector.Characteristics.UNORDERED);
System.out.println("五参 of 带 finisher 排序 -> " + Stream.of("c", "a", "b").collect(sorted));
// => 五参 of 带 finisher 排序 -> [a, b, c]
System.out.println("五参 of 的特性 -> " + sorted.characteristics());
// => 五参 of 的特性 -> [UNORDERED]
try {
    Collector.<String, StringBuilder, String>of(StringBuilder::new, null,
            (left, right) -> left, (StringBuilder sb) -> sb.toString());
} catch (NullPointerException ex) {
    System.out.println("任一参数为 null -> " + ex.getClass().getName());
// => 任一参数为 null -> java.lang.NullPointerException
}
try {
    Collector.<String, StringBuilder>of((Supplier<StringBuilder>) null,
            (acc, item) -> acc.append(item), (left, right) -> left, Collector.Characteristics.UNORDERED);
} catch (NullPointerException ex) {
    System.out.println("supplier 为 null -> " + ex.getClass().getName());
// => supplier 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#of-Supplier-BiConsumerA-T-BinaryOperator-FunctionA-R-CollectorCharacteristics, java.util.stream.Collector#of-Supplier-BiConsumerR-T-BinaryOperator-CollectorCharacteristics}}

## 参见

- {{Jref java.util.stream.Collector#Characteristics}} —— 可传入的特性常量
- {{Jref java.util.stream.Collector#characteristics}} —— 构造出来的收集器报告哪些特性
- [`Collector`](../index.md) —— 这个接口的全部成员
