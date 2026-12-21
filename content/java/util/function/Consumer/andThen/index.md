---
title: andThen()
compat: java.util.function.Consumer#andThen
---

# andThen()

```java
public Consumer<T> andThen(java.util.function.Consumer<? super T> consumer)
```

## 描述

返回一个组合的 `Consumer`：先执行当前操作，再把同一个参数交给传入的 `Consumer` 执行。对参数 `value` 调用组合对象的 `accept` 时，先执行 `this.accept(value)`，再执行 `consumer.accept(value)`，两次拿到的是同一个参数。

求值时任一操作抛出的异常都会原样传给组合对象的调用方；如果当前操作抛了异常，传入的 `consumer` 不会被执行。可以连续调用 `andThen` 把多个操作串成一条链，例如 `first.andThen(second).andThen(third)`，执行顺序与书写顺序一致。

## 参数

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>在当前操作<b>之后</b>执行的操作（javadoc 中写作 <code>after</code>）。参数类型是 <code>Consumer&lt;? super T&gt;</code>，因此能接受更宽泛参数类型的 <code>Consumer</code> 也可以传进来。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `Consumer<T>`，当前对象和传入的 `consumer` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的 `consumer` 为 `null` | `NullPointerException` |

## 示例

**执行顺序与链式串联**

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#andThen-basic -->
```java
StringBuilder order = new StringBuilder();
Consumer<String> first = value -> order.append("first(").append(value).append(") ");
Consumer<String> second = value -> order.append("second(").append(value).append(") ");
Consumer<String> third = value -> order.append("third(").append(value).append(") ");
Consumer<String> chain = first.andThen(second).andThen(third);
chain.accept("v");
System.out.println("andThen 执行顺序: " + order.toString().trim());
// => andThen 执行顺序: first(v) second(v) third(v)
first.accept("w");
System.out.println("原 Consumer 仍是单独一个: " + order.toString().trim());
// => 原 Consumer 仍是单独一个: first(v) second(v) third(v) first(w)
```
<!-- /doctest -->

`chain.accept("v")` 依次记录 `first(v)`、`second(v)`、`third(v)`；之后再调用原来的 `first`，它仍然只做自己的那一步。

**传入 null**

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#andThen-null -->
```java
Consumer<String> simple = value -> { };
try {
    simple.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传播**

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#andThen-exception -->
```java
Consumer<String> boom = value -> {
    throw new IllegalStateException("第一步出错");
};
List<String> afterCalls = new ArrayList<String>();
Consumer<String> countingAfter = value -> afterCalls.add(value);
Consumer<String> boomThenAfter = boom.andThen(countingAfter);
try {
    boomThenAfter.accept("x");
} catch (IllegalStateException e) {
    System.out.println("第一步抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls.size());
// => 第一步抛异常: 第一步出错，after 调用次数: 0
}
Consumer<String> noop = value -> { };
Consumer<String> afterBoom = noop.andThen(value -> {
    throw new IllegalArgumentException("第二步出错");
});
try {
    afterBoom.accept("y");
} catch (IllegalArgumentException e) {
    System.out.println("传入的 Consumer 抛出的异常原样传出: " + e.getMessage());
// => 传入的 Consumer 抛出的异常原样传出: 第二步出错
}
```
<!-- /doctest -->

第一步抛出异常时第二步一次都没被调用；第二步抛出的异常则原样传给调用方。

## 版本兼容性

{{Compat java.util.function.Consumer#andThen}}

## 参见

- {{Jref java.util.function.Consumer#accept}} —— 接口的函数式方法
- {{Jref java.util.function.BiConsumer#andThen}} —— 双参数版本的同名组合方法
- [`Consumer`](../index.md) —— 这个接口的全部成员
