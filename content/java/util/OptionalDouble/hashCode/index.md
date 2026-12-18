---
title: hashCode()
compat: java.util.OptionalDouble#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`OptionalDouble` 的 **`hashCode`** 返回所持有值的哈希码；没有值时返回 `0`。

它与 {{Jref java.util.OptionalDouble#equals}} 满足同一套约定：两个 `equals` 为 `true` 的实例哈希码一定相同。需要注意空实例的哈希码固定为 `0`，而持有 `0.0` 的实例按同一公式算出的哈希码也是 `0`，所以哈希值相同并不代表两个实例相等，判等仍然要用 `equals`。

## 返回值

有值时返回 `Double.hashCode(值)` 的结果，与 `Double.valueOf(值).hashCode()` 一致；空实例返回 `0`。

## 示例

**有值取值的哈希，空值为 0**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#hash-code -->
```java
OptionalDouble hcPresent = OptionalDouble.of(1.5);
System.out.println("有值: " + hcPresent.hashCode() + "，与 Double.hashCode(1.5) 相同: " + (hcPresent.hashCode() == Double.hashCode(1.5)));
// => 有值: 1073217536，与 Double.hashCode(1.5) 相同: true
System.out.println("相同值的两个实例哈希一致: " + (hcPresent.hashCode() == OptionalDouble.of(1.5).hashCode()));
// => 相同值的两个实例哈希一致: true
OptionalDouble hcAbsent = OptionalDouble.empty();
System.out.println("空值: " + hcAbsent.hashCode());
// => 空值: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#hashCode}}

## 参见

- {{Jref java.util.OptionalDouble#equals}} —— 与哈希码配套的相等性约定
- {{Jref java.util.OptionalDouble#of}} —— 创建有值实例
- {{Jref java.util.OptionalDouble#empty}} —— 创建空实例
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
