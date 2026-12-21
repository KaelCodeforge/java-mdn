---
title: andThen()
compat: java.util.function.BiConsumer#andThen
---

# andThen()

```java
public BiConsumer<T, U> andThen(java.util.function.BiConsumer<? super T, ? super U> after)
```

## 描述

返回一个组合的 `BiConsumer`：先执行当前操作，再把同一对参数交给传入的 `after` 操作。对参数 `(value, other)` 调用组合对象的 `accept` 时，先执行 `this.accept(value, other)`，再执行 `after.accept(value, other)`，两次拿到的是同一对参数。求值时任一操作抛出的异常都会原样传给组合对象的调用方；如果当前操作抛了异常，`after` 不会被执行。

## 参数

<dl class="api-list">
<dt><code>after</code></dt>
<dd>在当前操作<b>之后</b>执行的操作。参数类型是 <code>BiConsumer&lt;? super T, ? super U&gt;</code>，因此能接受更宽泛参数类型的 <code>BiConsumer</code> 也可以传进来。调用 <code>andThen</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的** `BiConsumer<T, U>`，当前对象和 `after` 本身都不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `after` 为 `null` | `NullPointerException` |

## 示例

**执行顺序**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#andThen-basic -->
```java
StringBuilder order = new StringBuilder();
BiConsumer<String, Integer> first = (key, value) ->
        order.append("first(").append(key).append(",").append(value).append(") ");
BiConsumer<String, Integer> second = (key, value) ->
        order.append("second(").append(key).append(",").append(value).append(") ");
BiConsumer<String, Integer> composed = first.andThen(second);
composed.accept("a", 1);
System.out.println("andThen 执行顺序: " + order.toString().trim());
// => andThen 执行顺序: first(a,1) second(a,1)
first.accept("b", 2);
System.out.println("原 BiConsumer 仍是单独一个: " + order.toString().trim());
// => 原 BiConsumer 仍是单独一个: first(a,1) second(a,1) first(b,2)
```
<!-- /doctest -->

`composed.accept("a", 1)` 先记录 `first(a,1)` 再记录 `second(a,1)`；之后再调用原来的 `first`，它仍然只做自己的那一步。

**传入 null**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#andThen-null -->
```java
BiConsumer<String, Integer> simple = (key, value) -> { };
try {
    simple.andThen(null);
} catch (NullPointerException e) {
    System.out.println("andThen(null) 抛出: " + e.getClass().getSimpleName());
// => andThen(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传播**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#andThen-exception -->
```java
BiConsumer<String, Integer> boom = (key, value) -> {
    throw new IllegalStateException("第一步出错");
};
List<String> afterCalls = new ArrayList<String>();
BiConsumer<String, Integer> countingAfter = (key, value) -> afterCalls.add(key);
BiConsumer<String, Integer> boomThenAfter = boom.andThen(countingAfter);
try {
    boomThenAfter.accept("x", 1);
} catch (IllegalStateException e) {
    System.out.println("第一步抛异常: " + e.getMessage() + "，after 调用次数: " + afterCalls.size());
// => 第一步抛异常: 第一步出错，after 调用次数: 0
}
BiConsumer<String, Integer> noop = (key, value) -> { };
BiConsumer<String, Integer> afterBoom = noop.andThen((key, value) -> {
    throw new IllegalArgumentException("第二步出错");
});
try {
    afterBoom.accept("y", 2);
} catch (IllegalArgumentException e) {
    System.out.println("after 抛出的异常原样传出: " + e.getMessage());
// => after 抛出的异常原样传出: 第二步出错
}
```
<!-- /doctest -->

第一步抛出异常时第二步一次都没被调用；第二步抛出的异常则原样传给调用方。

## 版本兼容性

{{Compat java.util.function.BiConsumer#andThen}}

## 参见

- {{Jref java.util.function.BiConsumer#accept}} —— 接口的函数式方法
- {{Jref java.util.function.Consumer#andThen}} —— 单参数版本的同名组合方法
- [`BiConsumer`](../index.md) —— 这个接口的全部成员
