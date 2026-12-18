---
title: hashCode()
compat: java.util.OptionalLong#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`OptionalLong` 的 **`hashCode`** 返回所持有值的哈希值；空实例返回 `0`。

它与 {{Jref java.util.OptionalLong#equals}} 保持一致：两个 `equals` 判为相等的实例（包括两个空实例）哈希码相同。

## 返回值

有值时返回保存的 `long` 的哈希值，等价于 `Long.hashCode(value)`；空实例返回 `0`。

## 示例

**有值实例的哈希与空实例的 0**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#hash-code -->
```java
OptionalLong hcPresent = OptionalLong.of(1L);
System.out.println("有值: " + hcPresent.hashCode() + "，与 Long.hashCode(1L) 相同: "
        + (hcPresent.hashCode() == Long.hashCode(1L)));
// => 有值: 1，与 Long.hashCode(1L) 相同: true
System.out.println("相同值的两个实例哈希一致: "
        + (hcPresent.hashCode() == OptionalLong.of(1L).hashCode()));
// => 相同值的两个实例哈希一致: true
OptionalLong hcAbsent = OptionalLong.empty();
System.out.println("空值: " + hcAbsent.hashCode());
// => 空值: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalLong#hashCode}}

## 参见

- {{Jref java.util.OptionalLong#equals}} —— 内容相等的判定规则
- {{Jref java.util.OptionalLong#of}} —— 创建有值实例
- {{Jref java.util.OptionalLong#empty}} —— 创建空实例
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
