---
title: compose()
compat: java.util.function.Function#compose
---

# compose()

```java
public Function<V, R> compose(java.util.function.Function<? super V, ? extends T> before)
```

## 描述

返回一个组合函数：先对输入应用传入的函数 `before`，再把它的结果交给当前函数计算。对输入 `v`，组合函数的结果等价于 `apply(before.apply(v))`：先算传入的 `before`，再算当前函数。

求值时任一函数抛出的异常都会原样传给组合函数的调用方；如果 `before` 抛了异常，当前函数不会被调用。

## 参数

<dl class="api-list">
<dt><code>before</code></dt>
<dd>在当前函数<b>之前</b>应用的函数：它接收类型 <code>V</code>（或其子类型）的输入，结果交给当前函数。因为参数类型是 <code>Function&lt;? super V, ? extends T&gt;</code>，接受输入更宽、输出更窄的函数也能传进来。调用 <code>compose</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `Function<V, R>`，当前函数和 `before` 本身都不受影响。返回的函数的输入变成 `before` 的输入类型 `V`，输出仍是当前函数的结果类型 `R`（类型参数从 `T` 变为 `V`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `before` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/Function/FunctionBasics.java#compose-basic -->
```java
Function<Integer, Integer> squareSecond = number -> number * number;
Function<Integer, Integer> addOneFirst = number -> number + 1;
Function<Integer, Integer> addThenSquare = squareSecond.compose(addOneFirst);
System.out.println("(3 + 1) * (3 + 1) = " + addThenSquare.apply(3));
// => (3 + 1) * (3 + 1) = 16
Function<Integer, Integer> squareThenAdd = addOneFirst.compose(squareSecond);
System.out.println("(3 * 3) + 1 = " + squareThenAdd.apply(3));
// => (3 * 3) + 1 = 10
```
<!-- /doctest -->

执行顺序可以用一枚日志观察：调用链里 `before` 先记录，当前函数后记录。

<!-- doctest java/util/function/Function/FunctionBasics.java#compose-order -->
```java
StringBuilder composeLog = new StringBuilder();
Function<Integer, Integer> beforeStep = number -> {
    composeLog.append("before(").append(number).append(") ");
    return number * 10;
};
Function<Integer, Integer> thisStep = number -> {
    composeLog.append("this(").append(number).append(") ");
    return number + 1;
};
Function<Integer, Integer> composedBefore = thisStep.compose(beforeStep);
System.out.println("结果: " + composedBefore.apply(2) + "，执行顺序: "
        + composeLog.toString().trim());
// => 结果: 21，执行顺序: before(2) this(20)
```
<!-- /doctest -->

<!-- doctest java/util/function/Function/FunctionBasics.java#compose-null -->
```java
Function<Integer, Integer> squareCompose = number -> number * number;
try {
    squareCompose.compose(null);
} catch (NullPointerException e) {
    System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
// => compose(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Function#compose}}

## 参见

- {{Jref java.util.function.Function#andThen}} —— 反方向组合：`f.andThen(g)` 表示 `g(f(x))`
- {{Jref java.util.function.Function#apply}} —— 单个函数本身
- {{Jref java.util.function.Function#identity}} —— 不做任何变换的恒等函数
- [`Function`](../index.md) —— 这个接口的全部成员
