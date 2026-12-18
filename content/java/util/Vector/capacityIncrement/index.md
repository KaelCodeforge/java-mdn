---
title: capacityIncrement
compat: java.util.Vector#capacityIncrement
---

# capacityIncrement

```java
protected int capacityIncrement
```

## 描述

`capacityIncrement` 是 `Vector` 的 `protected` 字段：当大小超过容量时，容量自动增加的量。

如果这个字段小于或等于 0，每次需要扩容时容量翻倍（以两倍旧容量为新容量）。字段是 `protected` 的，只能在 `Vector` 的子类里直接读写；也可以通过构造器 `Vector(int initialCapacity, int capacityIncrement)` 在创建时指定。

## 字段值

类型 `int`，访问修饰符 `protected`，属于 `Vector` 实例。无参构造器和单参数构造器把它设为 `0`，即默认按翻倍策略扩容。

## 示例

示例里的 `MyVector` 是 `Vector` 的子类，借它的方法读取 `protected` 字段：

<!-- doctest java/util/Vector/VectorJob017.java#capacityIncrement -->
```java
MyVector<String> inc = new MyVector<String>(2, 3);
System.out.println("初始 capacityIncrement=" + inc.protectedCapacityIncrement()
        + "，capacity=" + inc.capacity());
// => 初始 capacityIncrement=3，capacity=2
inc.add("甲");
inc.add("乙");
System.out.println("装满 2 个后: capacity=" + inc.capacity());
// => 装满 2 个后: capacity=2
inc.add("丙");
System.out.println("溢出后: size=" + inc.size() + "，capacity=" + inc.capacity());
// => 溢出后: size=3，capacity=5
MyVector<String> doubled = new MyVector<String>(2);
doubled.add("甲");
doubled.add("乙");
doubled.add("丙");
System.out.println("capacityIncrement=0 时溢出后 capacity=" + doubled.capacity());
// => capacityIncrement=0 时溢出后 capacity=4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#capacityIncrement}}

## 参见

- {{Jref java.util.Vector#elementCount}} —— 另一个 `protected` 字段：有效元素个数
- {{Jref java.util.Vector#elementData}} —— 另一个 `protected` 字段：内部数组
- {{Jref java.util.Vector#capacity}} —— 读取当前容量
- {{Jref java.util.Vector#ensureCapacity}} —— 手动扩容，扩容尺寸同样受这个字段影响
- [`Vector`](../index.md) —— 这个类型的全部成员
