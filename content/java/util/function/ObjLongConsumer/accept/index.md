---
title: accept()
compat: java.util.function.ObjLongConsumer#accept
---

# accept()

```java
public abstract void accept(T value, long other)
```

## 描述

对给定的对象和 `long` 参数执行本消费操作，不返回结果。

`accept` 是 `ObjLongConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `(sb, value) -> sb.append(value)` 就是在实现这个方法。调用方通过它触发副作用（修改对象、打印、累加、记录等），结果体现在外部状态或对象状态上而不是返回值里。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要操作的对象，类型是类型参数 <code>T</code>。接口不检查它是否为 <code>null</code>，实现里直接调用其方法时可能抛 <code>NullPointerException</code>。</dd>
<dt><code>other</code></dt>
<dd>要配合对象消费的 <code>long</code> 值。可能是任意 64 位整数（含 <code>Long.MIN_VALUE</code> 与 <code>Long.MAX_VALUE</code>），接口本身不限制范围，是否特殊处理由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 异常

接口声明本身不抛受检异常；实现里抛出的异常（包括传入 `null` 对象时实现触发的 `NullPointerException`）会原样传给 `accept` 的调用方。

## 示例

**基本消费**

<!-- doctest java/util/function/ObjLongConsumer/ObjLongConsumerBasics.java#accept-basic -->
```java
StringBuilder bytes = new StringBuilder();
ObjLongConsumer<StringBuilder> describeSize = (sb, size) -> sb.append(size).append("B=")
        .append(size / 1024).append("KB ");
describeSize.accept(bytes, 2048L);
describeSize.accept(bytes, 1536L);
System.out.println("换算: " + bytes.toString().trim());
// => 换算: 2048B=2KB 1536B=1KB
```
<!-- /doctest -->

**long 边界值原样传入**

<!-- doctest java/util/function/ObjLongConsumer/ObjLongConsumerBasics.java#accept-boundary -->
```java
StringBuilder labels = new StringBuilder();
ObjLongConsumer<StringBuilder> describe = (sb, value) -> {
    if (value == Long.MAX_VALUE) {
        sb.append("最大值:").append(value).append(';');
    } else if (value == Long.MIN_VALUE) {
        sb.append("最小值:").append(value).append(';');
    } else {
        sb.append("普通值:").append(value).append(';');
    }
};
describe.accept(labels, Long.MAX_VALUE);
describe.accept(labels, Long.MIN_VALUE);
describe.accept(labels, 0L);
System.out.println(labels);
// => 最大值:9223372036854775807;最小值:-9223372036854775808;普通值:0;
```
<!-- /doctest -->

接口不限制取值范围，`Long.MIN_VALUE` 和 `Long.MAX_VALUE` 都会原样传给实现；涉及运算时由实现自己注意溢出。

**对象参数为 null**

<!-- doctest java/util/function/ObjLongConsumer/ObjLongConsumerBasics.java#accept-null-object -->
```java
ObjLongConsumer<StringBuilder> appends = (sb, value) -> sb.append(value);
try {
    appends.accept(null, 1L);
} catch (NullPointerException e) {
    System.out.println("传入 null 对象时抛出: " + e.getClass().getSimpleName());
// => 传入 null 对象时抛出: NullPointerException
}
```
<!-- /doctest -->

**通过外部状态承接副作用**

<!-- doctest java/util/function/ObjLongConsumer/ObjLongConsumerBasics.java#accept-side-effect -->
```java
final long[] sum = {0L};
ObjLongConsumer<long[]> addToSum = (acc, value) -> acc[0] += value;
long[] samples = {3000000000L, 4000000000L, -1000000000L};
for (long sample : samples) {
    addToSum.accept(sum, sample);
}
System.out.println("累加结果: " + sum[0]);
// => 累加结果: 6000000000
```
<!-- /doctest -->

`ObjLongConsumer` 不返回结果，所谓“消费”的效果落在传入的对象或 lambda 捕获的外部状态上；每次 `accept` 都会执行一遍 lambda 体。

## 版本兼容性

{{Compat java.util.function.ObjLongConsumer#accept}}

## 参见

- [`ObjLongConsumer`](../index.md) —— 这个接口的全部成员
- [`BiConsumer`](../../BiConsumer/index.md) —— 泛型版本 `BiConsumer<T, U>` 的 `accept`
