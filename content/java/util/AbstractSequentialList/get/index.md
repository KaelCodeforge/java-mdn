---
title: get()
compat: java.util.AbstractSequentialList#get
---

# get()

```java
public E get(int index)
```

## 描述

返回列表中指定位置的元素。

本实现先用 `listIterator(index)` 取得指向该位置元素的列表迭代器，再用 `ListIterator.next` 取出该元素并返回。因为底层是顺序访问存储，取第 `index` 个元素需要让迭代器从头走到该位置，耗时随 `index` 线性增长。

实现内部写的是 `listIterator(index).next()`：如果迭代器在这时抛出 `NoSuchElementException`（例如 `index == size()`，取不到元素），本实现捕获它并改抛 `IndexOutOfBoundsException`，消息为 `Index: ` 加下标。若 `listIterator(index)` 自己发现下标越界，它抛出的 `IndexOutOfBoundsException` 会原样传出。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回元素的下标，从 0 开始，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回下标 `index` 处的元素，类型为泛型参数 `E`。返回的是列表里存放的那个元素引用本身，不会复制或包装。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

`index < 0`（或超出迭代器范围）通常由 `listIterator(index)` 抛出；`index == size()` 时迭代器合法但没有下一个元素，`next()` 的 `NoSuchElementException` 会被本实现转换成 `IndexOutOfBoundsException`。

## 示例

**按下标取值与越界**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#get-delegate -->
```java
SeqList<String> getList = modifiable("甲", "乙", "丙");
System.out.println("get(0) = " + getList.get(0));
// => get(0) = 甲
System.out.println("get(size() - 1) = " + getList.get(getList.size() - 1));
// => get(size() - 1) = 丙
try {
    getList.get(3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(size()) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => get(size()) 抛: IndexOutOfBoundsException，消息: Index: 3
}
try {
    getList.get(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(-1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => get(-1) 抛: IndexOutOfBoundsException，消息: Index: -1, Size: 3
}
SeqList<String> fixedGet = readOnly("甲", "乙");
System.out.println("只读列表也能 get: " + fixedGet.get(1));
// => 只读列表也能 get: 乙
```
<!-- /doctest -->

`get` 只读不写，所以只读列表也能正常调用；注意 `get(size())` 的消息是 `Index: 3`（由本实现转换而来），而 `get(-1)` 的消息来自迭代器实现，形如 `Index: -1, Size: 3`。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#get}}

## 参见

- {{Jref java.util.AbstractSequentialList#set}} ：用新元素替换指定位置的元素
- {{Jref java.util.AbstractSequentialList#listIterator}} ：`get` 的默认实现所依赖的抽象方法
- {{Jref java.util.AbstractSequentialList#iterator}} ：需要遍历时用迭代器，比反复 `get(i)` 更高效
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
