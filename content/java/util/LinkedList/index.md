---
title: LinkedList
compat: java.util.LinkedList
---

# LinkedList

**`LinkedList`** 是 `List` 和 `Deque` 接口的双向链表实现：它实现了所有可选的列表操作，并允许所有元素（包括 `null`）。它在头尾两端增删元素很快，而按下标访问需要沿链表逐个走过去，比数组实现慢。

## 描述

`LinkedList` 实现了 `List` 和 `Deque` 两个接口，底层是双向链表，因此既能当列表用，也能当队列或双端队列用。

```java
public class LinkedList<E> extends java.util.AbstractSequentialList<E>
        implements java.util.List<E>, java.util.Deque<E>, Cloneable, java.io.Serializable
```

类型参数 `E` 是此集合所保存的元素的类型。

所有操作的行为都与双向链表的预期一致。需要按索引访问链表的操作（如 {{Jref java.util.LinkedList#get}}、{{Jref java.util.LinkedList#add-int-T}}）会从链表头或链表尾开始遍历，选择离指定下标较近的一端，所以下标越靠近两端访问越快；顺序遍历整条链表则应当使用迭代器或 for-each。

**这个实现不是同步的。** 如果多个线程并发访问一条链表，并且至少有一个线程在结构上修改了它（结构修改指任何增加或删除一个或多个元素的操作；仅仅设置元素的值不算结构修改），就必须在外部做同步。通常的做法是对某个自然封装了这条链表的对象加锁。如果没有这样的对象，应当用 `Collections.synchronizedList` 把链表包装起来，并且最好在创建时就完成包装，以免不小心对未同步的链表做了并发访问：

```java
List list = Collections.synchronizedList(new LinkedList(...));
```

本类的 `iterator` 和 `listIterator` 方法返回的迭代器是 **fail-fast** 的：链表在迭代器创建之后被结构性修改（除非是通过迭代器自身的 `remove` 或 `add`），迭代器就会抛出 `ConcurrentModificationException`。这样在并发修改面前能够快速、干净地失败，而不是在将来某个不确定的时刻产生任意的非确定性行为。需要注意的是，迭代器的 fail-fast 行为无法得到硬性保证：在存在未同步的并发修改时，一般不可能作出任何硬保证。fail-fast 迭代器只是尽力而为地抛出 `ConcurrentModificationException`，因此**不应编写依赖这个异常来保证正确性的程序**：它只适合用来检测缺陷。

常用成员可以按用途分组来看：

- **构造与拷贝**：{{Jref java.util.LinkedList#LinkedList}} 与 {{Jref java.util.LinkedList#LinkedList-Collection}} 创建空表或从集合复制，{{Jref java.util.LinkedList#clone}} 做一层浅拷贝。
- **作为列表增删**：{{Jref java.util.LinkedList#add-T}} 追加或按索引插入，{{Jref java.util.LinkedList#addAll-Collection}} 批量添加，{{Jref java.util.LinkedList#remove-Object}} 或 {{Jref java.util.LinkedList#remove-int}} 删除元素，{{Jref java.util.LinkedList#set}} 替换指定位置的元素，{{Jref java.util.LinkedList#clear}} 清空。
- **作为双端队列操作两端**：{{Jref java.util.LinkedList#addFirst}}、{{Jref java.util.LinkedList#addLast}}、{{Jref java.util.LinkedList#offer}}、{{Jref java.util.LinkedList#offerFirst}}、{{Jref java.util.LinkedList#offerLast}} 在两端添加；{{Jref java.util.LinkedList#getFirst}}、{{Jref java.util.LinkedList#getLast}}、{{Jref java.util.LinkedList#peek}}、{{Jref java.util.LinkedList#peekFirst}}、{{Jref java.util.LinkedList#peekLast}}、{{Jref java.util.LinkedList#element}} 查看两端；{{Jref java.util.LinkedList#removeFirst}}、{{Jref java.util.LinkedList#removeLast}}、{{Jref java.util.LinkedList#poll}}、{{Jref java.util.LinkedList#pop}} 移除两端。{{Jref java.util.LinkedList#push}} 则相当于 `addFirst`。
- **按下标访问与查找**：{{Jref java.util.LinkedList#get}}、{{Jref java.util.LinkedList#getFirst}}、{{Jref java.util.LinkedList#getLast}}，以及按值查找的 {{Jref java.util.LinkedList#contains}}、{{Jref java.util.LinkedList#indexOf}}、{{Jref java.util.LinkedList#lastIndexOf}}。
- **遍历**：{{Jref java.util.LinkedList#listIterator}} 提供从指定位置开始的双向迭代器，{{Jref java.util.LinkedList#descendingIterator}} 提供从尾到头的逆序迭代器，两者都是 fail-fast 的。

使用时要记住：需要频繁按下标读写、且以读操作为主的场景，`ArrayList` 通常更合适；需要在两端频繁插入或删除，或者需要队列、栈语义（`Deque`）时，`LinkedList` 才能发挥优势。多线程并发修改时，要么在外部同步，要么使用线程安全的集合实现。

**同一个 `LinkedList` 对象既能作为 `List` 按索引插入，也能作为 `Deque` 操作两端**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#class-overview -->
```java
LinkedList<String> both = new LinkedList<String>(Arrays.asList("甲", "乙"));
List<String> asList = both;
asList.add(1, "插队");
System.out.println("通过 List 接口按索引插入: " + both);
// => 通过 List 接口按索引插入: [甲, 插队, 乙]
Deque<String> asDeque = both;
asDeque.addFirst("头");
asDeque.offerLast("尾");
System.out.println("通过 Deque 接口操作两端: " + both);
// => 通过 Deque 接口操作两端: [头, 甲, 插队, 乙, 尾]
System.out.println("按索引 get(2): " + both.get(2) + "，peekFirst(): " + both.peekFirst());
// => 按索引 get(2): 插队，peekFirst(): 头
```
<!-- /doctest -->

{{Members java.util.LinkedList}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.util.LinkedList}}

{{MemberCompat java.util.LinkedList}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`ArrayList`](../ArrayList/index.md)：数组实现的列表，随机访问更快
- [`Vector`](../Vector/index.md)：带同步的列表实现
- [`Collections`](../Collections/index.md)：提供 `synchronizedList` 等包装方法
- [`Deque`](../../util/Deque/index.md)：`LinkedList` 实现的接口之一
