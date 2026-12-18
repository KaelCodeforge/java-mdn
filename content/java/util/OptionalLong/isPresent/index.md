---
title: isPresent()
compat: java.util.OptionalLong#isPresent
---

# isPresent()

```java
public boolean isPresent()
```

## 描述

`OptionalLong` 的 **`isPresent`** 用来判断这个实例里是否含有一个 `long` 值。它是所有条件取值的入口：先问 `isPresent()`，再决定是否调用 `getAsLong()`。

## 返回值

有值时返回 `true`，空实例返回 `false`。它不会抛异常，对空实例和有值实例都是一次普通的判断。

## 示例

**有值实例与空实例的对比**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#is-present -->
```java
OptionalLong ispPresent = OptionalLong.of(1L);
OptionalLong ispAbsent = OptionalLong.empty();
System.out.println("of(1).isPresent() -> " + ispPresent.isPresent());
// => of(1).isPresent() -> true
System.out.println("empty().isPresent() -> " + ispAbsent.isPresent());
// => empty().isPresent() -> false
System.out.println("能安全取值吗: " + (ispPresent.isPresent() ? "可以" : "不可以"));
// => 能安全取值吗: 可以
```
<!-- /doctest -->

判断是否存在应当用它，而不是解析 `toString()` 的输出，也不要用 `==` 与 `empty()` 的返回值比较。

## 版本兼容性

{{Compat java.util.OptionalLong#isPresent}}

## 参见

- {{Jref java.util.OptionalLong#getAsLong}} —— 确认有值后取值
- {{Jref java.util.OptionalLong#ifPresent}} —— 有值时直接执行一段代码
- {{Jref java.util.OptionalLong#empty}} —— 创建空实例
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
