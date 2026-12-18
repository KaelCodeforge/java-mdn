---
title: andThen()
compat: java.util.function.Function#andThen
---

# andThen()

```java
public Function<T, V> andThen(java.util.function.Function<? super R, ? extends V> after)
```

## 描述

返回一个组合函数：先对输入应用当前函数，再把结果交给传入的函数 `after` 计算。对输入 `t`，组合函数的结果等价于 `after.apply(apply(t))`：先算当前函数，再算传入的 `after`。

求值时任一函数抛出的异常都会原样传给组合函数的调用方；如果当前函数抛了异常，`after` 不会被调用。

## 参数

<dl class="api-list">
<dt><code>after</code></dt>
<dd>在当前函数<b>之后</b>应用的函数：它接收当前函数的输出（类型 <code>R</code> 或其父类型）作为输入，产出类型 <code>V</code>（或其子类型）的结果。因为参数类型是 <code>Function&lt;? super R, ? extends V&gt;</code>，接受输入更宽、输出更窄的函数也能传进来。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `Function<T, V>`，当前函数和 `after` 本身都不受影响。返回的函数输入仍是 `T`，输出变成 `after` 的结果类型 `V`（类型参数从 `R` 变为 `V`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `after` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/Function/FunctionBasics.java#and-then-basic -->
```java
Function<Integer, Integer> doubleFirst = number -> number * 2;
Function<Integer, String> toTextAfter = number -> "[" + number + "]";
Function<Integer, String> doubleThenText = doubleFirst.andThen(toTextAfter);
System.out.println("doubleThenText.apply(4): " + doubleThenText.apply(4));
// => doubleThenText.apply(4): [8]
Function<Integer, Integer> addOneAfter = number -> number + 1;
Function<Integer, Integer> doubleThenAdd = doubleFirst.andThen(addOneAfter);
System.out.println("(3 * 2) + 1 = " + doubleThenAdd.apply(3));
// => (3 * 2) + 1 = 7
Function<Integer, Integer> addThenDouble = addOneAfter.andThen(doubleFirst);
System.out.println("(3 + 1) * 2 = " + addThenDouble.apply(3));
// => (3 + 1) * 2 = 8
```
<!-- /doctest -->

执行顺序可以用一枚日志观察：调用链里当前函数先记录，`after` 后记录。

<!-- doctest java/util/function/Function/FunctionBasics.java#and-then-order -->
```java
StringBuilder log = new StringBuilder();
Function<Integer, Integer> firstStep = number -> {
    log.append("this(").append(number).append(") ");
    return number * 10;
};
Function<Integer, Integer> secondStep = number -> {
    log.append("after(").append(number).append(") ");
    return number + 1;
};
Function<Integer, Integer> composedAfter = firstStep.andThen(secondStep);
System.out.println("结果: " + composedAfter.apply(2) + "，执行顺序: " + log.toString().trim());
// => 结果: 21，执行顺序: this(2) after(20)
```
<!-- /doctest -->

<!-- doctest java/util/function/Function/FunctionBasics.java#and-then-null -->
```java
Function<String, Integer> lengthNonNull = text -> text.length();
try {
    lengthNonNull.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

<!-- doctest java/util/function/Function/FunctionBasics.java#and-then-exception -->
```java
Function<String, String> boom = text -> {
    throw new IllegalStateException("boom at " + text);
};
final int[] afterCalls = {0};
Function<String, String> countingAfter = text -> {
    afterCalls[0]++;
    return text + "!";
};
Function<String, String> boomThenSafe = boom.andThen(countingAfter);
try {
    boomThenSafe.apply("x");
} catch (IllegalStateException e) {
    System.out.println("异常原样传给调用方: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
// => 异常原样传给调用方: boom at x，after 调用次数: 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Function#andThen}}

## 参见

- {{Jref java.util.function.Function#compose}} —— 反方向组合：`f.compose(g)` 表示 `f(g(x))`
- {{Jref java.util.function.Function#apply}} —— 单个函数本身
- {{Jref java.util.function.Function#identity}} —— 不做任何变换的恒等函数
- [`Function`](../index.md) —— 这个接口的全部成员
