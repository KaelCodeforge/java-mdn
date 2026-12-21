---
title: listIterator()
compat: java.util.AbstractSequentialList#listIterator
---

# listIterator()

```java
public abstract ListIterator<E> listIterator(int index)
```

## 描述

返回从指定位置开始的列表迭代器（双向遍历）。这是 `AbstractSequentialList` 中唯一的**抽象**方法：继承它的列表必须实现 `listIterator(int)`（通常还有 `size()`），其余位置访问方法都由这个迭代器驱动。由于方法声明为 `abstract`，这里没有默认实现，返回何种迭代器完全由子类决定：

- 不要求顺序之外的能力时，迭代器至少要实现 `hasNext`、`next`、`hasPrevious`、`previous`、`nextIndex`、`previousIndex`，此时列表是只读的；
- 若还要支持修改，需在迭代器上实现 `set`；若要支持增删元素，还要实现 `add` 和 `remove`，否则基类的 [`set`](../set/index.md) / [`add`](../add/index.md) / [`addAll`](../addAll/index.md) / [`remove`](../remove/index.md) 会抛出 `UnsupportedOperationException`。

基类的 `iterator()` 调用的无参 `listIterator()` 最终也落到这个带下标的方法上（即 `listIterator(0)`）。此外，基类会把本方法返回的迭代器抛出的 `NoSuchElementException` 转换为 `IndexOutOfBoundsException`，所以实现时最好让越界调用在 `listIterator(index)` 阶段就抛出 `IndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>第一次调用 <code>next()</code> 时返回的元素下标。初始状态下调用 <code>previous()</code> 返回的是下标 <code>index - 1</code> 处的元素。<code>index</code> 的合法范围是 <code>0</code> 到 <code>size()</code>（含 <code>size()</code>，此时迭代器位于列表末尾）。</dd>
</dl>

## 返回值

返回从 `index` 位置开始的 `ListIterator<E>`，此时 `nextIndex()` 为 `index`、`previousIndex()` 为 `index - 1`。返回的迭代器由子类决定。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

这个异常由子类实现按 `List.listIterator(int)` 的约定抛出；`AbstractSequentialList` 的各默认方法会把 `index` 原样传进来。

## 示例

**从中间位置开始、反向遍历与越界**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#listIterator-position -->
```java
SeqList<String> liList = modifiable("甲", "乙", "丙");
ListIterator<String> li = liList.listIterator(1);
System.out.println("初始 nextIndex = " + li.nextIndex() + "，previousIndex = " + li.previousIndex());
// => 初始 nextIndex = 1，previousIndex = 0
System.out.println("next() = " + li.next());
// => next() = 乙
System.out.println("previous() = " + li.previous());
// => previous() = 乙
System.out.println("hasPrevious = " + li.hasPrevious() + "，hasNext = " + li.hasNext());
// => hasPrevious = true，hasNext = true
ListIterator<String> atEnd = liList.listIterator(liList.size());
System.out.println("末尾迭代器 hasNext = " + atEnd.hasNext() + "，previous() = " + atEnd.previous());
// => 末尾迭代器 hasNext = false，previous() = 丙
try {
    liList.listIterator(4);
} catch (IndexOutOfBoundsException e) {
    System.out.println("listIterator(4) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => listIterator(4) 抛: IndexOutOfBoundsException，消息: Index: 4, Size: 3
}
```
<!-- /doctest -->

`listIterator(1)` 初始 `nextIndex` 为 1、`previousIndex` 为 0，所以第一次 `next()` 返回下标 1 的元素；接下来 `previous()` 又回到同一个位置。`listIterator(size())` 位于列表末尾，`hasNext()` 为 `false`，但 `previous()` 可以取出最后一个元素。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#listIterator}}

## 参见

- {{Jref java.util.AbstractSequentialList#iterator}} ：默认实现直接返回列表迭代器
- {{Jref java.util.AbstractSequentialList#get}} ：依赖 `listIterator(index)` 的取值方法
- {{Jref java.util.AbstractSequentialList#add}} ：依赖迭代器 `add` 的插入方法
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
