---
title: orElseThrow()
compat: java.lang.ScopedValue#orElseThrow
---

# orElseThrow()

```java
public T orElseThrow(java.util.function.Supplier<? extends X> exceptionSupplier)
```

## 描述

当前线程已绑定该作用域值时返回绑定的值，否则抛出由异常供给函数生成的异常。

## 参数

<dl class="api-list">
<dt><code>exceptionSupplier</code></dt>
<dd>生成要抛出的异常的供给函数；只在未绑定时才被调用。</dd>
</dl>

## 返回值

返回类型为 `T`。当前线程已绑定该作用域值时返回绑定的值（绑定的值可以是 `null`，此时直接返回 `null`，不会调用供给函数）；未绑定时调用 `exceptionSupplier.get()` 并抛出其返回的异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程未绑定该作用域值 | `X`（由 `exceptionSupplier` 生成的异常） |

另外，未绑定且 `exceptionSupplier` 为 `null` 时会抛出 `NullPointerException`；已绑定时不会访问该参数。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#orElseThrow -->
```java
ScopedValue.where(NAME, "duke").run(() -> System.out.println("已绑定 -> " + NAME.orElseThrow(() -> new IllegalStateException("missing"))));
// => 已绑定 -> duke
try {
    NAME.orElseThrow(() -> new IllegalStateException("missing"));
} catch (IllegalStateException ex) {
    System.out.println("未绑定 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 未绑定 -> IllegalStateException: missing
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#orElseThrow}}

## 参见

- {{Jref java.lang.ScopedValue#orElse}} —— 未绑定时返回默认值
- {{Jref java.lang.ScopedValue#get}} —— 未绑定时直接抛 `NoSuchElementException`
- {{Jref java.lang.ScopedValue#isBound}} —— 判断是否绑定
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
