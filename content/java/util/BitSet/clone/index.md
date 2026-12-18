---
title: clone()
compat: java.util.BitSet#clone
---

# clone()

```java
public Object clone()
```

## 描述

`BitSet` 的 **`clone`** 返回当前位集的一个副本：它是一个新的 `BitSet` 对象，与当前位集相等，包含完全相同的一组置位。

克隆出的位集与当前位集在逻辑上相等（`equals` 为 `true`），但两者是不同对象，之后修改其中一个不会影响另一个。

## 返回值

返回一个新的 `BitSet` 对象，包含与当前位集完全相同的置位（`equals` 为 `true`）。虽然运行时的对象是 `BitSet`，方法声明的返回类型是 `Object`，所以调用方需要强制转型：`(BitSet) bs.clone()`。返回的是副本，不是当前对象本身（`bs.clone() != bs`）。

## 示例

克隆后比较相等性与对象身份，并验证修改副本不影响原对象：

<!-- doctest java/util/BitSet/BitSetJob040.java#clone-basic -->
```java
BitSet original = of(0, 3, 9);
BitSet copy = (BitSet) original.clone();
System.out.println("clone 后 equals=" + original.equals(copy) + "，同一个对象=" + (original == copy));
// => clone 后 equals=true，同一个对象=false
copy.set(20);
System.out.println("改副本后 副本=" + copy);
// => 改副本后 副本={0, 3, 9, 20}
System.out.println("原对象不受影响 原对象=" + original);
// => 原对象不受影响 原对象={0, 3, 9}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#clone}}

## 参见

- {{Jref java.util.BitSet#equals}} —— 判断两个位集置位是否相同
- {{Jref java.util.BitSet#get-int-int}} —— 截取一段位得到新位集
- [`BitSet`](../index.md) —— 这个类型的全部成员
