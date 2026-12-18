---
title: minBy()
compat: java.util.function.BinaryOperator#minBy
---

# minBy()

```java
public static BinaryOperator<T> minBy(java.util.Comparator<? super T> comparator)
```

## 描述

返回一个 `BinaryOperator`：按指定的 `Comparator` 比较两个元素，返回其中**较小**的那个。

这是静态工厂方法，类型参数 `T` 是操作数与比较器的元素类型，通常由赋值目标和调用上下文推断，例如 `BinaryOperator<Integer> min = BinaryOperator.minBy(Comparator.naturalOrder());`。调用 `minBy` 时只检查比较器并返回运算对象，比较发生在之后每次 `apply` 时。

对任意两个操作数 `a`、`b`，返回的运算对象按传入的比较器选择较小者：当 `comparator.compare(a, b) <= 0` 时返回第一个操作数 `a`，否则返回第二个操作数 `b`，因此两者比较结果相等时返回**第一个**操作数；返回的是操作数本身，不会复制或改造它。

比较器本身是否接受 `null` 由比较器决定；比较过程中比较器抛出的异常会原样传给 `apply` 的调用方。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用来比较两个值的比较器，类型为 <code>Comparator&lt;? super T&gt;</code>，即可以接受更宽泛元素类型的比较器也能传入。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `BinaryOperator<T>`，它的 `apply(a, b)` 按传入的比较器返回两个操作数中**较小**的那个（比较结果相等时返回第一个操作数）。每次调用 `minBy` 都返回新的运算对象，多个运算对象互不影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `comparator` 为 `null` | `NullPointerException` |

异常在调用 `minBy` 时立即抛出，而不是等到 `apply` 时。

## 示例

**自然顺序与自定义比较器**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#minBy-basic -->
```java
List<Integer> minNumbers = Arrays.asList(1, 2, 3, 4);
BinaryOperator<Integer> minNatural = BinaryOperator.minBy(Comparator.<Integer>naturalOrder());
System.out.println("minBy(naturalOrder).apply(3, 7): " + minNatural.apply(3, 7));
// => minBy(naturalOrder).apply(3, 7): 3
System.out.println("minBy(naturalOrder).apply(7, 3): " + minNatural.apply(7, 3));
// => minBy(naturalOrder).apply(7, 3): 3
System.out.println("minBy(naturalOrder).apply(5, 5): " + minNatural.apply(5, 5));
// => minBy(naturalOrder).apply(5, 5): 5
System.out.println("reduce 取最小值: " + minNumbers.stream().reduce(minNatural).get());
// => reduce 取最小值: 1
BinaryOperator<String> minByLength = BinaryOperator.minBy(Comparator.comparingInt(String::length));
System.out.println("按长度取较短: " + minByLength.apply("cat", "elephant"));
// => 按长度取较短: cat
System.out.println("按长度取较短: " + minByLength.apply("elephant", "cat"));
// => 按长度取较短: cat
List<String> words = Arrays.asList("pear", "fig", "banana", "kiwi");
System.out.println("reduce 取最短单词: " + words.stream().reduce(minByLength).get());
// => reduce 取最短单词: fig
```
<!-- /doctest -->

`minBy` 返回的运算可以直接交给 `Stream.reduce` 求最小值；按长度比较的 `Comparator.comparingInt(String::length)` 则让「最小」变成「最短」。

**比较结果相等时返回第一个操作数**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#minBy-tie -->
```java
BinaryOperator<String> minByLengthTie = BinaryOperator.minBy(Comparator.comparingInt(String::length));
System.out.println("长度相同返回第一个操作数: " + minByLengthTie.apply("bb", "aa"));
// => 长度相同返回第一个操作数: bb
System.out.println("换一下顺序: " + minByLengthTie.apply("aa", "bb"));
// => 换一下顺序: aa
```
<!-- /doctest -->

两个字符串长度相同，`compare` 返回 0，满足 `<= 0`，所以返回第一个操作数：`apply("bb", "aa")` 得 `"bb"`，交换参数后得 `"aa"`。

**比较器为 null**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#minBy-null -->
```java
try {
    BinaryOperator.minBy(null);
} catch (NullPointerException e) {
    System.out.println("minBy(null) 抛出: " + e.getClass().getSimpleName());
// => minBy(null) 抛出: NullPointerException
}
BinaryOperator<String> nullSafeMin = BinaryOperator.minBy(Comparator.nullsLast(Comparator.<String>naturalOrder()));
System.out.println("comparator 自己容忍 null: " + nullSafeMin.apply("a", null));
// => comparator 自己容忍 null: a
```
<!-- /doctest -->

比较器本身可以设计成容忍 `null` 元素，例如 `Comparator.nullsLast`；但传入的 `comparator` 引用本身不能是 `null`。

## 版本兼容性

{{Compat java.util.function.BinaryOperator#minBy}}

## 参见

- {{Jref java.util.function.BinaryOperator#maxBy}} —— 按比较器取较大者
- {{Jref java.util.function.BiFunction#apply}} —— `minBy` 返回对象的函数式方法
- [`BinaryOperator`](../index.md) —— 这个接口的全部成员
