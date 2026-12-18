---
title: reduce()
compat: java.util.stream.Stream#reduce
---

# reduce()

```java
public abstract Optional<T> reduce(java.util.function.BinaryOperator<T> accumulator)
public abstract U reduce(U identity, java.util.function.BiFunction<U, ? super T, U> accumulator, java.util.function.BinaryOperator<U> combiner)
public abstract T reduce(T identity, java.util.function.BinaryOperator<T> accumulator)
```

## 描述

`Stream` 的 **`reduce`** 把流中的元素逐个折叠（归约）成一个值。三个重载分别对应：无种子的归约（结果放进 `Optional`）、带种子的归约（空流返回种子）、带种子与合并函数的归约（允许结果类型与元素类型不同，并可并行合并）。

三者都是**终结操作**，调用后流被消费。

**无种子重载 `reduce(accumulator)`** 等价于：先取第一个元素作为初始结果，之后逐个与后续元素用 `accumulator` 合并；流为空时返回 `Optional.empty()`。累加函数必须是可结合（associative）的，并且满足非干扰、无状态。

**带种子重载 `reduce(identity, accumulator)`** 等价于：

```java
T result = identity;
for (T element : this stream)
    result = accumulator.apply(result, element);
return result;
```

但不要求顺序执行，因此可以并行。`identity` 必须是累加函数的单位元，即对所有 `t` 都有 `accumulator.apply(identity, t)` 等于 `t`；`accumulator` 必须是可结合的。流为空时结果就是 `identity`。求和、求最小/最大值、字符串拼接都是它的特例。

**三参数重载 `reduce(identity, accumulator, combiner)`** 同样从 `identity` 开始，把每个元素通过 `accumulator` 并入结果，结果类型可以是 `U`，不必与元素类型 `T` 相同；`combiner` 用来在并行执行时把两个部分结果合并成一个。`identity` 必须是 `combiner` 的单位元（对所有 `u`，`combiner.apply(identity, u)` 等于 `u`），且 `combiner` 必须与 `accumulator` 兼容：对所有 `u` 和 `t`，`combiner.apply(u, accumulator.apply(identity, t))` 必须等于 `accumulator.apply(u, t)`。由于 `accumulator` 同时承担映射与累加，有时比先 `map` 再 `reduce` 更高效。

## 参数

<dl class="api-list">
<dt><code>accumulator</code></dt>
<dd>把当前累积结果与下一个元素合并的函数：两参数与无种子重载里是 <code>BinaryOperator&lt;T&gt;</code>，三参数重载里是 <code>BiFunction&lt;U, ? super T, U&gt;</code>。必须是可结合、非干扰且无状态的。</dd>
<dt><code>identity</code></dt>
<dd>归约的初始值（单位元）：对所有元素做一次合并后结果不变；带种子重载中也是空流的结果。</dd>
<dt><code>combiner</code></dt>
<dd>仅三参数重载使用，是合并两个部分结果的 <code>BinaryOperator&lt;U&gt;</code>，必须可结合且与 <code>accumulator</code> 兼容。</dd>
</dl>

## 返回值

- 无种子重载 `reduce(accumulator)`：返回 `Optional<T>`，包含归约结果；流为空时返回 `Optional.empty()`。
- 带种子重载 `reduce(identity, accumulator)`：返回 `T`，即归约后的值；流为空时返回 `identity` 本身。
- 三参数重载 `reduce(identity, accumulator, combiner)`：返回 `U`，即归约后的值；流为空时返回 `identity`。

三种都不返回原流，也不修改原流的数据源。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 无种子重载的归约结果为 `null`（无法放入 `Optional`） | `NullPointerException` |

## 示例

**带种子：空流返回种子**

<!-- doctest java/util/stream/Stream/StreamJob034.java#reduce-identity -->
```java
int sum = Stream.of(1, 2, 3, 4).reduce(0, Integer::sum);
System.out.println("sum            -> " + sum);
// => sum            -> 10
System.out.println("空流带种子     -> " + Stream.<Integer>empty().reduce(10, Integer::sum));
// => 空流带种子     -> 10
System.out.println("字符串拼接     -> " + Stream.of("a", "b", "c").reduce("", (a, b) -> a + b));
// => 字符串拼接     -> abc
```
<!-- /doctest -->

**无种子：空流得到 `Optional.empty()`，结果为 `null` 抛异常**

<!-- doctest java/util/stream/Stream/StreamJob034.java#reduce-no-identity -->
```java
Optional<Integer> max = Stream.of(3, 7, 2).reduce((a, b) -> a > b ? a : b);
System.out.println("max        -> " + max);
// => max        -> Optional[7]
System.out.println("单元素流   -> " + Stream.of(42).reduce(Integer::sum));
// => 单元素流   -> Optional[42]
System.out.println("空流       -> " + Stream.<Integer>empty().reduce(Integer::sum));
// => 空流       -> Optional.empty
try {
    System.out.println(Stream.of(1, 2).reduce((a, b) -> (Integer) null));
// => 归约结果为 null -> java.lang.NullPointerException
} catch (NullPointerException ex) {
    System.out.println("归约结果为 null -> " + ex.getClass().getName());
}
```
<!-- /doctest -->

**三参数：结果类型可以不同于元素类型，并支持并行合并**

<!-- doctest java/util/stream/Stream/StreamJob034.java#reduce-three-arg -->
```java
int total = Stream.of(1, 2, 3, 4).reduce(0, (acc, x) -> acc + x, (a, b) -> a + b);
System.out.println("sum -> " + total);
// => sum -> 10
System.out.println("空流 -> " + Stream.<Integer>empty().reduce(5, (acc, x) -> acc + x, (a, b) -> a + b));
// => 空流 -> 5
int parallelSum = Stream.of(1, 2, 3, 4, 5, 6).parallel()
        .reduce(0, (acc, x) -> acc + x, (a, b) -> a + b);
System.out.println("并行 sum -> " + parallelSum);
// => 并行 sum -> 21
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#reduce-BinaryOperator, java.util.stream.Stream#reduce-T-BiFunctionU-superT-U-BinaryOperator, java.util.stream.Stream#reduce-T-BinaryOperator}}

## 参见

- {{Jref java.util.stream.Stream#collect-CollectorsuperT-T-R}}：归约到可变容器（如列表、集合）
- {{Jref java.util.stream.Stream#max}}：求最大值，归约的特例
- {{Jref java.util.stream.Stream#min}}：求最小值，归约的特例
- [`Stream`](../index.md)：这个类型的全部成员
