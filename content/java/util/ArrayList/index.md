---
title: ArrayList
compat: java.util.ArrayList
---

# ArrayList

**`ArrayList`** 是用数组实现的 `List`：按下标读取是常数时间，往末尾塞元素也几乎不花额外代价，代价出在**中间插入和删除**——后面的元素全都要往后挪或往前补。

## 描述

日常写 Java 时用得最多的集合就是它。`new ArrayList<String>()` 造出来的东西能一直 `add`，长度自己会长，还允许存 `null`、允许重复元素、允许按下标随机访问。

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
