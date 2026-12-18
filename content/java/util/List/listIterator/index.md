---
title: listIterator()
compat: java.util.List#listIterator
---

# listIterator()

`List` 的 **`listIterator`** 返回列表的双向迭代器：除了普通迭代器的正向遍历，还能往回走，并支持在遍历过程中替换（`set`）、插入（`add`）和删除（`remove`）元素。带 `index` 的重载让迭代器从指定位置开始。

```java
public abstract ListIterator<E> listIterator()
public abstract ListIterator<E> listIterator(int index)
```

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd><code>listIterator(int)</code> 的起始位置：第一次调用 <code>next()</code> 返回的就是这个下标处的元素；第一次调用 <code>previous()</code> 返回的则是下标 <code>index - 1</code> 处的元素。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`：按列表顺序访问元素的列表迭代器。无参版本从下标 `0` 开始；带 `index` 的版本从指定位置开始。每次调用都会返回一个新的迭代器。

## 说明

`listIterator(int index)` 的 `index` 合法范围是 `0` 到 `size()`（含两端）：`index == size()` 时迭代器位于末尾，`hasNext()` 为 `false`，但它可以从后往前遍历整个列表。`listIterator()` 等价于 `listIterator(0)`。

使用 `ListIterator` 遍历时，`set`、`add`、`remove` 操作的是迭代器的当前位置，不会像列表自身的方法那样导致迭代器失效（前提是通过迭代器做修改）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `listIterator(int)`：`index` 越界（`index < 0 || index > size()`） | `IndexOutOfBoundsException` |

## 示例

**双向遍历与 set**

<!-- doctest java/util/List/ListMembersJob048.java#listIterator-basic -->
```java
List<String> liList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
ListIterator<String> li = liList.listIterator();
StringBuilder forward = new StringBuilder();
while (li.hasNext()) {
    forward.append(li.next());
}
System.out.println("正向 next() -> " + forward);
// => 正向 next() -> abc
StringBuilder backward = new StringBuilder();
while (li.hasPrevious()) {
    backward.append(li.previous());
}
System.out.println("反向 previous() -> " + backward);
// => 反向 previous() -> cba
li.next();
li.set("A");
System.out.println("回到开头 set(\"A\") 后 -> " + liList);
// => 回到开头 set("A") 后 -> [A, b, c]
```
<!-- /doctest -->

**遍历中 add 与 remove**

<!-- doctest java/util/List/ListMembersJob048.java#listIterator-modify -->
```java
List<String> modifyList = new ArrayList<String>(Arrays.asList("a", "c"));
ListIterator<String> modifyIt = modifyList.listIterator();
modifyIt.next();
modifyIt.add("b");
System.out.println("next() 后 add(\"b\") -> " + modifyList + "，cursor 之后的 next() -> " + modifyIt.next());
// => next() 后 add("b") -> [a, b, c]，cursor 之后的 next() -> c
modifyIt.remove();
System.out.println("紧接着 remove() 删掉刚跳过的 c -> " + modifyList);
// => 紧接着 remove() 删掉刚跳过的 c -> [a, b]
```
<!-- /doctest -->

**从指定下标开始**

<!-- doctest java/util/List/ListMembersJob048.java#listIterator-index -->
```java
List<String> idxList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
ListIterator<String> fromOne = idxList.listIterator(1);
System.out.println("listIterator(1).next() -> " + fromOne.next());
// => listIterator(1).next() -> b
System.out.println("再 previous() -> " + fromOne.previous());
// => 再 previous() -> b
ListIterator<String> atEnd = idxList.listIterator(idxList.size());
System.out.println("listIterator(size()).hasNext() -> " + atEnd.hasNext() + "，previous() -> " + atEnd.previous());
// => listIterator(size()).hasNext() -> false，previous() -> c
```
<!-- /doctest -->

**起始下标越界**

<!-- doctest java/util/List/ListMembersJob048.java#listIterator-out-of-bounds -->
```java
List<String> liErr = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    liErr.listIterator(3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("listIterator(3) -> " + ex.getClass().getSimpleName());
// => listIterator(3) -> IndexOutOfBoundsException
}
try {
    liErr.listIterator(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("listIterator(-1) -> " + ex.getClass().getSimpleName());
// => listIterator(-1) -> IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#listIterator, java.util.List#listIterator-int}}

## 参见

- {{Jref java.util.List#iterator}} —— 只进不退的普通迭代器
- {{Jref java.util.List#listIterator-int}} —— 从指定位置开始的列表迭代器
- [`java.util.ListIterator`](../ListIterator/index.md) —— 双向迭代器接口的完整定义
- [`List`](../index.md) —— 这个类型的全部成员
