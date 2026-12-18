---
title: remove()
compat: java.util.LinkedList#remove
---

# remove()

```java
public E remove()
public boolean remove(Object object)
public E remove(int index)
```

## 描述

`LinkedList` 的 `remove` 有三个重载：无参版移除并返回列表头部（队列出队）；`remove(Object)` 按值删除第一次出现的元素；`remove(int)` 按下标删除并返回被删元素。

三个重载的语义分别是：

- **`remove()`**：检索并移除列表的头部（第一个元素），等价于 `removeFirst()`。列表为空时抛 `NoSuchElementException`。它实现的是 `Queue.remove` 的语义，与 `poll()` 的区别正是空列表时抛异常而不是返回 `null`。
- **`remove(Object object)`**：删除指定元素在本列表中**第一次**出现的位置；如果列表不包含该元素，列表保持不变。更精确地说，删除满足 `object == null ? get(i) == null : object.equals(get(i))` 的最小下标 `i` 处的元素。只要列表包含该元素就返回 `true`（等价于调用后列表发生了变化）。
- **`remove(int index)`**：删除指定下标处的元素，并把其后的所有元素向左移动（下标减一），返回被删除的那个元素。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从列表中删除的元素（若存在）。按 <code>equals</code> 比较，参数为 <code>null</code> 时匹配列表中的 <code>null</code> 元素。</dd>
<dt><code>index</code></dt>
<dd>要删除的元素的下标，有效范围是 0 到 size() - 1。</dd>
</dl>

## 返回值

- **`remove()`**：返回被移除的列表头部元素。
- **`remove(Object object)`**：列表原本包含指定元素时返回 `true`，否则返回 `false`。
- **`remove(int index)`**：返回原先位于指定下标处的元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `remove()` 时列表为空 | `NoSuchElementException` |
| `remove(int index)` 时下标越界（`index < 0` 或 `index >= size()`） | `IndexOutOfBoundsException` |

## 示例

**无参：移除并返回头部**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-noarg -->
```java
LinkedList<String> queue2 = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("remove() = " + queue2.remove());
// => remove() = a
System.out.println("移除后 = " + queue2);
// => 移除后 = [b, c]
```
<!-- /doctest -->

列表为空时：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-noarg-empty -->
```java
LinkedList<String> emptyQueue = new LinkedList<>();
try {
    emptyQueue.remove();
} catch (NoSuchElementException e) {
    System.out.println("空队列 remove() -> " + e.getClass().getName());
// => 空队列 remove() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

**按值删除：只删第一次出现**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-object -->
```java
LinkedList<String> list3 = new LinkedList<>(Arrays.asList("a", "b", "a"));
System.out.println("remove(\"a\") = " + list3.remove("a"));
// => remove("a") = true
System.out.println("移除第一个 a 后 = " + list3);
// => 移除第一个 a 后 = [b, a]
System.out.println("remove(\"x\") = " + list3.remove("x"));
// => remove("x") = false
System.out.println("不存在时列表不变 = " + list3);
// => 不存在时列表不变 = [b, a]
```
<!-- /doctest -->

元素为 `null` 时也能删：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-null -->
```java
LinkedList<String> withNull = new LinkedList<>(Arrays.asList("a", null, "b"));
System.out.println("remove((Object) null) = " + withNull.remove((Object) null));
// => remove((Object) null) = true
System.out.println("移除 null 后 = " + withNull);
// => 移除 null 后 = [a, b]
```
<!-- /doctest -->

**按下标删除：返回被删元素，后续元素左移**

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-index -->
```java
LinkedList<String> list4 = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("remove(1) = " + list4.remove(1));
// => remove(1) = b
System.out.println("移除后 = " + list4);
// => 移除后 = [a, c]
System.out.println("remove(0) = " + list4.remove(0));
// => remove(0) = a
System.out.println("移除后 = " + list4);
// => 移除后 = [c]
```
<!-- /doctest -->

下标越界：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#remove-index-oob -->
```java
LinkedList<String> list5 = new LinkedList<>(Arrays.asList("a", "b"));
try {
    list5.remove(2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("remove(2) -> " + e.getClass().getName() + ": " + e.getMessage());
// => remove(2) -> java.lang.IndexOutOfBoundsException: Index: 2, Size: 2
}
try {
    list5.remove(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("remove(-1) -> " + e.getClass().getName() + ": " + e.getMessage());
// => remove(-1) -> java.lang.IndexOutOfBoundsException: Index: -1, Size: 2
}
System.out.println("列表未变 = " + list5);
// => 列表未变 = [a, b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#remove, java.util.LinkedList#remove-Object, java.util.LinkedList#remove-int}}

## 参见

- {{Jref java.util.LinkedList#poll}}：空列表时返回 `null` 的出队操作
- {{Jref java.util.LinkedList#removeFirst}}：无参 `remove()` 等价的内部实现
- {{Jref java.util.LinkedList#removeFirstOccurrence}}：按值删除第一次出现的元素
- {{Jref java.util.LinkedList#removeLastOccurrence}}：按值删除最后一次出现的元素
- [`LinkedList`](../index.md) —— 这个类型的全部成员
