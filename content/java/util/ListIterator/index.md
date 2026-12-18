---
title: ListIterator
compat: java.util.ListIterator
---

# ListIterator

**`ListIterator`** 是列表专用的**双向迭代器**：既能往后走也能往回走，能在遍历过程中就地替换、增加、删除元素，还能随时获知当前游标在列表中的位置。

## 描述

```java
public interface ListIterator<E> extends java.util.Iterator<E>
```

普通 `Iterator` 只能单向向前遍历并删除。`ListIterator` 在 `Iterator` 的基础上增加了反向遍历（{{Jref java.util.ListIterator#previous}}、{{Jref java.util.ListIterator#hasPrevious}}）、游标下标查询（{{Jref java.util.ListIterator#nextIndex}}、{{Jref java.util.ListIterator#previousIndex}}）、就地修改（{{Jref java.util.ListIterator#set}}）与插入（{{Jref java.util.ListIterator#add}}）。

它由 {{Jref java.util.List#listIterator}} 提供：不带参数时从列表开头创建，带一个下标参数时从指定位置创建。`ArrayList`、`LinkedList` 等 `List` 实现都支持，但 `Arrays.asList` 或 `Collections.unmodifiableList` 这类固定长度或不可修改的列表只支持读取与 `set`（视实现而定），支撑结构修改的操作会抛 `UnsupportedOperationException`。

### 游标位置

`ListIterator` **没有「当前元素」**：它的**游标位置**永远夹在「下一次 `previous()` 会返回的元素」和「下一次 `next()` 会返回的元素」之间。长度为 `n` 的列表一共有 `n + 1` 个可能的游标位置，用 `^` 标出：

```text
                 Element(0)   Element(1)   Element(2)   ... Element(n-1)
cursor positions:  ^            ^            ^            ^                  ^
```

- 游标在开头时，{{Jref java.util.ListIterator#previousIndex}} 返回 `-1`，没有前一个元素。
- 游标在末尾时，{{Jref java.util.ListIterator#nextIndex}} 返回列表长度 `n`，没有下一个元素。
- 交替调用 {{Jref java.util.ListIterator#next}} 与 {{Jref java.util.ListIterator#previous}} 会反复返回**同一个元素**。

### 修改操作针对的是「最后返回的元素」

注意 {{Jref java.util.ListIterator#remove}} 与 {{Jref java.util.ListIterator#set}} **不是**按游标位置定义的：它们作用于**最近一次调用 `next()` 或 `previous()` 返回的那个元素**。因此：

- 还没调用过 `next()` 或 `previous()` 就 `remove()`、`set()`，会抛 `IllegalStateException`；
- 每次 `next()` / `previous()` 之后 `remove()` 只能调用一次；调用过 `remove()` 或 `add()` 之后，再 `set()` 也会抛 `IllegalStateException`（同理，`remove()` 之后必须再次前进或后退才能再次 `remove()`）；
- {{Jref java.util.ListIterator#add}} 则是把元素插在游标**前面**：插入后下一次 `next()` 返回的仍是原来那个元素，而下一次 `previous()` 会返回刚插入的新元素。

`ListIterator` 是 Java Collections Framework 的成员。

## 成员一览

| 分类 | 成员 | 一句话 |
|---|---|---|
| 向前遍历 | {{Jref java.util.ListIterator#hasNext}} | 后面还有元素吗 |
| | {{Jref java.util.ListIterator#next}} | 返回下一个元素并后移游标 |
| 向后遍历 | {{Jref java.util.ListIterator#hasPrevious}} | 前面还有元素吗 |
| | {{Jref java.util.ListIterator#previous}} | 返回前一个元素并前移游标 |
| 游标位置 | {{Jref java.util.ListIterator#nextIndex}} | 下一次 `next()` 会返回的下标，末尾时为列表长度 |
| | {{Jref java.util.ListIterator#previousIndex}} | 下一次 `previous()` 会返回的下标，开头时为 `-1` |
| 修改 | {{Jref java.util.ListIterator#remove}} | 删除最后返回的元素 |
| | {{Jref java.util.ListIterator#set}} | 替换最后返回的元素 |
| | {{Jref java.util.ListIterator#add}} | 在游标前插入元素 |

## 示例

**双向遍历与游标位置**

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#class-overview -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    System.out.println("初始位置: hasPrevious=" + it.hasPrevious()
            + "，previousIndex=" + it.previousIndex()
            + "，nextIndex=" + it.nextIndex());
// => 初始位置: hasPrevious=false，previousIndex=-1，nextIndex=0
    StringBuilder forward = new StringBuilder();
    while (it.hasNext()) {
        forward.append(it.next());
    }
    System.out.println("向后遍历 -> " + forward);
// => 向后遍历 -> abc
    System.out.println("走到末尾: nextIndex=" + it.nextIndex()
            + "，previousIndex=" + it.previousIndex());
// => 走到末尾: nextIndex=3，previousIndex=2
    StringBuilder backward = new StringBuilder();
    while (it.hasPrevious()) {
        backward.append(it.previous());
    }
    System.out.println("再向前遍历 -> " + backward);
// => 再向前遍历 -> cba
}
```
<!-- /doctest -->

**就地修改列表**

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#set-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    it.next();
    it.set("A");
    System.out.println("next() 后 set(\"A\") -> " + list);
// => next() 后 set("A") -> [A, b, c]
    it.next();
    it.next();
    it.previous();
    it.set("C");
    System.out.println("previous() 后 set(\"C\") -> " + list);
// => previous() 后 set("C") -> [A, b, C]
    ListIterator<String> fresh = letters("a").listIterator();
    try {
        fresh.set("x");
    } catch (IllegalStateException e) {
        System.out.println("没调用 next/previous 就 set() -> " + e.getClass().getSimpleName());
// => 没调用 next/previous 就 set() -> IllegalStateException
    }
    ListIterator<String> afterRemove = letters("a", "b").listIterator();
    afterRemove.next();
    afterRemove.remove();
    try {
        afterRemove.set("x");
    } catch (IllegalStateException e) {
        System.out.println("remove() 后再 set() -> " + e.getClass().getSimpleName());
// => remove() 后再 set() -> IllegalStateException
    }
    List<String> fixed = Collections.unmodifiableList(letters("x"));
    ListIterator<String> fixedIt = fixed.listIterator();
    fixedIt.next();
    try {
        fixedIt.set("y");
    } catch (UnsupportedOperationException e) {
        System.out.println("不可修改列表 set() -> " + e.getClass().getSimpleName());
// => 不可修改列表 set() -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

{{Members java.util.ListIterator}}

## 版本兼容性

{{Compat java.util.ListIterator}}

{{MemberCompat java.util.ListIterator}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Iterator`](../Iterator/index.md) —— 只能单向前进的迭代器
- [`List`](../List/index.md) —— 通过 `listIterator()` 创建 `ListIterator`
- [`List.listIterator`](../List/listIterator/index.md) —— 获取 `ListIterator` 的入口
