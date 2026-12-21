---
title: size()
compat: java.util.AbstractCollection#size
---

# size()

```java
public abstract int size()
```

## 描述

返回集合中的元素个数。这是 `AbstractCollection` 的**抽象方法**：子类必须实现它，否则子类本身也得声明为 `abstract`。

`AbstractCollection` 的若干默认实现依赖 `size()`：{{Jref java.util.AbstractCollection#isEmpty}} 直接返回 `size() == 0`；`toArray()` 用 `size()` 估算数组长度，但只把它当作优化提示，即使 `size()` 和迭代器实际返回的元素数不一致，也能返回正确结果。

## 返回值

返回 `int`：集合中的元素个数。按 `Collection.size` 的约定，如果集合包含超过 `Integer.MAX_VALUE` 个元素，返回 `Integer.MAX_VALUE`。

## 示例

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#size-basic -->
```java
System.out.println("空集合 size: " + new SimpleList<String>().size());
// => 空集合 size: 0
SimpleList<String> list = new SimpleList<String>();
list.add("甲");
list.add("乙");
list.add("丙");
System.out.println("加三个后 size: " + list.size());
// => 加三个后 size: 3
System.out.println("只读集合 size: " + new ReadOnly<String>(Arrays.asList("甲", "乙")).size());
// => 只读集合 size: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#size}}

## 参见

- {{Jref java.util.AbstractCollection#isEmpty}}：默认实现就是 `size() == 0`
- {{Jref java.util.AbstractCollection#iterator}}：另一个必须由子类实现的抽象方法
- [`AbstractCollection`](../index.md)：这个类型的全部成员
