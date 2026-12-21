---
title: hashCode()
compat: java.util.AbstractSet#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回当前集合的哈希码。集合的哈希码定义为**集合中所有元素哈希码之和**，其中 `null` 元素的哈希码规定为 0。

这个定义保证：只要 `s1.equals(s2)` 为 `true`，就有 `s1.hashCode() == s2.hashCode()`，满足 `Object.hashCode` 的通用约定。因为求和与元素遍历顺序无关，所以由不同实现表示（比如 `HashSet` 和继承 `AbstractSet` 的自定义集合）、但内容相同的两个集合，哈希码也相同。

本类的实现就是遍历集合，对每个非 `null` 元素调用 `hashCode()` 并累加到 `int` 结果里，`null` 元素直接跳过（相当于加 0）。

## 返回值

返回 `int`，即集合中所有非 `null` 元素 `hashCode()` 的累加和：

- 空集合返回 `0`。
- 含 `null` 元素时 `null` 贡献 `0`，不影响结果。
- 与元素的迭代顺序无关：同样元素的不同插入顺序得到相同结果。
- 两个集合按 `equals` 相等时返回值必然相同；反过来哈希码相同并不保证集合相等。

## 示例

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#hashCode-sum -->
```java
ArraySet<String> hcCustom = setOf(Arrays.asList("a", "b"));
HashSet<String> hcHashSet = new HashSet<String>(Arrays.asList("b", "a"));
System.out.println("ArraySet hashCode: " + hcCustom.hashCode());
// => ArraySet hashCode: 195
System.out.println("HashSet hashCode: " + hcHashSet.hashCode());
// => HashSet hashCode: 195
System.out.println("两个集合 equals: " + hcCustom.equals(hcHashSet));
// => 两个集合 equals: true
ArraySet<String> hcReversed = setOf(Arrays.asList("b", "a"));
System.out.println("加入顺序不同 hashCode 相同: " + (hcCustom.hashCode() == hcReversed.hashCode()));
// => 加入顺序不同 hashCode 相同: true
ArraySet<String> hcEmpty = new ArraySet<String>();
System.out.println("空集合 hashCode: " + hcEmpty.hashCode());
// => 空集合 hashCode: 0
ArraySet<String> hcWithNull = setOf(Arrays.asList("a", null));
System.out.println("含 null 元素 hashCode（null 记 0）: " + hcWithNull.hashCode());
// => 含 null 元素 hashCode（null 记 0）: 97
```
<!-- /doctest -->

`"a"` 与 `"b"` 的哈希码分别是 `97` 和 `98`，所以集合的哈希码是 `195`，与 `HashSet` 计算结果一致；含 `null` 时只累加 `"a"`，结果仍是 `97`。

## 版本兼容性

{{Compat java.util.AbstractSet#hashCode}}

## 参见

- {{Jref java.util.AbstractSet#equals}} —— 与哈希码配套的相等性比较
- {{Jref java.util.Set#hashCode}} —— `Set` 接口对哈希码的规范定义
- {{Jref java.lang.Object#hashCode}} —— 通用的 `hashCode` 约定
- [`AbstractSet`](../index.md) —— 这个类型的全部成员
