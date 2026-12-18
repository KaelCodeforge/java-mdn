---
title: iterator()
compat: java.util.Vector#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

返回一个按正确顺序（下标从 `0` 到 `size() - 1`）遍历此 `Vector` 元素的迭代器。

返回的迭代器是 **fail-fast** 的：创建之后如果向量被结构修改（除了调用迭代器自身的 `remove()`），继续调用 `next()` 会抛出 `ConcurrentModificationException`，而不是给出不确定的结果。它支持 `hasNext()`、`next()` 和 `remove()`，但不支持 `add` / `set` 等位置操作；需要这些操作时改用 `listIterator()`。

| 情况 | 行为 |
|---|---|
| 正常遍历 | 按向量当前顺序依次返回元素 |
| 调用迭代器 `remove()` | 删除上一个 `next()` 返回的元素 |
| 遍历期间向量被外部结构修改 | 下一次 `next()` 抛 `ConcurrentModificationException` |

## 返回值

返回 `Iterator<E>`，每次调用都新建一个从第一个元素之前的游标开始的迭代器。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#iterator-basic -->
```java
Vector<String> v3 = new Vector<>(Arrays.asList("one", "two", "three"));
Iterator<String> it = v3.iterator();
StringBuilder sb = new StringBuilder();
while (it.hasNext()) {
    sb.append(it.next()).append(' ');
}
System.out.println("顺序遍历: " + sb.toString().trim());
// => 顺序遍历: one two three
it = v3.iterator();
it.next();
it.remove();
System.out.println("迭代器 remove 后: " + v3);
// => 迭代器 remove 后: [two, three]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#iterator-fail-fast -->
```java
Iterator<String> bad = v3.iterator();
v3.add("four");
try {
    bad.next();
} catch (java.util.ConcurrentModificationException e) {
    System.out.println("结构修改后迭代: " + e.getClass().getSimpleName());
// => 结构修改后迭代: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#iterator}}

## 参见

- {{Jref java.util.Vector#listIterator}} —— 支持双向移动、替换和插入的列表迭代器
- {{Jref java.util.Vector#forEach}} —— 只读遍历的函数式写法
- {{Jref java.util.Vector#spliterator}} —— 并行遍历用的分割迭代器
- [`Vector`](../index.md) —— 这个类型的全部成员
