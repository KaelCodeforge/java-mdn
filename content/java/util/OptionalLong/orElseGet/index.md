---
title: orElseGet()
compat: java.util.OptionalLong#orElseGet
---

# orElseGet()

```java
public long orElseGet(java.util.function.LongSupplier other)
```

## 描述

`OptionalLong` 的 **`orElseGet`** 在有值时返回保存的值，否则调用给定的 `LongSupplier` 并把它的返回值作为结果。

与 {{Jref java.util.OptionalLong#orElse}} 的区别在于：默认结果是**延迟计算**的，只有实例为空时才会调用 `other.getAsLong()`。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>空实例上才会调用的默认值工厂。有值时完全不会被调用，因此有值实例上即使传入 <code>null</code> 也不会抛异常。</dd>
</dl>

## 返回值

有值时返回实例保存的 `long` 值；空实例返回 `other.getAsLong()` 的结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实例为空且 `other` 为 `null` | `NullPointerException` |
| 实例有值且 `other` 为 `null` | 不抛异常（工厂不会被调用） |

## 示例

**有值时工厂不调用，空值时调用一次，以及 null 工厂的边界**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#or-else-get -->
```java
final int[] ogCalls = {0};
LongSupplier supplier = () -> {
    ogCalls[0]++;
    return -1L;
};
OptionalLong ogPresent = OptionalLong.of(5L);
OptionalLong ogAbsent = OptionalLong.empty();
long ogGotPresent = ogPresent.orElseGet(supplier);
System.out.println("有值: 结果 " + ogGotPresent + "，supplier 调用 " + ogCalls[0] + " 次");
// => 有值: 结果 5，supplier 调用 0 次
long ogGotAbsent = ogAbsent.orElseGet(supplier);
System.out.println("空值: 结果 " + ogGotAbsent + "，supplier 调用 " + ogCalls[0] + " 次");
// => 空值: 结果 -1，supplier 调用 1 次
String ogGotNull;
try {
    ogGotNull = "结果 " + ogAbsent.orElseGet(null);
} catch (NullPointerException e) {
    ogGotNull = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
}
System.out.println(ogGotNull);
// => 空值传 null supplier 抛 NullPointerException
OptionalLong ogPresentNull = OptionalLong.of(8L);
String ogWithNull = "没有抛异常";
try {
    ogWithNull = "结果 " + ogPresentNull.orElseGet(null);
} catch (NullPointerException e) {
    ogWithNull = "抛 " + e.getClass().getSimpleName();
}
System.out.println("有值传 null supplier: " + ogWithNull);
// => 有值传 null supplier: 结果 8
```
<!-- /doctest -->

从输出可以看到有值实例上 supplier 调用次数为 0，空实例上才增加到 1。

## 版本兼容性

{{Compat java.util.OptionalLong#orElseGet}}

## 参见

- {{Jref java.util.OptionalLong#orElse}} —— 直接给一个现成的默认值
- {{Jref java.util.OptionalLong#orElseThrow}} —— 没有值时抛异常
- {{Jref java.util.OptionalLong#isPresent}} —— 判断有没有值
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
