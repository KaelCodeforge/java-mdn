---
title: accept()
compat: java.util.function.IntConsumer#accept
---

# accept()

```java
public abstract void accept(int value)
```

## 描述

对给定的 `int` 执行本消费操作，不返回结果。

`accept` 是 `IntConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> System.out.println(value)` 就是在实现这个方法。调用方通过它触发副作用（打印、累加、记录等），结果体现在外部状态上而不是返回值里。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要消费的 <code>int</code> 值。可能是任意 32 位整数（含 <code>Integer.MIN_VALUE</code> 与 <code>Integer.MAX_VALUE</code>），接口本身不限制范围，是否特殊处理由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 异常

接口声明本身不抛受检异常；实现里抛出的异常会原样传给 `accept` 的调用方。

## 示例

**基本消费**

<!-- doctest java/util/function/IntConsumer/IntConsumerBasics.java#accept-basic -->
```java
StringBuilder result = new StringBuilder();
IntConsumer printSquare = value -> result.append(value).append("的平方=").append((long) value * value).append(' ');
printSquare.accept(5);
printSquare.accept(-3);
System.out.println(result.toString().trim());
// => 5的平方=25 -3的平方=9
```
<!-- /doctest -->

**整数边界值原样传入**

<!-- doctest java/util/function/IntConsumer/IntConsumerBasics.java#accept-boundary -->
```java
StringBuilder labels = new StringBuilder();
IntConsumer describe = value -> {
    if (value == Integer.MAX_VALUE) {
        labels.append("最大值:").append(value).append(';');
    } else if (value == Integer.MIN_VALUE) {
        labels.append("最小值:").append(value).append(';');
    } else {
        labels.append("普通值:").append(value).append(';');
    }
};
describe.accept(Integer.MAX_VALUE);
describe.accept(Integer.MIN_VALUE);
describe.accept(0);
System.out.println(labels);
// => 最大值:2147483647;最小值:-2147483648;普通值:0;
```
<!-- /doctest -->

接口不限制取值范围，`Integer.MIN_VALUE` 和 `Integer.MAX_VALUE` 都会原样传给实现；涉及运算时由实现自己注意溢出。

**通过外部状态承接副作用**

<!-- doctest java/util/function/IntConsumer/IntConsumerBasics.java#accept-side-effect -->
```java
final int[] sum = {0};
IntConsumer addToSum = value -> sum[0] += value;
int[] samples = {1, 2, 3, 4};
for (int sample : samples) {
    addToSum.accept(sample);
}
System.out.println("累加结果: " + sum[0]);
// => 累加结果: 10
```
<!-- /doctest -->

`IntConsumer` 不返回结果，所谓“消费”的效果落在它捕获的外部状态上，例如上例的数组元素；每次 `accept` 都会执行一遍 lambda 体。

## 版本兼容性

{{Compat java.util.function.IntConsumer#accept}}

## 参见

- {{Jref java.util.function.IntConsumer#andThen}} —— 在本操作之后再接一个消费者
- [`IntConsumer`](../index.md) —— 这个接口的全部成员
