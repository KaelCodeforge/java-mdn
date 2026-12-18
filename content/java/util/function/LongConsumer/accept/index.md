---
title: accept()
compat: java.util.function.LongConsumer#accept
---

# accept()

```java
public abstract void accept(long value)
```

## 描述

对给定的 `long` 执行本消费操作，不返回结果。

`accept` 是 `LongConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> System.out.println(value)` 就是在实现这个方法。调用方通过它触发副作用（打印、累加、记录等），结果体现在外部状态上而不是返回值里。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要消费的 <code>long</code> 值。可能是任意 64 位整数（含 <code>Long.MIN_VALUE</code> 与 <code>Long.MAX_VALUE</code>），接口本身不限制范围，是否特殊处理由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 异常

接口声明本身不抛受检异常；实现里抛出的异常会原样传给 `accept` 的调用方。

## 示例

**基本消费**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#accept-basic -->
```java
StringBuilder labels = new StringBuilder();
LongConsumer printFlexible = value -> {
    if (value <= 255L) {
        labels.append(value).append(" 能放进一个无符号字节;");
    } else {
        labels.append(value).append(" 超过一个无符号字节;");
    }
};
printFlexible.accept(200L);
printFlexible.accept(300L);
System.out.println(labels);
// => 200 能放进一个无符号字节;300 超过一个无符号字节;
```
<!-- /doctest -->

**整数边界值原样传入**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#accept-boundary -->
```java
StringBuilder boundaryLabels = new StringBuilder();
LongConsumer describe = value -> {
    if (value == Long.MAX_VALUE) {
        boundaryLabels.append("最大值:").append(value).append(';');
    } else if (value == Long.MIN_VALUE) {
        boundaryLabels.append("最小值:").append(value).append(';');
    } else {
        boundaryLabels.append("普通值:").append(value).append(';');
    }
};
describe.accept(Long.MAX_VALUE);
describe.accept(Long.MIN_VALUE);
describe.accept(0L);
System.out.println(boundaryLabels);
// => 最大值:9223372036854775807;最小值:-9223372036854775808;普通值:0;
```
<!-- /doctest -->

接口不限制取值范围，`Long.MIN_VALUE` 和 `Long.MAX_VALUE` 都会原样传给实现；涉及运算时由实现自己注意溢出。

**通过外部状态承接副作用**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#accept-side-effect -->
```java
final long[] sum = {0L};
LongConsumer addToSum = value -> sum[0] += value;
long[] samples = {1_000_000_000L, 2_000_000_000L, 3_000_000_000L};
for (long sample : samples) {
    addToSum.accept(sample);
}
System.out.println("累加结果: " + sum[0]);
// => 累加结果: 6000000000
```
<!-- /doctest -->

`LongConsumer` 不返回结果，所谓“消费”的效果落在它捕获的外部状态上，例如上例的数组元素；每次 `accept` 都会执行一遍 lambda 体。

## 版本兼容性

{{Compat java.util.function.LongConsumer#accept}}

## 参见

- {{Jref java.util.function.LongConsumer#andThen}} —— 在本操作之后再接一个消费者
- [`LongConsumer`](../index.md) —— 这个接口的全部成员
