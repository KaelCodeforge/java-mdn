---
title: accept()
compat: java.util.function.ObjDoubleConsumer#accept
---

# accept()

```java
public abstract void accept(T value, double other)
```

## 描述

对给定的对象和 `double` 参数执行本消费操作，不返回结果。

`accept` 是 `ObjDoubleConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `(sb, score) -> sb.append(score)` 就是在实现这个方法。调用方通过它触发副作用（修改对象、打印、累加、记录等），结果体现在外部状态或对象状态上而不是返回值里。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要操作的对象，类型是类型参数 <code>T</code>。接口不检查它是否为 <code>null</code>，实现里直接调用其方法时可能抛 <code>NullPointerException</code>。</dd>
<dt><code>other</code></dt>
<dd>要配合对象消费的 <code>double</code> 值。可能是 <code>NaN</code>、正负无穷或 <code>-0.0</code>，接口本身不限制输入，是否特殊处理由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 异常

接口声明本身不抛受检异常；实现里抛出的异常（包括传入 `null` 对象时实现触发的 `NullPointerException`）会原样传给 `accept` 的调用方。

## 示例

**基本消费**

<!-- doctest java/util/function/ObjDoubleConsumer/ObjDoubleConsumerBasics.java#accept-basic -->
```java
List<Integer> rounded = new ArrayList<>();
ObjDoubleConsumer<List<Integer>> rounder = (list, value) -> list.add((int) Math.round(value));
rounder.accept(rounded, 2.4);
rounder.accept(rounded, 2.5);
rounder.accept(rounded, -1.5);
System.out.println("四舍五入结果: " + rounded);
// => 四舍五入结果: [2, 3, -1]
```
<!-- /doctest -->

**特殊浮点值原样传入**

<!-- doctest java/util/function/ObjDoubleConsumer/ObjDoubleConsumerBasics.java#accept-special-double -->
```java
StringBuilder labels = new StringBuilder();
ObjDoubleConsumer<StringBuilder> describe = (sb, value) -> {
    if (Double.isNaN(value)) {
        sb.append("NaN;");
    } else if (Double.isInfinite(value)) {
        sb.append(value > 0 ? "正无穷;" : "负无穷;");
    } else {
        sb.append("有限值:").append(value).append(';');
    }
};
describe.accept(labels, Double.NaN);
describe.accept(labels, Double.POSITIVE_INFINITY);
describe.accept(labels, Double.NEGATIVE_INFINITY);
describe.accept(labels, 1.5);
System.out.println(labels);
// => NaN;正无穷;负无穷;有限值:1.5;
```
<!-- /doctest -->

`-0.0`、`NaN` 和无穷大不会被接口过滤，按普通的 `double` 规则传给实现。

**对象参数为 null**

<!-- doctest java/util/function/ObjDoubleConsumer/ObjDoubleConsumerBasics.java#accept-null-object -->
```java
ObjDoubleConsumer<StringBuilder> appends = (sb, value) -> sb.append(value);
try {
    appends.accept(null, 1.0);
} catch (NullPointerException e) {
    System.out.println("传入 null 对象时抛出: " + e.getClass().getSimpleName());
// => 传入 null 对象时抛出: NullPointerException
}
```
<!-- /doctest -->

**通过外部状态承接副作用**

<!-- doctest java/util/function/ObjDoubleConsumer/ObjDoubleConsumerBasics.java#accept-side-effect -->
```java
final double[] sum = {0.0};
ObjDoubleConsumer<double[]> addToSum = (acc, value) -> acc[0] += value;
double[] samples = {1.5, 2.5, -1.0};
for (double sample : samples) {
    addToSum.accept(sum, sample);
}
System.out.println("累加结果: " + sum[0]);
// => 累加结果: 3.0
```
<!-- /doctest -->

`ObjDoubleConsumer` 不返回结果，所谓“消费”的效果落在传入的对象或 lambda 捕获的外部状态上；每次 `accept` 都会执行一遍 lambda 体。

## 版本兼容性

{{Compat java.util.function.ObjDoubleConsumer#accept}}

## 参见

- [`ObjDoubleConsumer`](../index.md) —— 这个接口的全部成员
- [`BiConsumer`](../../BiConsumer/index.md) —— 泛型版本 `BiConsumer<T, U>` 的 `accept`
