---
title: of()
compat: java.util.OptionalInt#of
---

# of()

```java
public static OptionalInt of(int value)
```

## 描述

`OptionalInt` 的 **`of`** 用给定的 `int` 值创建一个「有值」的实例。它不会返回空实例：`0`、负数都会被如实当作一个存在的值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要包装的 <code>int</code> 值，原样保存在返回的实例中，<code>0</code> 也不做特殊处理。</dd>
</dl>

## 返回值

返回一个 `OptionalInt`，它的 `isPresent()` 一定为 `true`，`getAsInt()` 返回传入的 `value`。实例是基于值的对象，不要依赖引用相等（`==`）来判断两次调用是否得到「同一个」对象。

## 示例

**包装普通值，以及 0 也是「有值」**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#of -->
```java
OptionalInt ofValue = OptionalInt.of(42);
System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsInt());
// => isPresent: true，值: 42
OptionalInt zero = OptionalInt.of(0);
System.out.println("0 也是「有值」: " + zero.isPresent() + "，getAsInt: " + zero.getAsInt());
// => 0 也是「有值」: true，getAsInt: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#of}}

## 参见

- {{Jref java.util.OptionalInt#empty}} —— 创建一个空实例
- {{Jref java.util.OptionalInt#getAsInt}} —— 取出这里放入的值
- {{Jref java.util.OptionalInt#isPresent}} —— 确认实例里有值
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
