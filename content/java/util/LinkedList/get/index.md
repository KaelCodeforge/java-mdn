---
title: get()
compat: java.util.LinkedList#get
---

# get()

```java
public E get(int index)
```

## 描述

`LinkedList.get` 返回链表中指定下标处的元素。索引访问会从链表头或链表尾开始遍历，选择离指定下标较近的一端，因此越靠近两端的下标访问越快。

由于底层是双向链表，按下标随机访问的代价与下标到较近一端的距离成正比，不像数组那样是常数时间。需要顺序遍历全部元素时应使用迭代器或 for-each，而不是对每个下标调用 `get`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回的元素的下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：链表中该下标处的元素（允许为 `null`）。下标越界时不会返回 `null`，而是抛出 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException`，消息形如 `Index: 1, Size: 1` |

## 示例

**按索引读取元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#get -->
```java
LinkedList<String> indexed = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("get(0): " + indexed.get(0) + "，get(2): " + indexed.get(2));
// => get(0): 甲，get(2): 丙
```
<!-- /doctest -->

**索引越界：抛出 `IndexOutOfBoundsException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#get-out-of-bounds -->
```java
LinkedList<String> one = new LinkedList<String>(Arrays.asList("甲"));
try {
    one.get(1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => get(1) 越界: IndexOutOfBoundsException，消息: Index: 1, Size: 1
}
try {
    one.get(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(-1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => get(-1) 越界: IndexOutOfBoundsException，消息: Index: -1, Size: 1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#get}}

## 参见

- {{Jref java.util.LinkedList#getFirst}}：读取第一个元素
- {{Jref java.util.LinkedList#getLast}}：读取最后一个元素
- {{Jref java.util.LinkedList#listIterator}}：从指定位置开始顺序遍历
- {{Jref java.util.LinkedList#set}}：替换指定位置的元素
- [`LinkedList`](../index.md)：这个类型的全部成员
