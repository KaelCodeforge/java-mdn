---
title: listIterator()
compat: java.util.Vector#listIterator
---

# listIterator()

```java
public ListIterator<E> listIterator()
public ListIterator<E> listIterator(int index)
```

## 描述

返回一个列表迭代器，可沿两个方向遍历 `Vector`，并能在遍历中替换、插入或删除元素。

无参重载从下标 `0` 开始；带 `index` 的重载从指定位置开始：初始调用 `next()` 返回的正是下标 `index` 处的元素，而初始调用 `previous()` 返回的是下标 `index - 1` 处的元素。返回的列表迭代器是 fail-fast 的，遍历期间若向量被外部结构修改会抛 `ConcurrentModificationException`。通过迭代器的 `set`、`add`、`remove` 修改元素时，修改直接落在底层的 `Vector` 上。迭代器支持 `hasNext` / `next` / `hasPrevious` / `previous` / `nextIndex` / `previousIndex` / `set` / `add` / `remove`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>第一个 <code>next()</code> 返回元素的下标，取值范围为 <code>0</code> 到 <code>size()</code>（含）。无参重载相当于传入 <code>0</code>。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`。每次调用都会新建一个独立的迭代器，游标停在 `index` 之前（首次调用 `previous()` 会拿到 `index - 1` 的元素）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带 `index` 的重载中 `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

注意合法上界是 `size()`，因为游标也允许停在最后一个元素之后。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#listIterator-basic -->
```java
Vector<String> v6 = new Vector<>(Arrays.asList("a", "b", "c"));
ListIterator<String> li = v6.listIterator();
li.next();
li.set("A");
li.add("b2");
System.out.println("set 与 add 后: " + v6);
// => set 与 add 后: [A, b2, b, c]
System.out.println("反向: " + li.previous() + ", " + li.previous());
// => 反向: b2, A
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#listIterator-index -->
```java
Vector<String> v7 = new Vector<>(Arrays.asList("x", "y", "z"));
ListIterator<String> fromOne = v7.listIterator(1);
System.out.println("初始 previous 返回下标 0: " + fromOne.previous());
// => 初始 previous 返回下标 0: x
System.out.println("接着 next 返回: " + fromOne.next() + "、" + fromOne.next());
// => 接着 next 返回: x、y
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#listIterator-index-out-of-range -->
```java
try {
    v7.listIterator(10);
} catch (IndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: IndexOutOfBoundsException -> Index: 10
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#listIterator, java.util.Vector#listIterator-int}}

## 参见

- {{Jref java.util.Vector#iterator}} —— 只前进、只读为主的普通迭代器
- {{Jref java.util.Vector#removeIf}} —— 按条件批量删除的简化写法
- [`Vector`](../index.md) —— 这个类型的全部成员
