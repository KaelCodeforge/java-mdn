---
title: AbstractSequentialList
compat: java.util.AbstractSequentialList
---

# AbstractSequentialList

**`AbstractSequentialList`** 是 `List` 接口的顺序访问骨架实现：底层数据是链表这类「顺序访问」存储时，继承它只需要实现 `listIterator(int)` 与 `size()`，其余位置访问方法就都自动可用。

## 描述

这个类为 `List` 接口提供骨架实现，目的是尽量减少实现一个由「顺序访问」数据存储（例如链表）支撑的 `List` 的工作量。对于随机访问数据（例如数组），应优先使用 [`AbstractList`](../AbstractList/index.md) 而不是这个类。

```java
public abstract class AbstractSequentialList<E> extends java.util.AbstractList<E>
```

它与 `AbstractList` 正好相反：`AbstractList` 让你实现 `get(int)` 之后用它在上面建迭代器，而 `AbstractSequentialList` 把「随机访问」方法（`get(int index)`、`set(int index, E element)`、`add(int index, E element)` 和 `remove(int index)`）建在列表的列表迭代器之上，而不是反过来。

要写一个列表，程序员只需继承这个类并提供 [`listIterator(int)`](./listIterator/index.md) 和 `size()` 两个方法的实现：

| 列表能力 | 列表迭代器需要实现的方法 |
|---|---|
| 不可修改的列表 | `hasNext`、`next`、`hasPrevious`、`previous`、`index`（即 `nextIndex` / `previousIndex`） |
| 可修改的列表 | 在上述基础上再实现 [`set`](./set/index.md) |
| 长度可变的列表 | 在上述基础上再实现 `remove` 和 `add` |

各位置访问方法的默认实现都是「先拿 `listIterator(index)`，再调用迭代器上的对应操作」：

| 方法 | 默认实现做了什么 |
|---|---|
| {{Jref java.util.AbstractSequentialList#get}} | `listIterator(index).next()`；捕获到 `NoSuchElementException` 时改抛 `IndexOutOfBoundsException` |
| {{Jref java.util.AbstractSequentialList#set}} | `next()` 取出旧值，再调用迭代器的 `set(element)` |
| {{Jref java.util.AbstractSequentialList#add}} | 调用列表迭代器的 `add(element)` |
| {{Jref java.util.AbstractSequentialList#remove}} | `next()` 取出该元素，再调用迭代器的 `remove()` |
| {{Jref java.util.AbstractSequentialList#addAll}} | 在 `listIterator(index)` 上逐个 `add`，每加一个就用 `next()` 跳过它 |
| {{Jref java.util.AbstractSequentialList#iterator}} | 直接返回 [`listIterator()`](./listIterator/index.md) |

因此，如果子类的列表迭代器没有实现 `add` / `set` / `remove`，对应方法就会抛出 `UnsupportedOperationException`；这也正是「只读列表」只需提供只读迭代器的原因。

和实现 [`Collection`](../Collection/index.md) 接口的一般建议一样，程序员通常还应提供两个构造器：一个是无参（void）构造器，一个是接收集合参数的构造器。这个类是 Java Collections Framework 的一员。

## 示例

只实现 `listIterator(int)` 与 `size()`，`get` / `set` / `add` / `remove` 就都从基类继承而来：

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#seq-overview -->
```java
SeqList<String> overview = modifiable("甲", "乙", "丙");
System.out.println("初始内容: " + overview + "，size() = " + overview.size());
// => 初始内容: [甲, 乙, 丙]，size() = 3
System.out.println("get(1) = " + overview.get(1));
// => get(1) = 乙
overview.add(1, "插队");
System.out.println("add(1, 插队) 后: " + overview);
// => add(1, 插队) 后: [甲, 插队, 乙, 丙]
overview.set(0, "首");
System.out.println("set(0, 首) 后: " + overview);
// => set(0, 首) 后: [首, 插队, 乙, 丙]
System.out.println("remove(2) 返回: " + overview.remove(2) + "，剩余: " + overview);
// => remove(2) 返回: 乙，剩余: [首, 插队, 丙]
```
<!-- /doctest -->

这里的 `SeqList` 用 `LinkedList` 做底层存储，`listIterator(int)` 直接返回底层列表的迭代器。下面这个只读版本则把迭代器包了一层，让 `add` / `set` / `remove` 抛出 `UnsupportedOperationException`，基类的修改方法也随之失效。

{{Members java.util.AbstractSequentialList}}

## 版本兼容性

{{Compat java.util.AbstractSequentialList}}

{{MemberCompat java.util.AbstractSequentialList}}

## 参见

- [`java.util`](../index.md) ：本包全部类型
- [`AbstractList`](../AbstractList/index.md) ：随机访问（数组）数据的骨架实现；它的 `get` 由子类实现，其余方法建在 `get` 之上
- [`List`](../List/index.md) ：这个类要实现的接口
- [`ListIterator`](../ListIterator/index.md) ：顺序访问的真正入口，子类必须返回它的实现
