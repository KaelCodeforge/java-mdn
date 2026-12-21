---
title: orElseGet()
compat: java.util.OptionalDouble#orElseGet
---

# orElseGet()

```java
public double orElseGet(java.util.function.DoubleSupplier other)
```

## 描述

`OptionalDouble` 的 **`orElseGet`** 在有值时返回保存的值，空实例则调用 `other.getAsDouble()` 并把那次调用的结果返回。与 `orElse` 的区别是：默认值由 supplier 延迟计算，有值时它根本不会被调用。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>空实例时用来计算默认值的 <code>DoubleSupplier</code>。只有实例为空时才会调用，有值时不会触发。</dd>
</dl>

## 返回值

有值时返回实例保存的 `double` 值，不调用 `other`；空实例返回 `other.getAsDouble()` 的结果。空实例且 `other` 为 `null` 时抛出 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 空实例且 `other` 为 `null` | `NullPointerException` |

有值时不会访问 `other`，因此有值实例上传入 `null` 不会抛异常。

## 示例

**supplier 只在空实例上被调用，以及 null 参数的边界**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#or-else-get -->
```java
final int[] ogCalls = {0};
DoubleSupplier supplier = () -> {
    ogCalls[0]++;
    return -1.0;
};
OptionalDouble ogPresent = OptionalDouble.of(5.0);
OptionalDouble ogAbsent = OptionalDouble.empty();
double ogGotPresent = ogPresent.orElseGet(supplier);
System.out.println("有值: 结果 " + ogGotPresent + "，supplier 调用 " + ogCalls[0] + " 次");
// => 有值: 结果 5.0，supplier 调用 0 次
double ogGotAbsent = ogAbsent.orElseGet(supplier);
System.out.println("空值: 结果 " + ogGotAbsent + "，supplier 调用 " + ogCalls[0] + " 次");
// => 空值: 结果 -1.0，supplier 调用 1 次
String ogGotNull;
try {
    ogGotNull = "结果 " + ogAbsent.orElseGet(null);
} catch (NullPointerException e) {
    ogGotNull = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
}
System.out.println(ogGotNull);
// => 空值传 null supplier 抛 NullPointerException
OptionalDouble ogPresentNull = OptionalDouble.of(8.0);
String ogWithNull = "没有抛异常";
try {
    ogWithNull = "结果 " + ogPresentNull.orElseGet(null);
} catch (NullPointerException e) {
    ogWithNull = "抛 " + e.getClass().getSimpleName();
}
System.out.println("有值传 null supplier: " + ogWithNull);
// => 有值传 null supplier: 结果 8.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#orElseGet}}

## 参见

- {{Jref java.util.OptionalDouble#orElse}} —— 默认值已经现成、无需延迟时用它
- {{Jref java.util.OptionalDouble#orElseThrow}} —— 空值时抛异常
- {{Jref java.util.OptionalDouble#ifPresent}} —— 有值时执行回调
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
