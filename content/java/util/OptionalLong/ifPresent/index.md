---
title: ifPresent()
compat: java.util.OptionalLong#ifPresent
---

# ifPresent()

```java
public void ifPresent(java.util.function.LongConsumer consumer)
```

## 描述

`OptionalLong` 的 **`ifPresent`** 在实例含值时把该值交给给定的 `LongConsumer` 处理；实例为空时什么也不做。

它适合「有值就消费掉，没有就算了」的场景，调用方不需要先写 `if (optional.isPresent())`。

## 参数

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>有值时执行的回调，接收保存的 <code>long</code> 值。只在实例有值时才会被调用；空实例上即使传入 <code>null</code> 也不会抛异常，因为根本不会调用它。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实例有值且 `consumer` 为 `null` | `NullPointerException` |
| 实例为空且 `consumer` 为 `null` | 不抛异常（回调不会被调用） |

## 示例

**有值执行回调、空值不执行，以及 null 回调的边界**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#if-present -->
```java
OptionalLong ifpPresent = OptionalLong.of(2L);
final StringBuilder ifpSeen = new StringBuilder();
ifpPresent.ifPresent(v -> ifpSeen.append(v));
System.out.println("有值: 回调收到 " + ifpSeen);
// => 有值: 回调收到 2
OptionalLong ifpEmpty = OptionalLong.empty();
ifpEmpty.ifPresent(v -> ifpSeen.append("不该执行"));
System.out.println("空值: 回调后的内容仍是 " + ifpSeen);
// => 空值: 回调后的内容仍是 2
String ifpNullGot = "没有抛异常";
try {
    ifpPresent.ifPresent(null);
} catch (NullPointerException e) {
    ifpNullGot = "抛 " + e.getClass().getSimpleName();
}
System.out.println("有值时传 null consumer: " + ifpNullGot);
// => 有值时传 null consumer: 抛 NullPointerException
String ifpEmptyNull = "没有抛异常";
try {
    ifpEmpty.ifPresent(null);
} catch (NullPointerException e) {
    ifpEmptyNull = "抛 " + e.getClass().getSimpleName();
}
System.out.println("空值时传 null consumer: " + ifpEmptyNull);
// => 空值时传 null consumer: 没有抛异常
```
<!-- /doctest -->

注意 `null` 的判定只发生在有值的时候：空实例上的 `ifPresent(null)` 不会抛异常。

## 版本兼容性

{{Compat java.util.OptionalLong#ifPresent}}

## 参见

- {{Jref java.util.OptionalLong#isPresent}} —— 只想判断有没有值
- {{Jref java.util.OptionalLong#orElseGet}} —— 没有值时反过来计算一个默认值
- {{Jref java.util.OptionalLong#getAsLong}} —— 有值时直接取值
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
