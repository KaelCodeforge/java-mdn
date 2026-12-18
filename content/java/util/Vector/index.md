---
title: Vector
compat: java.util.Vector
---

# Vector

**`Vector`** 是可增长的对象数组：像数组一样用整数下标访问元素，大小可以在创建之后按需增长或缩小。它的所有公开方法都带同步，属于早期的线程安全列表实现。

## 描述

`Vector` 实现了可增长的数组：和数组一样，它含有可以用整数下标访问的元素；不同的是，`Vector` 的大小可以随着元素的增删而增长或缩小。

```java
public class Vector<E> extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, Serializable
```

每个 `Vector` 都维护一个**容量**和一个**扩容增量**来优化存储管理。容量总是至少等于元素个数（`size()`），通常更大：添加元素时，底层存储按 `capacityIncrement` 的步长成块增长；如果扩容增量小于或等于 0，则每次容量翻倍。在插入大量元素之前，可以先用 `ensureCapacity` 一次性把容量撑够，减少反复重新分配的代价。

`Vector` 的 `iterator()` 和 `listIterator(int)` 返回的迭代器是 **fail-fast** 的：迭代器创建之后，只要 `Vector` 被结构性修改（除非是通过迭代器自身的 `remove` 或 `add`），迭代器就会抛出 `ConcurrentModificationException`。这样在并发修改面前能快速、干净地失败，而不是在将来某个不确定的时刻产生任意的非确定性行为。不过 `elements()` 返回的 `Enumeration` **不是** fail-fast 的。还要注意 fail-fast 只是尽力而为，不能作为程序正确性的依赖，它只适合用来检测缺陷。

`Vector` 后来被改造为实现 `List` 接口，成为集合框架的一员。与集合框架里的新实现不同，`Vector` 是同步的（方法加锁）；不需要线程安全时，推荐用 [`ArrayList`](../ArrayList/index.md) 替代。

常用成员可以按用途分组来看：

- **构造与容量**：{{Jref java.util.Vector#Vector}} 创建空表，{{Jref java.util.Vector#capacity}} 读容量，{{Jref java.util.Vector#ensureCapacity}} 提前扩容，{{Jref java.util.Vector#trimToSize}} 缩掉多余容量。
- **增**：{{Jref java.util.Vector#add-T}} 追加或按索引插入，{{Jref java.util.Vector#addAll-Collection}} 批量添加，{{Jref java.util.Vector#addElement}} 是老式的单个追加方法。
- **删**：{{Jref java.util.Vector#remove-Object}} 按值或按下标删除，{{Jref java.util.Vector#removeAll}} / {{Jref java.util.Vector#retainAll}} / {{Jref java.util.Vector#removeIf}} 是批量条件删除，{{Jref java.util.Vector#clear}} 清空。
- **查与改**：{{Jref java.util.Vector#get}} / {{Jref java.util.Vector#set}} 按下标读写，{{Jref java.util.Vector#elementAt}} / {{Jref java.util.Vector#firstElement}} / {{Jref java.util.Vector#lastElement}} 是老式下标访问，{{Jref java.util.Vector#contains}} / {{Jref java.util.Vector#indexOf-Object}} 按值查找。
- **遍历**：{{Jref java.util.Vector#iterator}}、{{Jref java.util.Vector#listIterator}}、{{Jref java.util.Vector#elements}}（老式 `Enumeration`）、{{Jref java.util.Vector#forEach}}。
- **与数组互转**：{{Jref java.util.Vector#toArray}}、{{Jref java.util.Vector#copyInto}}。
- **三个 `protected` 字段**：{{Jref java.util.Vector#elementData}} 是内部数组，{{Jref java.util.Vector#elementCount}} 是有效元素个数，{{Jref java.util.Vector#capacityIncrement}} 是扩容增量，子类可以直接访问它们。

使用时要记住：`Vector` 的每个操作都持有对象级的锁，单线程场景下这层同步是白白付出的开销；它的各个公开方法虽然同步，但「检查再操作」这类复合动作（例如先 `contains` 再 `add`）并不原子，多线程下仍需要外部同步。需要并发集合时优先考虑 `java.util.concurrent` 包里的类型。

<!-- doctest java/util/Vector/VectorJob017.java#class-overview -->
```java
Vector<String> v = new Vector<String>();
v.add("甲");
v.add("乙");
System.out.println("Vector 是可增长的数组: " + v + "，size=" + v.size());
// => Vector 是可增长的数组: [甲, 乙]，size=2
System.out.println("按下标访问: v.get(1)=" + v.get(1));
// => 按下标访问: v.get(1)=乙
Vector<String> classCopy = new Vector<String>(v);
classCopy.add("丙");
System.out.println("复制一份再改，互不影响: " + classCopy + " / " + v);
// => 复制一份再改，互不影响: [甲, 乙, 丙] / [甲, 乙]
```
<!-- /doctest -->

{{Members java.util.Vector}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.util.Vector}}

{{MemberCompat java.util.Vector}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ArrayList`](../ArrayList/index.md) —— 不需要线程安全时的首选替代
- [`LinkedList`](../LinkedList/index.md) —— 双向链表实现
- [`Collections`](../Collections/index.md) —— 提供 `synchronizedList` 等包装方法
