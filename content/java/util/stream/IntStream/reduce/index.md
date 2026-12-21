---
title: reduce()
compat: java.util.stream.IntStream#reduce
---

# reduce()

```java
public abstract OptionalInt reduce(java.util.function.IntBinaryOperator operation)
public abstract int reduce(int identity, java.util.function.IntBinaryOperator operation)
```

## 描述

`IntStream` 的 **`reduce`** 把流中所有元素通过一个结合性的二元运算折叠成一个值，有两个重载：带 `identity` 的把空流归约为 `identity` 本身并返回 `int`；不带 `identity` 的把空流表示为 `OptionalInt.empty()`。两者都是**终端操作**。

`sum`、`min`、`max`、`average` 都是规约的特例，例如求和可以写成：

```java
int sum = integers.reduce(0, Integer::sum);
```

与循环里维护一个累加变量相比，`reduce` 式的写法在并行时更容易安全地拆分与合并，数据竞争的风险小得多。

两种规约都不要求顺序执行，因此可以无缝并行化，不需要额外同步。

## 参数

<dl class="api-list">
<dt><code>operation</code></dt>
<dd>把两个值合成一个值的函数（<code>IntBinaryOperator</code>），必须满足结合律，并且无状态、不干扰。</dd>
<dt><code>identity</code></dt>
<dd>累加运算的单位元：对所有 <code>x</code>，<code>operation.applyAsInt(identity, x)</code> 都等于 <code>x</code>，例如求和的 <code>0</code>、求积的 <code>1</code>。只有带 <code>identity</code> 的重载有它。</dd>
</dl>

## 返回值

- `reduce(int identity, IntBinaryOperator operation)`：返回 `int`，等价于 `result = identity; for (int e : 流) result = operation.applyAsInt(result, e);`。流为空时直接返回 `identity`。
- `reduce(IntBinaryOperator operation)`：返回 `OptionalInt`，流为空时返回 `OptionalInt.empty()`；只有一个元素时直接返回该元素，不调用 `operation`。

## 示例

**带 identity 的重载**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#reduce-with-identity -->
```java
System.out.println("求和 reduce(0, Integer::sum): " + IntStream.rangeClosed(1, 5).reduce(0, Integer::sum));
// => 求和 reduce(0, Integer::sum): 15
System.out.println("求积 reduce(1, (a, b) -> a * b): " + IntStream.of(2, 3, 4).reduce(1, (a, b) -> a * b));
// => 求积 reduce(1, (a, b) -> a * b): 24
System.out.println("最大值 reduce(Integer.MIN_VALUE, Integer::max): " + IntStream.of(-5, -2, -9).reduce(Integer.MIN_VALUE, Integer::max));
// => 最大值 reduce(Integer.MIN_VALUE, Integer::max): -2
System.out.println("空流直接得到 identity: " + IntStream.empty().reduce(42, Integer::sum));
// => 空流直接得到 identity: 42
```
<!-- /doctest -->

**不带 identity 的重载（返回 OptionalInt）**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#reduce-no-identity -->
```java
System.out.println("求和 reduce(Integer::sum): " + IntStream.rangeClosed(1, 5).reduce(Integer::sum));
// => 求和 reduce(Integer::sum): OptionalInt[15]
System.out.println("最大值 reduce(Integer::max): " + IntStream.of(3, 1, 4, 1, 5).reduce(Integer::max));
// => 最大值 reduce(Integer::max): OptionalInt[5]
System.out.println("空流: " + IntStream.empty().reduce(Integer::sum));
// => 空流: OptionalInt.empty
System.out.println("单元素流不调用 operation: " + IntStream.of(7).reduce((a, b) -> a + b));
// => 单元素流不调用 operation: OptionalInt[7]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#reduce-IntBinaryOperator, java.util.stream.IntStream#reduce-int-IntBinaryOperator}}

## 参见

- {{Jref java.util.stream.IntStream#sum}}：求和，等价于 `reduce(0, Integer::sum)`
- {{Jref java.util.stream.IntStream#min}}：最小值的规约特例
- {{Jref java.util.stream.IntStream#max}}：最大值的规约特例
- {{Jref java.util.stream.IntStream#collect}}：可变规约
- [`IntStream`](../index.md)：这个类型的全部成员
