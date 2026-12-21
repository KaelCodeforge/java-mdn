---
title: trimToSize()
compat: java.util.Vector#trimToSize
---

# trimToSize()

```java
public void trimToSize()
```

## 描述

`Vector.trimToSize` 把本 `Vector` 的容量调整为当前大小。若当前容量大于大小，就用一个更小的数组替换内部数据数组（字段 `elementData`），从而释放多余存储。

应用程序可以用它把 `Vector` 的存储空间压缩到最小。调整的只是**容量**，元素和大小 `size()` 都不变；之后继续 `add` 元素时仍会按正常规则自动扩容。

## 返回值

没有返回值。

## 示例

**压缩容量后继续添加元素**

<!-- doctest java/util/Vector/VectorJob019.java#trimToSize-basic -->
```java
Vector<Integer> nums = new Vector<Integer>(10);
nums.add(1);
nums.add(2);
System.out.println("添加 2 个元素后 size=" + nums.size() + "，capacity=" + nums.capacity());
// => 添加 2 个元素后 size=2，capacity=10
nums.trimToSize();
System.out.println("trimToSize 后 size=" + nums.size() + "，capacity=" + nums.capacity());
// => trimToSize 后 size=2，capacity=2
nums.trimToSize();
System.out.println("再次 trimToSize 不变: capacity=" + nums.capacity());
// => 再次 trimToSize 不变: capacity=2
nums.add(3);
System.out.println("继续添加仍可用: " + nums);
// => 继续添加仍可用: [1, 2, 3]
```
<!-- /doctest -->

构造时指定了初始容量 10，加入 2 个元素后 `size=2`、`capacity=10`；调用 `trimToSize()` 后容量变成 2，再次调用没有变化，之后继续 `add` 仍然可用。

## 版本兼容性

{{Compat java.util.Vector#trimToSize}}

## 参见

- {{Jref java.util.Vector#capacity}} —— 查询当前容量
- {{Jref java.util.Vector#ensureCapacity}} —— 提前扩容，与压缩相反
- [`Vector`](../index.md) —— 这个类型的全部成员
