---
title: hashCode()
compat: java.util.OptionalInt#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`OptionalInt` 的 **`hashCode`** 返回所持有值的哈希码；没有值时返回 `0`。

它与 {{Jref java.util.OptionalInt#equals}} 满足同一套约定：两个 `equals` 为 `true` 的实例哈希码一定相同。需要注意空实例的哈希码固定为 `0`，而持有 `0` 的实例哈希码也是 `0`，所以哈希值相同并不代表两个实例相等，判等仍然要用 `equals`。

## 返回值

有值时返回 `Integer.hashCode(值)` 的结果，对这个范围来说就是值本身；空实例返回 `0`。

## 示例

**有值取值的哈希，空值为 0**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#hash-code -->
```java
OptionalInt hcPresent = OptionalInt.of(42);
System.out.println("有值: " + hcPresent.hashCode() + "，与 Integer.hashCode(42) 相同: " + (hcPresent.hashCode() == Integer.hashCode(42)));
// => 有值: 42，与 Integer.hashCode(42) 相同: true
System.out.println("相同值的两个实例哈希一致: " + (hcPresent.hashCode() == OptionalInt.of(42).hashCode()));
// => 相同值的两个实例哈希一致: true
OptionalInt hcAbsent = OptionalInt.empty();
System.out.println("空值: " + hcAbsent.hashCode());
// => 空值: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#hashCode}}

## 参见

- {{Jref java.util.OptionalInt#equals}} —— 与哈希码配套的相等性约定
- {{Jref java.util.OptionalInt#of}} —— 创建有值实例
- {{Jref java.util.OptionalInt#empty}} —— 创建空实例
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
