---
title: orElseThrow()
compat: java.util.Optional#orElseThrow
---

# orElseThrow()

```java
public T orElseThrow(java.util.function.Supplier<? extends X> exceptionSupplier)
```

## 描述

`Optional` 的 **`orElseThrow`** 在有值时返回其中的值，没有值时抛出由给定 `Supplier` 生成的异常。

异常类型由泛型参数 `X` 决定，可以是任意 `Throwable` 子类。`Supplier` 只在没有值时调用，所以有值时传 `null` 也不会出异常；没有值且 `exceptionSupplier` 为 `null` 时会抛 `NullPointerException`。`@apiNote` 提到：可以直接把无参异常构造器的方法引用当作 `Supplier` 传入，例如 `IllegalStateException::new`。

## 参数

<dl class="api-list">
<dt><code>exceptionSupplier</code></dt>
<dd>生成要抛出的异常的供给函数，仅在值不存在时调用；没有值时不能为 <code>null</code>。泛型参数 <code>X</code> 是要抛出的异常类型。</dd>
</dl>

## 返回值

有值时返回包含的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 没有值 | `X`，即 `exceptionSupplier.get()` 返回的异常 |
| 没有值且 `exceptionSupplier` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#orElseThrow-basic -->
```java
int[] orElseThrowCalls = {0};
String orElseThrowPresent = Optional.of("有值").orElseThrow(() -> {
    orElseThrowCalls[0]++;
    return new IllegalStateException("不该调用");
});
System.out.println("有值时 = " + orElseThrowPresent + ", supplier 调用次数 = " + orElseThrowCalls[0]);
// => 有值时 = 有值, supplier 调用次数 = 0
try {
    Optional.<String>empty().orElseThrow(() -> new IllegalStateException("缺少必要的值"));
} catch (IllegalStateException e) {
    System.out.println("空值抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 空值抛 IllegalStateException: 缺少必要的值
}
try {
    Optional.<String>empty().orElseThrow(IllegalArgumentException::new);
} catch (IllegalArgumentException e) {
    System.out.println("可自定义异常类型: " + e.getClass().getSimpleName());
// => 可自定义异常类型: IllegalArgumentException
}
try {
    Optional.<String>empty().orElseThrow((Supplier<IllegalStateException>) null);
} catch (NullPointerException e) {
    System.out.println("空值且 supplier 为 null 抛 " + e.getClass().getSimpleName());
// => 空值且 supplier 为 null 抛 NullPointerException
}
System.out.println("有值时 supplier 为 null 不抛 = " + Optional.of("有值").orElseThrow((Supplier<IllegalStateException>) null));
// => 有值时 supplier 为 null 不抛 = 有值
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#orElseThrow}}

## 参见

- {{Jref java.util.Optional#orElse}} —— 空时返回默认值
- {{Jref java.util.Optional#orElseGet}} —— 空时用 `Supplier` 生成值
- {{Jref java.util.Optional#get}} —— 空时抛 `NoSuchElementException`
- [`Optional`](../index.md) —— 这个类型的全部成员
