---
title: orElseGet()
compat: java.util.Optional#orElseGet
---

# orElseGet()

```java
public T orElseGet(java.util.function.Supplier<? extends T> other)
```

## 描述

`Optional` 的 **`orElseGet`** 在有值时返回其中的值，没有值时调用给定的 `Supplier` 并返回其结果。

与 `orElse` 的区别是 `other` 是延迟求值的：只有 `Optional` 为空时才调用 `other.get()`；有值时 `Supplier` 根本不会被调用（因此此时即使传 `null` 也不会抛异常）。`other` 的返回结果可以就是 `null`。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>没有值时用来生成默认值的供给函数，仅在值不存在时调用；没有值且它为 <code>null</code> 时抛异常。</dd>
</dl>

## 返回值

有值时返回包含的值；没有值时返回 `other.get()` 的结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 没有值且 `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#orElseGet-basic -->
```java
int[] orElseGetCalls = {0};
String orElseGetPresent = Optional.of("有值").orElseGet(() -> {
    orElseGetCalls[0]++;
    return "兜底";
});
System.out.println("有值时 = " + orElseGetPresent + ", supplier 调用次数 = " + orElseGetCalls[0]);
// => 有值时 = 有值, supplier 调用次数 = 0
String missingValue = Optional.<String>empty().orElseGet(() -> {
    orElseGetCalls[0]++;
    return "兜底";
});
System.out.println("空值时 = " + missingValue + ", supplier 调用次数 = " + orElseGetCalls[0]);
// => 空值时 = 兜底, supplier 调用次数 = 1
try {
    Optional.<String>empty().orElseGet(null);
} catch (NullPointerException e) {
    System.out.println("空值且 supplier 为 null 抛 " + e.getClass().getSimpleName());
// => 空值且 supplier 为 null 抛 NullPointerException
}
Optional<String> presentWithNullSupplier = Optional.of("有值");
System.out.println("有值时 supplier 为 null 不抛 = " + presentWithNullSupplier.orElseGet(null));
// => 有值时 supplier 为 null 不抛 = 有值
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#orElseGet}}

## 参见

- {{Jref java.util.Optional#orElse}} —— 直接给默认值（参数总会求值）
- {{Jref java.util.Optional#orElseThrow}} —— 空时抛异常
- [`Optional`](../index.md) —— 这个类型的全部成员
