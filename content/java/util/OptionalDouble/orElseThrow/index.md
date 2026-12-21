---
title: orElseThrow()
compat: java.util.OptionalDouble#orElseThrow
---

# orElseThrow()

```java
public double orElseThrow(java.util.function.Supplier<X> exceptionSupplier)
```

## 描述

`OptionalDouble` 的 **`orElseThrow`** 在有值时返回保存的值，空实例则抛出由 `exceptionSupplier` 创建的异常。异常的类型由调用方决定，而不是像 `getAsDouble()` 那样固定抛 `NoSuchElementException`。

类型参数 `X` 指定要抛出的异常类型，它是 `Throwable` 的任意子类（受检、非受检都可以），签名里的 `throws X` 会把该异常透传给调用方。

## 参数

<dl class="api-list">
<dt><code>exceptionSupplier</code></dt>
<dd>只在空实例上才会调用的异常工厂，返回要抛出的异常。不需要构造参数时可以直接传异常构造器的方法引用，例如 <code>IllegalStateException::new</code>。</dd>
</dl>

## 返回值

有值时返回实例保存的 `double` 值。空实例不返回，而是抛出 `exceptionSupplier` 提供的异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 空实例 | `X`（由 `exceptionSupplier` 创建并抛出） |
| 空实例且 `exceptionSupplier` 为 `null` | `NullPointerException` |

有值时根本不会调用 `exceptionSupplier`，所以有值实例上传入 `null` 不会抛异常。

## 示例

**传构造器引用、延迟创建异常，以及 null 参数的边界**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#or-else-throw -->
```java
OptionalDouble otPresent = OptionalDouble.of(9.0);
System.out.println("有值: " + otPresent.orElseThrow(IllegalStateException::new));
// => 有值: 9.0
OptionalDouble otAbsent = OptionalDouble.empty();
String otMsg;
try {
    otAbsent.orElseThrow(() -> new IllegalStateException("缺少温度值"));
    otMsg = "没有抛异常";
} catch (IllegalStateException e) {
    otMsg = "空值抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
}
System.out.println(otMsg);
// => 空值抛 IllegalStateException，消息: 缺少温度值
String otNullMsg;
try {
    otAbsent.orElseThrow(null);
    otNullMsg = "没有抛异常";
} catch (NullPointerException e) {
    otNullMsg = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
}
System.out.println(otNullMsg);
// => 空值传 null supplier 抛 NullPointerException
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#orElseThrow}}

## 参见

- {{Jref java.util.OptionalDouble#getAsDouble}} —— 空值时固定抛 `NoSuchElementException`
- {{Jref java.util.OptionalDouble#orElse}} —— 想要默认值而不是异常
- {{Jref java.util.OptionalDouble#orElseGet}} —— 默认值延迟计算
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
