---
title: isPresent()
compat: java.util.OptionalDouble#isPresent
---

# isPresent()

```java
public boolean isPresent()
```

## 描述

`OptionalDouble` 的 **`isPresent`** 判断实例里是否含有一个值：有值返回 `true`，空实例返回 `false`。它是在调用 `getAsDouble()` 之前的安全检查，也是判断「有没有值」的推荐方式。

不要用 `== OptionalDouble.empty()` 这种方式判空：规范没有保证 `empty()` 返回的是单例，身份比较的结果不可依赖。同样，因为 `OptionalDouble` 是基于值的类，也不要用 `==` 比较两个实例是否有值。

## 返回值

有值时返回 `true`，空实例返回 `false`。

## 示例

**有值与空值的判断**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#is-present -->
```java
OptionalDouble ispPresent = OptionalDouble.of(1.0);
OptionalDouble ispAbsent = OptionalDouble.empty();
System.out.println("of(1.0).isPresent() -> " + ispPresent.isPresent());
// => of(1.0).isPresent() -> true
System.out.println("empty().isPresent() -> " + ispAbsent.isPresent());
// => empty().isPresent() -> false
System.out.println("能安全取值吗: " + (ispPresent.isPresent() ? "可以" : "不可以"));
// => 能安全取值吗: 可以
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#isPresent}}

## 参见

- {{Jref java.util.OptionalDouble#getAsDouble}} —— 判断为有值后再取值
- {{Jref java.util.OptionalDouble#ifPresent}} —— 有值时直接执行回调
- {{Jref java.util.OptionalDouble#orElse}} —— 不判断，空值时直接取默认值
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
