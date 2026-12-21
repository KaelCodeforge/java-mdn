---
title: ensureCapacity()
compat: java.util.Vector#ensureCapacity
---

# ensureCapacity()

```java
public void ensureCapacity(int minimumCapacity)
```

## 描述

`Vector.ensureCapacity(int)` 在必要的时候增加这个 `Vector` 的容量，保证它至少能容纳参数指定的元素个数。

当当前容量小于 `minimumCapacity` 时，容量通过替换内部数据数组 `elementData` 来增大。新数组的大小是旧大小加上 `capacityIncrement`；如果 `capacityIncrement` 小于或等于 0，新容量是旧容量的两倍；如果这样算出来的大小仍小于 `minimumCapacity`，则新容量取 `minimumCapacity`。容量已经足够时什么也不做，也不会缩小容量。元素个数和已有元素都不受影响。

## 参数

<dl class="api-list">
<dt><code>minimumCapacity</code></dt>
<dd>期望的最小容量。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#ensureCapacity -->
```java
Vector<String> ensured = new Vector<String>(2);
System.out.println("初始 capacity=" + ensured.capacity());
// => 初始 capacity=2
ensured.ensureCapacity(10);
System.out.println("ensureCapacity(10) 后 capacity=" + ensured.capacity() + "，size=" + ensured.size());
// => ensureCapacity(10) 后 capacity=10，size=0
ensured.ensureCapacity(5);
System.out.println("ensureCapacity(5) 不会缩容: " + ensured.capacity());
// => ensureCapacity(5) 不会缩容: 10
Vector<String> step = new Vector<String>(2, 3);
step.ensureCapacity(3);
System.out.println("初始 2、增量 3，ensureCapacity(3): capacity=" + step.capacity());
// => 初始 2、增量 3，ensureCapacity(3): capacity=5
step.ensureCapacity(20);
System.out.println("再 ensureCapacity(20): capacity=" + step.capacity());
// => 再 ensureCapacity(20): capacity=20
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#ensureCapacity}}

## 参见

- {{Jref java.util.Vector#capacity}} —— 读取当前容量
- {{Jref java.util.Vector#trimToSize}} —— 把容量缩减到与 size 相等
- {{Jref java.util.Vector#capacityIncrement}} —— 决定扩容步长的 `protected` 字段
- [`Vector`](../index.md) —— 这个类型的全部成员
