---
title: andThen()
compat: java.util.function.DoubleUnaryOperator#andThen
---

# andThen()

```java
public DoubleUnaryOperator andThen(java.util.function.DoubleUnaryOperator after)
```

## 描述

返回一个组合运算符：先对输入应用当前运算符，再把结果交给传入的运算符 `after` 计算。对输入 `t`，组合运算符的结果等价于 `after.applyAsDouble(applyAsDouble(t))`：先算当前运算符，再算传入的 `after`。

求值时任一运算符抛出的异常都会原样传给组合运算符的调用方；如果当前运算符抛了异常，`after` 不会被调用。

## 参数

<dl class="api-list">
<dt><code>after</code></dt>
<dd>在当前运算符<b>之后</b>应用的运算符：它接收当前运算符的输出作为输入。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `DoubleUnaryOperator`，当前运算符和 `after` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `after` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#and-then-basic -->
```java
DoubleUnaryOperator doubleFirst = value -> value * 2.0;
DoubleUnaryOperator addOneAfter = value -> value + 1.0;
DoubleUnaryOperator doubleThenAdd = doubleFirst.andThen(addOneAfter);
System.out.println("(3.0 * 2.0) + 1.0 = " + doubleThenAdd.applyAsDouble(3.0));
// => (3.0 * 2.0) + 1.0 = 7.0
DoubleUnaryOperator addThenDouble = addOneAfter.andThen(doubleFirst);
System.out.println("(3.0 + 1.0) * 2.0 = " + addThenDouble.applyAsDouble(3.0));
// => (3.0 + 1.0) * 2.0 = 8.0
```
<!-- /doctest -->

执行顺序可以用一枚日志观察：调用链里当前运算符先记录，`after` 后记录。

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#and-then-order -->
```java
StringBuilder log = new StringBuilder();
DoubleUnaryOperator firstStep = value -> {
    log.append("this(").append(value).append(") ");
    return value * 10.0;
};
DoubleUnaryOperator secondStep = value -> {
    log.append("after(").append(value).append(") ");
    return value + 1.0;
};
DoubleUnaryOperator composed = firstStep.andThen(secondStep);
System.out.println("结果: " + composed.applyAsDouble(2.0) + "，执行顺序: " + log.toString().trim());
// => 结果: 21.0，执行顺序: this(2.0) after(20.0)
```
<!-- /doctest -->

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#and-then-null -->
```java
DoubleUnaryOperator doubleNonNull = value -> value * 2.0;
try {
    doubleNonNull.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#and-then-exception -->
```java
DoubleUnaryOperator boom = value -> {
    throw new IllegalStateException("boom at " + value);
};
final int[] afterCalls = {0};
DoubleUnaryOperator countingAfter = value -> {
    afterCalls[0]++;
    return value + 1.0;
};
DoubleUnaryOperator boomThenSafe = boom.andThen(countingAfter);
try {
    boomThenSafe.applyAsDouble(5.0);
} catch (IllegalStateException e) {
    System.out.println("异常原样传给调用方: " + e.getMessage() + "，after 调用次数: " + afterCalls[0]);
// => 异常原样传给调用方: boom at 5.0，after 调用次数: 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#andThen}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#compose}} —— 反方向组合：`f.compose(g)` 表示 `f(g(x))`
- {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}} —— 单个运算符本身
- {{Jref java.util.function.DoubleUnaryOperator#identity}} —— 不做任何变换的恒等运算符
- [`DoubleUnaryOperator`](../index.md) —— 这个接口的全部成员
