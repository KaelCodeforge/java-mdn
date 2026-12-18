---
title: compose()
compat: java.util.function.LongUnaryOperator#compose
---

# compose()

```java
public LongUnaryOperator compose(java.util.function.LongUnaryOperator operand)
```

## 描述

返回一个组合运算符：先对输入应用传入的运算符 `operand`，再把它的结果交给当前运算符计算。对输入 `t`，组合运算符的结果等价于 `applyAsLong(operand.applyAsLong(t))`：先算传入的 `operand`，再算当前运算符。

求值时任一运算符抛出的异常都会原样传给组合运算符的调用方；如果 `operand` 抛了异常，当前运算符不会被调用。

## 参数

<dl class="api-list">
<dt><code>operand</code></dt>
<dd>在当前运算符<b>之前</b>应用的运算符（JDK 文档里把它记作 <code>before</code>）：它先处理输入，输出再成为当前运算符的输入。调用 <code>compose</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `LongUnaryOperator`，当前运算符和 `operand` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `operand` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#compose-basic -->
```java
LongUnaryOperator doubleSecond = x -> x * 2;
LongUnaryOperator addOneFirst = x -> x + 1;
LongUnaryOperator composeAddThenDouble = doubleSecond.compose(addOneFirst);
System.out.println("(3L + 1) * 2 = " + composeAddThenDouble.applyAsLong(3L));
// => (3L + 1) * 2 = 8
LongUnaryOperator composeDoubleThenAdd = addOneFirst.compose(doubleSecond);
System.out.println("(3L * 2) + 1 = " + composeDoubleThenAdd.applyAsLong(3L));
// => (3L * 2) + 1 = 7
```
<!-- /doctest -->

顺序可以用一枚日志观察：调用链里 `before` 先记录，当前运算符后记录。

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#compose-order -->
```java
StringBuilder log = new StringBuilder();
LongUnaryOperator firstStep = x -> {
    log.append("before(").append(x).append(") ");
    return x * 10;
};
LongUnaryOperator secondStep = x -> {
    log.append("this(").append(x).append(") ");
    return x + 1;
};
LongUnaryOperator composed = secondStep.compose(firstStep);
System.out.println("结果: " + composed.applyAsLong(2L) + "，执行顺序: " + log.toString().trim());
// => 结果: 21，执行顺序: before(2) this(20)
```
<!-- /doctest -->

<!-- doctest java/util/function/LongUnaryOperator/LongUnaryOperatorBasics.java#compose-null -->
```java
LongUnaryOperator doubleCompose = x -> x * 2;
try {
    doubleCompose.compose(null);
} catch (NullPointerException e) {
    System.out.println("compose(null) 抛出: " + e.getClass().getSimpleName());
// => compose(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongUnaryOperator#compose}}

## 参见

- {{Jref java.util.function.LongUnaryOperator#andThen}} —— 反方向组合：`f.andThen(g)` 表示 `g(f(x))`
- {{Jref java.util.function.LongUnaryOperator#applyAsLong}} —— 单个运算符本身
- {{Jref java.util.function.LongUnaryOperator#identity}} —— 不做任何变换的恒等运算符
- [`LongUnaryOperator`](../index.md) —— 这个接口的全部成员
