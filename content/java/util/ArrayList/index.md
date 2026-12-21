---
title: ArrayList
compat: java.util.ArrayList
---

# ArrayList

**`ArrayList`** 是用数组实现的 `List`：按下标读取是常数时间，往末尾塞元素也几乎不花额外代价，代价出在**中间插入和删除**——后面的元素全都要往后挪或往前补。

## 描述

日常写 Java 时用得最多的集合就是它。`new ArrayList<String>()` 造出来的东西能一直 `add`，长度自己会长，还允许存 `null`、允许重复元素、允许按下标随机访问。

官方说明：`ArrayList` 是 `List` 接口的**可变长数组实现**（resizable-array implementation）。它实现了所有可选的列表操作，并允许包括 `null` 在内的所有元素。除实现 `List` 接口之外，本类还提供了用于调整内部存储列表所用数组大小的方法。（本类大体上等价于 `Vector`，区别在于它是不同步的。）

```java
public class ArrayList<E> extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, Serializable
```

`AbstractList` 白送了 `equals` / `hashCode` / `toString`，`RandomAccess` 是个标记接口（告诉 `Collections` 里的工具方法「我这里下标访问便宜，随便二分」），`Cloneable` 让 `clone()` 能用，`Serializable` 让它能写进文件或网络。

它内部的全部家当就是一个 `Object[] elementData` 加一个 `int size`：

| 概念 | 含义 | 怎么读 |
|---|---|---|
| `size` | 真正装了几个元素 | {{Jref java.util.ArrayList#size}} |
| 容量（capacity） | 底层数组有多长，**不对外暴露** | 由 {{Jref java.util.ArrayList#ensureCapacity}} / {{Jref java.util.ArrayList#trimToSize}} 间接影响 |

`size()` 是 3、底层数组长 10 是常态。搞混这两个是新手最常踩的坑：`new ArrayList<>(100)` 造出来的列表 `size()` 依然是 `0`。

### 时间复杂度与容量

- **时间复杂度**：`size`、`isEmpty`、`get`、`set`、`iterator` 和 `listIterator` 操作以常数时间运行。`add` 操作以**均摊常数时间**运行，也就是说，添加 n 个元素需要 O(n) 时间。所有其他操作都以线性时间运行（粗略地说）。与 `LinkedList` 实现相比，其常数因子较低。
- **容量**：每个 `ArrayList` 实例都有一个**容量**（capacity），即用于存储列表中元素的数组的大小。容量总是至少与列表大小一样大。随着元素被添加到 `ArrayList`，其容量会自动增长。除了添加一个元素具有常数均摊时间代价之外，增长策略的细节未做规定。
- **预先扩容**：应用程序可以在添加大量元素之前，通过 `ensureCapacity` 操作增加 `ArrayList` 实例的容量。这可以减少增量重新分配的次数。

按用途把成员分成几组：

- **造列表**：{{Jref java.util.ArrayList#ArrayList}} 不传参数就是空列表（第一次 `add` 时才分配长度为 10 的数组），传 `int` 是「我大概要装这么多」，传 `Collection` 是照抄一份（`Arrays.asList(...)` 的结果常这么用）。
- **增**：{{Jref java.util.ArrayList#add}} 追加一个或插到下标处，{{Jref java.util.ArrayList#addAll}} 批量追加 / 批量插入。追加的均摊代价是常数，插到下标 `i` 的代价是 `O(n - i)`。
- **删**：{{Jref java.util.ArrayList#remove}} 有两个重载——`remove(int)` 按下标删，`remove(Object)` 按值删，`list.remove(1)` 和 `list.remove(Integer.valueOf(1))` 完全不是一回事；批量删用 {{Jref java.util.ArrayList#removeAll}}（删掉对方也有的）、{{Jref java.util.ArrayList#retainAll}}（只留对方也有的）、{{Jref java.util.ArrayList#removeIf}}（按条件删）。
- **改与查**：{{Jref java.util.ArrayList#get}} / {{Jref java.util.ArrayList#set}} 按下标读写，{{Jref java.util.ArrayList#contains}} / {{Jref java.util.ArrayList#indexOf}} / {{Jref java.util.ArrayList#lastIndexOf}} 按值找位置，全是 `equals` 比较，线性扫描。
- **遍历**：{{Jref java.util.ArrayList#iterator}} 是最朴素的正向迭代器，{{Jref java.util.ArrayList#listIterator}} 能往回走、还能就地 `set` / `add`，{{Jref java.util.ArrayList#forEach}} 收一个 lambda，{{Jref java.util.ArrayList#spliterator}} 给并行流用。
- **与数组互转**：{{Jref java.util.ArrayList#toArray}} 转数组（`toArray(new String[0])` 才能拿到 `String[]`），{{Jref java.util.ArrayList#subList}} 取一段视图。
- **容量与排序**：{{Jref java.util.ArrayList#ensureCapacity}} 一次撑够、{{Jref java.util.ArrayList#trimToSize}} 缩回去，{{Jref java.util.ArrayList#sort}} / {{Jref java.util.ArrayList#replaceAll}} 就地排序和批量替换，{{Jref java.util.ArrayList#clone}} 复制一份。

三个必须记住的边界：

| 想做的事 | 会踩的坑 | 正确做法 |
|---|---|---|
| 边遍历边删 | 增强 `for` 循环里 `remove` 抛 `ConcurrentModificationException` | 用 {{Jref java.util.ArrayList#iterator}} 的 `remove()`，或用 {{Jref java.util.ArrayList#removeIf}} |
| 按下标删 `Integer` 元素 | `remove(1)` 走的是下标重载 | `remove(Integer.valueOf(1))` |
| 把 `ArrayList<Integer>` 转成 `int[]` | 没有现成方法 | `list.stream().mapToInt(Integer::intValue).toArray()` |

还有一条容易被忽略：`ArrayList` **不是线程安全的**。多个线程同时改它，结果不确定，还可能抛 `ConcurrentModificationException`。要共享就先 `Collections.synchronizedList(...)` 包起来，或者干脆换 `CopyOnWriteArrayList`。

### 同步

**请注意，本实现不是同步的。** 如果多个线程并发访问一个 `ArrayList` 实例，并且至少有一个线程在结构上修改了列表，就**必须**在外部进行同步。（结构修改是指任何添加或删除一个或多个元素的操作，或者显式调整底层数组的大小；仅仅设置某个元素的值不属于结构修改。）这通常通过在某个自然封装该列表的对象上进行同步来实现。

如果不存在这样的对象，则应当用 `Collections.synchronizedList` 方法把列表「包装」起来。最好在创建时就完成包装，以防止意外的非同步访问：

```java
List list = Collections.synchronizedList(new ArrayList(...));
```

### 快速失败（fail-fast）

本类的 `iterator` 和 `listIterator` 方法返回的迭代器是 **fail-fast** 的：在迭代器创建之后的任何时刻，如果列表以任何方式被结构修改（通过迭代器自身的 `remove` 或 `add` 方法除外），迭代器都会抛出 `ConcurrentModificationException`。因此，面对并发修改，迭代器会迅速、干净地失败，而不是在未来某个不确定的时刻冒着任意、非确定性行为的风险。

请注意，迭代器的 fail-fast 行为无法得到保证：一般来说，在存在未同步并发修改的情况下，不可能做出任何硬性保证。fail-fast 迭代器只是尽力而为地抛出 `ConcurrentModificationException`。因此，编写依赖此异常来保证正确性的程序是错误的：**迭代器的 fail-fast 行为只应用于检测缺陷。**

本类是 Java Collections Framework 的成员。

{{Members java.util.ArrayList}}

## 版本兼容性

下表逐行列出全部 33 个重载的兼容情况：

{{Compat java.util.ArrayList}}

{{MemberCompat java.util.ArrayList}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [Arrays](../Arrays/index.md) —— `Arrays.asList(...)` 得来的固定列表常拿来 `new ArrayList<>(...)`
- [Objects](../Objects/index.md) —— 存进去的元素判空、比较、算哈希都用得上
- [`LinkedList`](../LinkedList/index.md) —— 中间插入删除多时它更合适，但按下标取值要一步步走
