---
title: ofNullable()
compat: java.util.Optional#ofNullable
---

# ofNullable()

```java
public static Optional<T> ofNullable(T value)
```

## 描述

`Optional` 的静态方法 **`ofNullable`** 在值为非 `null` 时返回描述该值的 `Optional`，为 `null` 时返回空的 `Optional`。

它是 {{Jref java.util.Optional#of}} 的安全版本：接受可能为 `null` 的输入，把 `null` 统一转成「没有值」，不会抛异常。适合包装外部传入、可能缺失的参数或返回值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>可能为 <code>null</code> 的值；泛型参数 <code>T</code> 由这个值的类型推断。</dd>
</dl>

## 返回值

`value` 非 `null` 时返回包含该值的 `Optional<T>`；`value` 为 `null` 时返回一个空的 `Optional<T>`。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#ofNullable-basic -->
```java
Optional<String> nullablePresent = Optional.ofNullable("abc");
Optional<String> nullValue = Optional.ofNullable((String) null);
Optional<String> nullableEmpty = Optional.<String>empty();
System.out.println("非 null: isPresent = " + nullablePresent.isPresent() + ", get() = " + nullablePresent.get());
// => 非 null: isPresent = true, get() = abc
System.out.println("null: isPresent = " + nullValue.isPresent());
// => null: isPresent = false
System.out.println("null 得到的就是空 Optional = " + nullValue.equals(nullableEmpty));
// => null 得到的就是空 Optional = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#ofNullable}}

## 参见

- {{Jref java.util.Optional#of}} —— 确定非 `null` 时使用，传 `null` 会抛异常
- {{Jref java.util.Optional#empty}} —— 直接构造空 `Optional`
- [`Optional`](../index.md) —— 这个类型的全部成员
