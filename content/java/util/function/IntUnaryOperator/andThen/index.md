---
title: andThen()
compat: java.util.function.IntUnaryOperator#andThen
---

# andThen()

```java
public IntUnaryOperator andThen(java.util.function.IntUnaryOperator after)
```

## 描述

返回一个组合运算符：先对输入应用当前运算符，再把结果交给传入的运算符 `after` 计算。对输入 `t`，组合运算符的结果等价于 `after.applyAsInt(applyAsInt(t))`：先算当前运算符，再算传入的 `after`。

求值时任一运算符抛出的异常都会原样传给组合运算符的调用方；如果当前运算符抛了异常，`after` 不会被调用。

## 参数

<dl class="api-list">
<dt><code>after</code></dt>
<dd>在当前运算符<b>之后</b>应用的运算符：它接收当前运算符的输出作为输入。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `IntUnaryOperator`，当前运算符和 `after` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `after` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#and-then-basic -->
```java
IntUnaryOperator doubleFirst = x -> x * 2;
IntUnaryOperator addOneAfter = x -> x + 1;
IntUnaryOperator doubleThenAdd = doubleFirst.andThen(addOneAfter);
System.out.println("(3 * 2) + 1 = " + doubleThenAdd.applyAsInt(3));
// => (3 * 2) + 1 = 7
IntUnaryOperator addThenDouble = addOneAfter.andThen(doubleFirst);
System.out.println("(3 + 1) * 2 = " + addThenDouble.applyAsInt(3));
// => (3 + 1) * 2 = 8
```
<!-- /doctest -->

`andThen` 的先后顺序和 {{Jref java.util.function.IntUnaryOperator#compose}} 正好相反：`f.andThen(g)` 表示 `g(f(x))`。

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#and-then-null -->
```java
IntUnaryOperator doubleNonNull = x -> x * 2;
try {
    doubleNonNull.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

<!-- doctest java/util/function/IntUnaryOperator/IntUnaryOperatorBasics.java#and-then-exception -->
```java
IntUnaryOperator boom = x -> {
    throw new IllegalStateException("boom at " + x);
};
IntUnaryOperator safe = x -> x + 1;
IntUnaryOperator boomThenSafe = boom.andThen(safe);
try {
    boomThenSafe.applyAsInt(5);
} catch (IllegalStateException e) {
    System.out.println("异常原样传给调用方: " + e.getMessage());
// => 异常原样传给调用方: boom at 5
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntUnaryOperator#andThen}}

## 参见

- {{Jref java.util.function.IntUnaryOperator#compose}} —— 反方向组合：`f.compose(g)` 表示 `f(g(x))`
- {{Jref java.util.function.IntUnaryOperator#applyAsInt}} —— 单个运算符本身
- {{Jref java.util.function.IntUnaryOperator#identity}} —— 不做任何变换的恒等运算符
- [`IntUnaryOperator`](../index.md) —— 这个接口的全部成员
