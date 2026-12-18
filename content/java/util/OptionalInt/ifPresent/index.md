---
title: ifPresent()
compat: java.util.OptionalInt#ifPresent
---

# ifPresent()

```java
public void ifPresent(java.util.function.IntConsumer consumer)
```

## 描述

`OptionalInt` 的 **`ifPresent`** 在有值时把保存的值交给给定的 `IntConsumer` 执行；空实例什么都不做。它相当于一句 `if (isPresent()) consumer.accept(getAsInt());`。

## 参数

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>有值时执行的回调，接收实例保存的 <code>int</code> 值。空实例上不会调用它。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 有值且 `consumer` 为 `null` | `NullPointerException` |

`null` 检查发生在「有值」这个分支里：空实例上即使传入 `null` 也不会抛异常，因为没有回调可调用。

## 示例

**回调只在有值时执行，以及 null 参数的边界**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#if-present -->
```java
OptionalInt ifpPresent = OptionalInt.of(21);
final StringBuilder ifpSeen = new StringBuilder();
ifpPresent.ifPresent(v -> ifpSeen.append(v));
System.out.println("有值: 回调收到 " + ifpSeen);
// => 有值: 回调收到 21
OptionalInt ifpEmpty = OptionalInt.empty();
ifpEmpty.ifPresent(v -> ifpSeen.append("不该执行"));
System.out.println("空值: 回调后的内容仍是 " + ifpSeen);
// => 空值: 回调后的内容仍是 21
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

## 版本兼容性

{{Compat java.util.OptionalInt#ifPresent}}

## 参见

- {{Jref java.util.OptionalInt#isPresent}} —— 只想判断有没有值
- {{Jref java.util.OptionalInt#orElse}} —— 没有值时提供默认值
- {{Jref java.util.OptionalInt#orElseGet}} —— 没有值时按需计算一个值
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
