---
title: hashCode()
compat: java.util.Set#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

返回这个 set 的哈希码。set 的哈希码定义为 set 中所有元素哈希码的**和**，其中 `null` 元素的哈希码定义为 0。

这样的定义保证了：对任意两个 set `s1` 和 `s2`，只要 `s1.equals(s2)` 成立，就一定有 `s1.hashCode() == s2.hashCode()`，满足 `Object.hashCode` 的一般约定。因此哈希码与元素的遍历顺序、set 的实现类都无关。

## 返回值

返回这个 set 的哈希码，类型为 `int`：所有元素 `hashCode()` 的累加和，`null` 元素按 0 计。空 set 的哈希码是 0。

## 示例

<!-- doctest java/util/Set/SetJob063.java#hashCode-sum -->
```java
Set<String> firstHash = new LinkedHashSet<String>(Arrays.asList("a", "b"));
Set<String> secondHash = new TreeSet<String>(Arrays.asList("b", "a"));
System.out.println("两种实现的 hashCode 相等 -> " + (firstHash.hashCode() == secondHash.hashCode()));
// => 两种实现的 hashCode 相等 -> true
System.out.println("等于各元素 hashCode 之和 -> " + (firstHash.hashCode() == "a".hashCode() + "b".hashCode()));
// => 等于各元素 hashCode 之和 -> true
Set<Integer> ints = new LinkedHashSet<Integer>(Arrays.asList(1, 2, 3));
System.out.println("[1, 2, 3] 的 hashCode -> " + ints.hashCode());
// => [1, 2, 3] 的 hashCode -> 6
Set<Integer> withNull = new LinkedHashSet<Integer>(Arrays.asList(1, null));
System.out.println("[1, null] 的 hashCode -> " + withNull.hashCode() + "（null 元素按 0 计）");
// => [1, null] 的 hashCode -> 1（null 元素按 0 计）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#hashCode}}

## 参见

- {{Jref java.util.Set#equals}} —— 与哈希码配套：相等必须同哈希
- {{Jref java.lang.Object#hashCode}} —— 哈希码的一般约定
- [`Set`](../index.md) —— 这个接口的全部成员
