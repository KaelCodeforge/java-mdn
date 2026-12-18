---
title: andThen()
compat: java.util.function.LongConsumer#andThen
---

# andThen()

```java
public LongConsumer andThen(java.util.function.LongConsumer value)
```

## 描述

返回一个组合的 `LongConsumer`：先执行本实例的消费操作，再把同一个 `long` 值交给传入的下一个消费者。

两个操作**按顺序**执行，传入的值对两者完全相同。组合是惰性的，`andThen` 只构造新实例，调用新实例的 `accept` 时才会真正执行；原实例保持不变。这是 `LongConsumer` 里唯一的 `default` 方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>在本消费操作之后执行的另一个消费者，不能为 <code>null</code>。JDK 源码里这个参数名是 <code>after</code>。</dd>
</dl>

## 返回值

返回一个新的 `LongConsumer`（不修改原实例）。对它调用 `accept(t)` 等价于依次调用 `this.accept(t)` 和 `value.accept(t)`。传入 `null` 时在 `andThen` 调用处就抛出异常，不会有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value`（即源码里的 `after`）为 `null` | `NullPointerException`，在调用 `andThen` 时立刻抛出，而不是等到执行组合消费者时 |
| 任一操作执行时抛出异常 | 异常原样传给组合操作的调用方；如果本操作抛了异常，后面的操作不会被执行 |

## 示例

**执行顺序与传值**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#andThen-order -->
```java
StringBuilder log = new StringBuilder();
LongConsumer first = value -> log.append("first(").append(value).append(") ");
LongConsumer second = value -> log.append("second(").append(value).append(") ");
LongConsumer both = first.andThen(second);
both.accept(9_000_000_000L);
System.out.println("执行顺序: " + log.toString().trim());
// => 执行顺序: first(9000000000) second(9000000000)
```
<!-- /doctest -->

两个消费者拿到的是同一个值，先本实例后传入的实例。

**传入 null**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#andThen-null -->
```java
LongConsumer self = value -> { };
try {
    self.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传播**

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#andThen-exception -->
```java
final int[] afterCalls = {0};
LongConsumer failing = value -> {
    throw new IllegalArgumentException("第一个消费者失败了");
};
LongConsumer after = value -> afterCalls[0]++;
LongConsumer composed = failing.andThen(after);
try {
    composed.accept(1L);
} catch (IllegalArgumentException e) {
    System.out.println("异常原样传出: " + e.getClass().getSimpleName() + " " + e.getMessage());
// => 异常原样传出: IllegalArgumentException 第一个消费者失败了
}
System.out.println("第一个抛异常后，第二个被调用次数: " + afterCalls[0]);
// => 第一个抛异常后，第二个被调用次数: 0
```
<!-- /doctest -->

前一个消费者抛异常后，后一个不会被调用，异常原样向外传播。

## 版本兼容性

{{Compat java.util.function.LongConsumer#andThen}}

## 参见

- {{Jref java.util.function.LongConsumer#accept}} —— 本接口的函数式方法
- [`LongConsumer`](../index.md) —— 这个接口的全部成员
