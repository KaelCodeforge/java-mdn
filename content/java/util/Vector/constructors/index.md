---
title: Vector(...)
compat: java.util.Vector#constructors
---

# Vector(...)

```java
public Vector()
public Vector(java.util.Collection<? extends E> collection)
public Vector(int initialCapacity)
public Vector(int initialCapacity, int capacityIncrement)
```

## 描述

`Vector` 有四个构造器：可以创建空表，也可以指定初始容量与扩容增量，还可以直接用另一个集合的内容初始化。

- `Vector()`：创建空表，内部数组长度为 10，扩容增量为 0。
- `Vector(int initialCapacity)`：创建空表，指定初始容量，扩容增量为 0。
- `Vector(int initialCapacity, int capacityIncrement)`：创建空表，同时指定初始容量和扩容增量。
- `Vector(Collection<? extends E> collection)`：按集合迭代器返回的顺序，把集合中的元素放进新表。

容量是内部数组的长度，不是表中元素的个数：`new Vector<>(10)` 的 `size()` 是 0。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要放入新 <code>Vector</code> 的集合，元素按集合迭代器返回的顺序复制。</dd>
<dt><code>initialCapacity</code></dt>
<dd><code>Vector</code> 的初始容量，必须大于或等于 0。</dd>
<dt><code>capacityIncrement</code></dt>
<dd>容量溢出时自动增加的容量大小。小于或等于 0 时，每次扩容容量翻倍。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的初始容量为负数 | `IllegalArgumentException` |
| 传入的集合为 `null` | `NullPointerException` |

## 示例

**默认容量与指定容量**

<!-- doctest java/util/Vector/VectorJob017.java#constructors-default -->
```java
MyVector<String> ctorEmpty = new MyVector<String>();
System.out.println("无参: size=" + ctorEmpty.size() + "，capacity=" + ctorEmpty.capacity());
// => 无参: size=0，capacity=10
System.out.println("capacityIncrement=" + ctorEmpty.protectedCapacityIncrement()
        + "，elementCount=" + ctorEmpty.protectedElementCount());
// => capacityIncrement=0，elementCount=0
MyVector<String> one = new MyVector<String>(3);
System.out.println("new Vector(3): size=" + one.size() + "，capacity=" + one.capacity());
// => new Vector(3): size=0，capacity=3
MyVector<String> two = new MyVector<String>(3, 5);
System.out.println("new Vector(3, 5): capacity=" + two.capacity()
        + "，capacityIncrement=" + two.protectedCapacityIncrement());
// => new Vector(3, 5): capacity=3，capacityIncrement=5
```
<!-- /doctest -->

**从集合构造**

<!-- doctest java/util/Vector/VectorJob017.java#constructors-from-collection -->
```java
List<String> src = Arrays.asList("甲", "乙", "丙");
MyVector<String> copied = new MyVector<String>(src);
System.out.println("从集合构造: " + copied + "，size=" + copied.size());
// => 从集合构造: [甲, 乙, 丙]，size=3
copied.add("丁");
System.out.println("副本可修改: " + copied + "，来源不变: " + src);
// => 副本可修改: [甲, 乙, 丙, 丁]，来源不变: [甲, 乙, 丙]
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/Vector/VectorJob017.java#constructors-errors -->
```java
try {
    new Vector<String>(-1);
} catch (IllegalArgumentException e) {
    System.out.println("负数容量: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负数容量: IllegalArgumentException，消息: Illegal Capacity: -1
}
try {
    new Vector<String>((List<String>) null);
} catch (NullPointerException e) {
    System.out.println("集合为 null: " + e.getClass().getSimpleName());
// => 集合为 null: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#Vector, java.util.Vector#Vector-Collection, java.util.Vector#Vector-int, java.util.Vector#Vector-int-int}}

## 参见

- {{Jref java.util.Vector#capacity}} —— 读取当前容量
- {{Jref java.util.Vector#ensureCapacity}} —— 一次性把容量撑到指定大小
- {{Jref java.util.Vector#add-T}} —— 向表中追加元素
- [`Vector`](../index.md) —— 这个类型的全部成员
