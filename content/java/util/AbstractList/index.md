---
title: AbstractList
compat: java.util.AbstractList
---

# AbstractList

**`AbstractList`** 是 `List` 接口的**骨架实现**：它把大部分方法用“随机访问”方式实现好，自定义列表只需继承它并补上 `get(int)` 与 `size()`，就能得到一整套 `List` 行为。

## 描述

这个类为 `List` 接口提供了骨架实现，目的是让基于“随机访问”数据存储（例如数组）实现该接口的工作量降到最低。对于顺序访问的数据（例如链表），应当优先使用 `AbstractSequentialList`，而不是这个类。

```java
public abstract class AbstractList<E> extends java.util.AbstractCollection<E> implements java.util.List<E>
```

按要实现的是只读列表还是可改列表，子类需要做的工作分几档：

| 想实现的列表 | 子类必须做的事 |
|---|---|
| 不可修改的列表 | 继承 `AbstractList`，实现 `get(int)` 与 `size()` |
| 可修改的列表 | 额外重写 `set(int, E)`（默认实现总是抛 `UnsupportedOperationException`） |
| 大小可变的列表 | 在可修改的基础上，再重写 `add(int, E)` 与 `remove(int)` |

按照 `Collection` 接口规范的建议，实现类通常还应提供两个构造器：一个无参数的 void 构造器，一个接收 `Collection` 参数的构造器。`AbstractList` 提供一个 `protected` 无参构造器 [`AbstractList(...)`](AbstractList/index.md) 供子类调用，本身不做初始化。

与其他抽象集合实现不同，实现者**不需要**自己提供迭代器：`iterator()` 和 `listIterator()` 都由本类基于以下“随机访问”方法实现好了：

- {{Jref java.util.AbstractList#get}}: 读取指定位置的元素（抽象方法，必须实现）
- {{Jref java.util.AbstractList#set}}: 替换指定位置的元素，默认抛异常
- {{Jref java.util.AbstractList#add-T}}: 在指定位置插入元素，默认抛异常
- {{Jref java.util.AbstractList#remove}}: 删除指定位置的元素，默认抛异常

类中每个非抽象方法的文档都详细描述了它的默认实现。如果正在实现的集合能用更高效的方式完成某个操作，这些方法都可以重写，例如直接用底层数组完成 {{Jref java.util.AbstractList#removeRange}} 或 {{Jref java.util.AbstractList#addAll}}。

其他常用默认实现包括：

- 查找：{{Jref java.util.AbstractList#indexOf}}、{{Jref java.util.AbstractList#lastIndexOf}} 通过列表迭代器依次用 `equals` 比较元素。
- 批量修改：{{Jref java.util.AbstractList#clear}} 调用 `removeRange(0, size())`；{{Jref java.util.AbstractList#addAll}} 逐个调用 `add(int, E)`。
- 比较与哈希：{{Jref java.util.AbstractList#equals}} 按元素与顺序比较任意两个 `List`；{{Jref java.util.AbstractList#hashCode}} 按 `31 * h + e.hashCode()` 的公式计算。
- 视图：{{Jref java.util.AbstractList#subList}} 返回由当前列表支撑、校验 `modCount` 的子列表视图。
- fail-fast：受保护字段 {{Jref java.util.AbstractList#modCount}} 供子类在结构性修改时递增，迭代器据此抛出 `ConcurrentModificationException`。

`AbstractList` 是 Java Collections Framework 的一员；JDK 中的 `ArrayList`、`LinkedList` 等都间接继承自它。日常编程一般直接使用具体集合类，只有在编写自定义 `List` 时才会直接继承这个类。

## 示例

下面的 `ReadOnlyList` 只实现了 `get(int)` 和 `size()`，就自动拥有了 `iterator`、`indexOf`、`hashCode`、`equals` 等全部只读能力：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#AbstractList-subclass -->
```java
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
System.out.println("只实现 get/size 的列表: " + readOnly + "，size: " + readOnly.size());
// => 只实现 get/size 的列表: [甲, 乙]，size: 2
System.out.println("是 List 实例: " + (readOnly instanceof List));
// => 是 List 实例: true
System.out.println("是 AbstractList 实例: " + (readOnly instanceof AbstractList));
// => 是 AbstractList 实例: true
ArrayBacked<String> empty = new ArrayBacked<String>();
System.out.println("无参子类构造器: size: " + empty.size() + "，isEmpty: " + empty.isEmpty());
// => 无参子类构造器: size: 0，isEmpty: true
```
<!-- /doctest -->

{{Members java.util.AbstractList}}

## 版本兼容性

{{Compat java.util.AbstractList}}

{{MemberCompat java.util.AbstractList}}

## 参见

- [`java.util`](../index.md): 本包全部类型
- [`AbstractCollection`](../AbstractCollection/index.md): 本类的父类，提供了集合通用方法的默认实现
- [`AbstractSequentialList`](../AbstractSequentialList/index.md): 面向顺序访问数据（如链表）的 `List` 骨架实现
- [`List`](../List/index.md): 本类实现的接口
- [`ArrayList`](../ArrayList/index.md): 常用的 `List` 实现类
