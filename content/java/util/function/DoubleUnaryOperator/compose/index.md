---
title: compose()
compat: java.util.function.DoubleUnaryOperator#compose
---

# compose()

```java
public DoubleUnaryOperator compose(java.util.function.DoubleUnaryOperator operand)
```

## 描述

返回一个组合运算符：先对输入应用传入的运算符 `operand`，再把它的结果交给当前运算符计算。对输入 `t`，组合运算符的结果等价于 `applyAsDouble(operand.applyAsDouble(t))`：先算传入的 `operand`，再算当前运算符。

求值时任一运算符抛出的异常都会原样传给组合运算符的调用方；如果 `operand` 抛了异常，当前运算符不会被调用。

## 参数

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>在当前运算符<b>之前</b>应用的运算符（JDK 文档里把它记作 <code>before</code>）：它先处理输入，输出再成为当前运算符的输入。调用 <code>compose</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `DoubleUnaryOperator`，当前运算符和 `operand` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `operand` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#compose-basic -->
```java
DoubleUnaryOperator doubleSecond = value -> value * 2.0;
DoubleUnaryOperator addOneFirst = value -> value + 1.0;
DoubleUnaryOperator composeAddThenDouble = doubleSecond.compose(addOneFirst);
System.out.println("(3.0 + 1.0) * 2.0 = " + composeAddThenDouble.applyAsDouble(3.0));
// => (3.0 + 1.0) * 2.0 = 8.0
DoubleUnaryOperator composeDoubleThenAdd = addOneFirst.compose(doubleSecond);
System.out.println("(3.0 * 2.0) + 1.0 = " + composeDoubleThenAdd.applyAsDouble(3.0));
// => (3.0 * 2.0) + 1.0 = 7.0
```
<!-- /doctest -->

执行顺序可以用一枚日志观察：调用链里 `before`（也就是传入的 `operand`）先记录，当前运算符后记录。

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#compose-order -->
```java
StringBuilder composeLog = new StringBuilder();
DoubleUnaryOperator beforeStep = value -> {
    composeLog.append("before(").append(value).append(") ");
    return value * 10.0;
};
DoubleUnaryOperator thisStep = value -> {
    composeLog.append("this(").append(value).append(") ");
    return value + 1.0;
};
DoubleUnaryOperator composedCompose = thisStep.compose(beforeStep);
System.out.println("结果: " + composedCompose.applyAsDouble(2.0) + "，执行顺序: "
        + composeLog.toString().trim());
// => 结果: 21.0，执行顺序: before(2.0) this(20.0)
```
<!-- /doctest -->

<!-- doctest java/util/function/DoubleUnaryOperator/DoubleUnaryOperatorBasics.java#compose-null -->
```java
DoubleUnaryOperator doubleCompose = value -> value * 2.0;
try {
    doubleCompose.compose(null);
} catch (NullPointerException e) {
    System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
// => compose(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleUnaryOperator#compose}}

## 参见

- {{Jref java.util.function.DoubleUnaryOperator#andThen}} —— 反方向组合：`f.andThen(g)` 表示 `g(f(x))`
- {{Jref java.util.function.DoubleUnaryOperator#applyAsDouble}} —— 单个运算符本身
- {{Jref java.util.function.DoubleUnaryOperator#identity}} —— 不做任何变换的恒等运算符
- [`DoubleUnaryOperator`](../index.md) —— 这个接口的全部成员
