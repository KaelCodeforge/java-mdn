---
title: maxBy()
compat: java.util.function.BinaryOperator#maxBy
---

# maxBy()

```java
public static BinaryOperator<T> maxBy(java.util.Comparator<? super T> comparator)
```

## 描述

返回一个 `BinaryOperator`：按指定的 `Comparator` 比较两个元素，返回其中**较大**的那个。

这是静态工厂方法，类型参数 `T` 是操作数与比较器的元素类型，通常由赋值目标和调用上下文推断，例如 `BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder());`。调用 `maxBy` 时只检查比较器并返回运算对象，比较发生在之后每次 `apply` 时。

对任意两个操作数 `a`、`b`，返回的运算对象按传入的比较器选择较大者：当 `comparator.compare(a, b) >= 0` 时返回第一个操作数 `a`，否则返回第二个操作数 `b`，因此两者比较结果相等时返回**第一个**操作数；返回的是操作数本身，不会复制或改造它。

比较器本身是否接受 `null` 由比较器决定；比较过程中比较器抛出的异常会原样传给 `apply` 的调用方。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用来比较两个值的比较器，类型为 <code>Comparator&lt;? super T&gt;</code>，即可以接受更宽泛元素类型的比较器也能传入。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `BinaryOperator<T>`，它的 `apply(a, b)` 按传入的比较器返回两个操作数中**较大**的那个（比较结果相等时返回第一个操作数）。每次调用 `maxBy` 都返回新的运算对象，多个运算对象互不影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `comparator` 为 `null` | `NullPointerException` |

异常在调用 `maxBy` 时立即抛出，而不是等到 `apply` 时。

## 示例

**自然顺序与自定义比较器**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#maxBy-basic -->
```java
List<Integer> maxNumbers = Arrays.asList(1, 2, 3, 4);
BinaryOperator<Integer> maxNatural = BinaryOperator.maxBy(Comparator.<Integer>naturalOrder());
System.out.println("maxBy(naturalOrder).apply(3, 7): " + maxNatural.apply(3, 7));
// => maxBy(naturalOrder).apply(3, 7): 7
System.out.println("maxBy(naturalOrder).apply(7, 3): " + maxNatural.apply(7, 3));
// => maxBy(naturalOrder).apply(7, 3): 7
System.out.println("maxBy(naturalOrder).apply(5, 5): " + maxNatural.apply(5, 5));
// => maxBy(naturalOrder).apply(5, 5): 5
System.out.println("reduce 取最大值: " + maxNumbers.stream().reduce(maxNatural).get());
// => reduce 取最大值: 4
BinaryOperator<String> maxByLength = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
System.out.println("按长度取较长: " + maxByLength.apply("cat", "elephant"));
// => 按长度取较长: elephant
System.out.println("按长度取较长: " + maxByLength.apply("elephant", "cat"));
// => 按长度取较长: elephant
```
<!-- /doctest -->

`maxBy` 返回的运算可以直接交给 `Stream.reduce` 求最大值；按长度比较的 `Comparator.comparingInt(String::length)` 则让「最大」变成「最长」。

**比较结果相等时返回第一个操作数**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#maxBy-tie -->
```java
BinaryOperator<String> maxByLengthTie = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
System.out.println("长度相同返回第一个操作数: " + maxByLengthTie.apply("bb", "aa"));
// => 长度相同返回第一个操作数: bb
System.out.println("换一下顺序: " + maxByLengthTie.apply("aa", "bb"));
// => 换一下顺序: aa
```
<!-- /doctest -->

两个字符串长度相同，`compare` 返回 0，满足 `>= 0`，所以返回第一个操作数：`apply("bb", "aa")` 得 `"bb"`，交换参数后得 `"aa"`。

**比较器为 null**

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#maxBy-null -->
```java
try {
    BinaryOperator.maxBy(null);
} catch (NullPointerException e) {
    System.out.println("maxBy(null) 抛出: " + e.getClass().getSimpleName());
// => maxBy(null) 抛出: NullPointerException
}
BinaryOperator<String> nullSafe = BinaryOperator.maxBy(Comparator.nullsFirst(Comparator.<String>naturalOrder()));
System.out.println("comparator 自己容忍 null: " + nullSafe.apply(null, "a"));
// => comparator 自己容忍 null: a
```
<!-- /doctest -->

比较器本身可以设计成容忍 `null` 元素，例如 `Comparator.nullsFirst`；但传入的 `comparator` 引用本身不能是 `null`。

## 版本兼容性

{{Compat java.util.function.BinaryOperator#maxBy}}

## 参见

- {{Jref java.util.function.BinaryOperator#minBy}} —— 按比较器取较小者
- {{Jref java.util.function.BiFunction#apply}} —— `maxBy` 返回对象的函数式方法
- [`BinaryOperator`](../index.md) —— 这个接口的全部成员
