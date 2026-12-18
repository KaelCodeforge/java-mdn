---
title: clone()
compat: java.util.EnumSet#clone
---

# clone()

```java
public EnumSet<E> clone()
```

## 描述

`EnumSet` 的 **`clone()`** 返回这个集合的一个副本。

返回值是与原集合元素类型相同、元素内容相同的新枚举集合，但位向量是独立的：修改副本不会影响原集合。本方法把 `Object.clone` 提升为 `public`，并且不声明 `CloneNotSupportedException`，所以可以直接调用。元素本身是枚举常量（全局唯一的实例），无需也不应该复制元素对象。

## 返回值

返回 `EnumSet<E>`，原集合的副本。它是**独立的新集合**（`copy != original`），初始内容满足 `copy.equals(original)`；对副本增删元素不会影响原集合。

## 示例

**克隆出独立副本**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#clone-basic -->
```java
EnumSet<Day> original = EnumSet.of(Day.MON, Day.FRI);
EnumSet<Day> copy = original.clone();
System.out.println("copy 内容 = " + copy);
// => copy 内容 = [MON, FRI]
System.out.println("copy != original: " + (copy != original));
// => copy != original: true
System.out.println("copy.equals(original): " + copy.equals(original));
// => copy.equals(original): true
copy.add(Day.SUN);
System.out.println("修改 copy 后 = " + copy);
// => 修改 copy 后 = [MON, FRI, SUN]
System.out.println("original 不受影响 = " + original);
// => original 不受影响 = [MON, FRI]
```
<!-- /doctest -->

`original.clone()` 得到内容相同的 `[MON, FRI]`，它与原集合不是同一个对象；向副本加入 `SUN` 之后，原集合仍然只有 `[MON, FRI]`。

## 版本兼容性

{{Compat java.util.EnumSet#clone}}

## 参见

- {{Jref java.util.EnumSet#copyOf}} —— 同样复制集合，另有从普通 `Collection` 复制的重载
- {{Jref java.util.EnumSet#complementOf}} —— 基于现有集合生成补集
- [`EnumSet`](../index.md) —— 这个类型的全部成员
