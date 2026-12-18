---
title: hashCode()
compat: java.util.Optional#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`Optional` 的 **`hashCode`** 返回当前值的哈希码；没有值时返回 `0`。

有值时直接返回该值的 `hashCode()`，所以与持有相等值的 `Optional` 得到相同结果；空 `Optional` 的哈希码固定为 `0`。实现与 {{Jref java.util.Optional#equals}} 一致：两个 `Optional` 相等时它们的哈希码也相等。

## 返回值

有值时返回值的 `hashCode()`，没有值时返回 `0`。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#hashCode-basic -->
```java
System.out.println("空 Optional 的 hashCode = " + Optional.<String>empty().hashCode());
// => 空 Optional 的 hashCode = 0
String hashValue = "abc";
Optional<String> hashOpt = Optional.of(hashValue);
System.out.println("有值时等于值的 hashCode = " + (hashOpt.hashCode() == hashValue.hashCode()));
// => 有值时等于值的 hashCode = true
System.out.println("相等的 Optional 哈希相同 = " + (Optional.of("abc").hashCode() == hashOpt.hashCode()));
// => 相等的 Optional 哈希相同 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#hashCode}}

## 参见

- {{Jref java.util.Optional#equals}} —— 两个 `Optional` 是否相等
- [`Optional`](../index.md) —— 这个类型的全部成员
