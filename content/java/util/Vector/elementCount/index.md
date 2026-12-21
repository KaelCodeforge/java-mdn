---
title: elementCount
compat: java.util.Vector#elementCount
---

# elementCount

```java
protected int elementCount
```

## 描述

`elementCount` 是 `Vector` 的 `protected` 字段：记录这个 `Vector` 对象中有效元素的个数。

`elementData[0]` 到 `elementData[elementCount - 1]` 是实际存放的元素，之后的槽位都是 `null`。它和公开的 `size()` 是同一个值；字段是 `protected` 的，只能在 `Vector` 的子类里直接访问。

## 字段值

类型 `int`，访问修饰符 `protected`，属于 `Vector` 实例。初始值为 `0`；每次 `add` / `addElement` 成功加一，`remove` / `removeElementAt` 减一，`clear` 后回到 `0`。

## 示例

示例里的 `MyVector` 是 `Vector` 的子类，借它的方法读取 `protected` 字段：

<!-- doctest java/util/Vector/VectorJob017.java#elementCount -->
```java
MyVector<String> counted = new MyVector<String>(Arrays.asList("甲", "乙"));
System.out.println("两个元素: elementCount=" + counted.protectedElementCount()
        + "，size=" + counted.size());
// => 两个元素: elementCount=2，size=2
counted.remove(0);
System.out.println("删一个: elementCount=" + counted.protectedElementCount()
        + "，size=" + counted.size());
// => 删一个: elementCount=1，size=1
counted.clear();
System.out.println("clear 后: elementCount=" + counted.protectedElementCount());
// => clear 后: elementCount=0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#elementCount}}

## 参见

- {{Jref java.util.Vector#elementData}} —— 另一个 `protected` 字段：存放元素的数组
- {{Jref java.util.Vector#capacityIncrement}} —— 另一个 `protected` 字段：扩容增量
- {{Jref java.util.Vector#size}} —— 公开方法，返回同样的元素个数
- [`Vector`](../index.md) —— 这个类型的全部成员
