---
title: accept()
compat: java.util.function.DoubleConsumer#accept
---

# accept()

```java
public abstract void accept(double value)
```

## 描述

对给定的 `double` 执行本消费操作，不返回结果。

`accept` 是 `DoubleConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> System.out.println(value)` 就是在实现这个方法。调用方通过它触发副作用（打印、累加、记录等），结果体现在外部状态上而不是返回值里。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要消费的 <code>double</code> 值。可能是 <code>NaN</code>、正负无穷或 <code>-0.0</code>，接口本身不限制输入，是否区分这些特殊值由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 异常

接口声明本身不抛受检异常；实现里抛出的异常会原样传给 `accept` 的调用方。

## 示例

**基本消费**

<!-- doctest java/util/function/DoubleConsumer/DoubleConsumerBasics.java#accept-basic -->
```java
StringBuilder result = new StringBuilder();
DoubleConsumer printAbs = value -> result.append(Math.abs(value)).append(' ');
printAbs.accept(-4.5);
printAbs.accept(0.0);
System.out.println("绝对值: " + result.toString().trim());
// => 绝对值: 4.5 0.0
```
<!-- /doctest -->

**特殊浮点值原样传入**

<!-- doctest java/util/function/DoubleConsumer/DoubleConsumerBasics.java#accept-special-values -->
```java
StringBuilder labels = new StringBuilder();
DoubleConsumer describe = value -> {
    if (Double.isNaN(value)) {
        labels.append("NaN;");
    } else if (Double.isInfinite(value)) {
        labels.append(value > 0 ? "正无穷;" : "负无穷;");
    } else {
        labels.append("有限值:").append(value).append(';');
    }
};
describe.accept(Double.NaN);
describe.accept(Double.POSITIVE_INFINITY);
describe.accept(Double.NEGATIVE_INFINITY);
describe.accept(1.5);
System.out.println(labels);
// => NaN;正无穷;负无穷;有限值:1.5;
```
<!-- /doctest -->

`-0.0`、`NaN` 和无穷大不会被接口过滤，按普通的 `double` 比较规则处理（例如 `-0.0 == 0.0` 为 `true`，`NaN` 与任何值比较都为 `false`）。

**通过外部状态承接副作用**

<!-- doctest java/util/function/DoubleConsumer/DoubleConsumerBasics.java#accept-side-effect -->
```java
final double[] sum = {0.0};
DoubleConsumer addToSum = value -> sum[0] += value;
double[] samples = {1.5, 2.5, -1.0};
for (double sample : samples) {
    addToSum.accept(sample);
}
System.out.println("累加结果: " + sum[0]);
// => 累加结果: 3.0
```
<!-- /doctest -->

`DoubleConsumer` 不返回结果，所谓“消费”的效果落在它捕获的外部状态上，例如上例的数组元素；每次 `accept` 都会执行一遍 lambda 体。

## 版本兼容性

{{Compat java.util.function.DoubleConsumer#accept}}

## 参见

- {{Jref java.util.function.DoubleConsumer#andThen}} —— 在本操作之后再接一个消费者
- [`DoubleConsumer`](../index.md) —— 这个接口的全部成员
