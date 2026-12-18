---
title: elementData
compat: java.util.Vector#elementData
---

# elementData

```java
protected Object[] elementData
```

## 描述

`elementData` 是 `Vector` 的 `protected` 字段：存放元素的内部数组缓冲区。

容量就是 `elementData.length`，它总是足够容纳 `Vector` 的全部元素（不小于 `size()`）。有效元素是前 `elementCount` 个槽位；最后一个元素之后的槽位都是 `null`。需要更多容量时，这个字段会被替换为一个更大的新数组。字段是 `protected` 的，只能在 `Vector` 的子类里直接访问。

## 字段值

类型 `Object[]`，访问修饰符 `protected`，属于 `Vector` 实例。数组长度等于容量：无参构造时长度为 `10`；通过 `ensureCapacity` 或添加元素触发扩容后会变成新数组。数组被扩容替换时，子类持有的旧引用不会跟着更新。

## 示例

示例里的 `MyVector` 是 `Vector` 的子类，借它的方法读取 `protected` 字段：

<!-- doctest java/util/Vector/VectorJob017.java#elementData -->
```java
MyVector<String> backing = new MyVector<String>(5);
backing.add("甲");
backing.add("乙");
Object[] data = backing.protectedElementData();
System.out.println("elementData.length == capacity: " + (data.length == backing.capacity())
        + "（" + data.length + "）");
// => elementData.length == capacity: true（5）
System.out.println("有效部分: " + Arrays.toString(Arrays.copyOf(data, backing.protectedElementCount())));
// => 有效部分: [甲, 乙]
System.out.println("elementCount 之后是 null: " + (data[2] == null));
// => elementCount 之后是 null: true
backing.remove(0);
System.out.println("remove 后被清掉的槽位: " + data[1]);
// => remove 后被清掉的槽位: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#elementData}}

## 参见

- {{Jref java.util.Vector#elementCount}} —— 另一个 `protected` 字段：有效元素个数
- {{Jref java.util.Vector#capacityIncrement}} —— 另一个 `protected` 字段：扩容增量
- {{Jref java.util.Vector#capacity}} —— 公开方法，返回这个数组的长度
- [`Vector`](../index.md) —— 这个类型的全部成员
