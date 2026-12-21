---
title: add()
compat: java.util.LinkedList#add
---

# add()

```java
public boolean add(E element)
public void add(int index, E element)
```

## 描述

`LinkedList.add` 有两个重载：`add(E)` 把元素追加到链表末尾，等价于 `addLast(E)`；`add(int, E)` 把元素插入指定下标，原位置及其后的元素整体右移一位（下标各加一）。

链表允许重复元素，也允许 `null`。按索引插入时需要从头或尾走到插入位置，代价与下标到较近一端的距离成正比；`index` 等于 `size()` 时等同于追加到末尾。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到末尾或插入到指定位置的元素，允许为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>插入位置的下标，合法范围是 <code>0</code> 到 <code>size()</code>（含两端）。</dd>
</dl>

## 返回值

- `add(E)`：返回 `boolean`，按 `Collection.add` 的约定，链表因这次调用发生变化时返回 `true`；`LinkedList` 允许重复元素，所以每次追加都返回 `true`。
- `add(int, E)`：没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `add(int, E)` 的 `index < 0` 或 `index > size()` | `IndexOutOfBoundsException`，消息形如 `Index: 5, Size: 2` |

## 示例

**追加到末尾：返回 `true`，允许重复元素与 `null`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#add-append -->
```java
LinkedList<String> list = new LinkedList<String>();
System.out.println("add(甲) 返回: " + list.add("甲"));
// => add(甲) 返回: true
list.add("乙");
list.add(null);
System.out.println("连续 add 后: " + list);
// => 连续 add 后: [甲, 乙, null]
```
<!-- /doctest -->

**按索引插入：原位置及之后的元素右移**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#add-at -->
```java
LinkedList<String> at = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
at.add(1, "插队");
System.out.println("插到下标 1: " + at);
// => 插到下标 1: [甲, 插队, 乙, 丙]
at.add(at.size(), "末尾");
System.out.println("插到 size 位置: " + at);
// => 插到 size 位置: [甲, 插队, 乙, 丙, 末尾]
```
<!-- /doctest -->

**索引越界：抛出 `IndexOutOfBoundsException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#add-out-of-bounds -->
```java
LinkedList<String> small = new LinkedList<String>(Arrays.asList("甲", "乙"));
try {
    small.add(5, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("index > size: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => index > size: IndexOutOfBoundsException，消息: Index: 5, Size: 2
}
try {
    small.add(-1, "负数");
} catch (IndexOutOfBoundsException e) {
    System.out.println("index < 0: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => index < 0: IndexOutOfBoundsException，消息: Index: -1, Size: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#add-T, java.util.LinkedList#add-int-T}}

## 参见

- {{Jref java.util.LinkedList#addFirst}}：在链表头部插入
- {{Jref java.util.LinkedList#addLast}}：在链表尾部追加
- {{Jref java.util.LinkedList#offer}}：队列风格的尾部追加
- {{Jref java.util.LinkedList#set}}：替换指定位置的元素
- [`LinkedList`](../index.md)：这个类型的全部成员
