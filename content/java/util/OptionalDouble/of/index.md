---
title: of()
compat: java.util.OptionalDouble#of
---

# of()

```java
public static OptionalDouble of(double value)
```

## 描述

`OptionalDouble` 的 **`of`** 用给定的 `double` 值创建一个「有值」的实例。它不会返回空实例：`0.0`、`NaN`、负数都会被如实当作一个存在的值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要包装的 <code>double</code> 值，原样保存在返回的实例中，<code>0.0</code> 与 <code>NaN</code> 也不做特殊处理。</dd>
</dl>

## 返回值

返回一个 `OptionalDouble`，它的 `isPresent()` 一定为 `true`，`getAsDouble()` 返回传入的 `value`。实例是基于值的对象，不要依赖引用相等（`==`）来判断两次调用是否得到「同一个」对象。

## 示例

**包装普通值、0.0 与 NaN**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#of -->
```java
OptionalDouble ofValue = OptionalDouble.of(2.5);
System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsDouble());
// => isPresent: true，值: 2.5
OptionalDouble zero = OptionalDouble.of(0.0);
System.out.println("0.0 也是「有值」: " + zero.isPresent() + "，getAsDouble: " + zero.getAsDouble());
// => 0.0 也是「有值」: true，getAsDouble: 0.0
OptionalDouble nan = OptionalDouble.of(Double.NaN);
System.out.println("NaN 也是「有值」: " + nan.isPresent() + "，getAsDouble: " + nan.getAsDouble());
// => NaN 也是「有值」: true，getAsDouble: NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#of}}

## 参见

- {{Jref java.util.OptionalDouble#empty}} —— 创建一个空实例
- {{Jref java.util.OptionalDouble#getAsDouble}} —— 取出这里放入的值
- {{Jref java.util.OptionalDouble#isPresent}} —— 确认实例里有值
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
