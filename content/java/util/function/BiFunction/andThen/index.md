---
title: andThen()
compat: java.util.function.BiFunction#andThen
---

# andThen()

```java
public BiFunction<T, U, V> andThen(java.util.function.Function<? super R, ? extends V> after)
```

## 描述

返回一个组合函数：先对两个输入应用当前函数算出结果，再把结果交给传入的函数 `after` 计算。返回的函数输入仍是 `T` 和 `U`，输出类型从 `R` 变成了 `V`（`V` 是 `after` 的结果类型，由方法自身的类型参数引入）。对输入 `t`、`u`，组合函数的结果等价于 `after.apply(apply(t, u))`：先算当前函数，再算传入的 `after`。求值时任一函数抛出的异常都会原样传给组合函数的调用方；如果当前函数抛了异常，`after` 不会被调用。

## 参数

<dl class="api-list">
<dt><code>after</code></dt>
<dd>在当前函数<b>之后</b>应用的函数：它接收当前函数的输出（类型 <code>R</code> 或其父类型）作为输入，产出类型 <code>V</code>（或其子类型）的结果。因为参数类型是 <code>Function&lt;? super R, ? extends V&gt;</code>，接受输入更宽、输出更窄的函数也能传进来。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `BiFunction<T, U, V>`，当前函数和 `after` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `after` 为 `null` | `NullPointerException` |

## 示例

**返回值的类型变化**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#andThen-basic -->
```java
BiFunction<Integer, Integer, Integer> multiply = (left, right) -> left * right;
Function<Integer, String> bracket = value -> "[" + value + "]";
BiFunction<Integer, Integer, String> multiplyThenBracket = multiply.andThen(bracket);
System.out.println("multiplyThenBracket.apply(3, 4): " + multiplyThenBracket.apply(3, 4));
// => multiplyThenBracket.apply(3, 4): [12]
BiFunction<Integer, Integer, Integer> addOne = multiply.andThen(value -> value + 1);
System.out.println("multiply.andThen(+1).apply(3, 4): " + addOne.apply(3, 4));
// => multiply.andThen(+1).apply(3, 4): 13
```
<!-- /doctest -->

`multiply` 是 `BiFunction<Integer, Integer, Integer>`，接上 `Function<Integer, String>` 之后变成 `BiFunction<Integer, Integer, String>`。

**执行顺序**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#andThen-order -->
```java
StringBuilder log = new StringBuilder();
BiFunction<Integer, Integer, Integer> first = (left, right) -> {
    log.append("this(").append(left).append(",").append(right).append(") ");
    return left + right;
};
Function<Integer, String> second = value -> {
    log.append("after(").append(value).append(")");
    return "<" + value + ">";
};
BiFunction<Integer, Integer, String> composed = first.andThen(second);
System.out.println("结果: " + composed.apply(2, 3) + "，执行顺序: " + log.toString().trim());
// => 结果: <5>，执行顺序: this(2,3) after(5)
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#andThen-null -->
```java
BiFunction<String, String, String> concat = (left, right) -> left + right;
try {
    concat.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传播**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#andThen-exception -->
```java
BiFunction<String, String, String> boom = (left, right) -> {
    throw new IllegalStateException("this 出错");
};
final int[] afterCalls = {0};
Function<String, String> countingAfter = value -> {
    afterCalls[0]++;
    return value;
};
BiFunction<String, String, String> boomThenAfter = boom.andThen(countingAfter);
try {
    boomThenAfter.apply("x", "y");
} catch (IllegalStateException e) {
    System.out.println("this 抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
// => this 抛异常: this 出错，after 调用次数: 0
}
BiFunction<String, String, String> ok = (left, right) -> left + right;
BiFunction<String, String, String> afterBoom = ok.andThen(value -> {
    throw new IllegalArgumentException("after 出错");
});
try {
    afterBoom.apply("x", "y");
} catch (IllegalArgumentException e) {
    System.out.println("after 抛出的异常原样传出: " + e.getMessage());
// => after 抛出的异常原样传出: after 出错
}
```
<!-- /doctest -->

当前函数抛出异常时 `after` 一次都不会被调用；`after` 抛出的异常则原样传给调用方。

## 版本兼容性

{{Compat java.util.function.BiFunction#andThen}}

## 参见

- {{Jref java.util.function.BiFunction#apply}} —— 接口的函数式方法
- {{Jref java.util.function.Function#andThen}} —— 单参数版本的同名组合方法
- [`BiFunction`](../index.md) —— 这个接口的全部成员
