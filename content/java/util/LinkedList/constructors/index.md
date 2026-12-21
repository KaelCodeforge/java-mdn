---
title: LinkedList(...)
compat: java.util.LinkedList#constructors
---

# LinkedList(...)

```java
public LinkedList()
public LinkedList(java.util.Collection<? extends E> collection)
```

## 描述

`LinkedList` 有两个构造器：无参构造器创建一个空链表；带 `Collection` 参数的构造器按集合迭代器返回的顺序，把给定集合的全部元素依次加入新链表。

无参构造器创建的列表可以立即使用。带参数的构造器相当于先把元素逐个追加进空表；它只是复制元素引用，不会持有原集合，构造完成后再修改原集合不会影响新链表。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要放入新链表的元素集合，不能为 <code>null</code>。链表中的初试顺序与集合迭代器返回元素的顺序一致。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |

## 示例

**无参构造器：得到空链表**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#constructors-empty -->
```java
LinkedList<String> empty = new LinkedList<String>();
System.out.println("空构造: " + empty + "，size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
// => 空构造: []，size=0，isEmpty=true
```
<!-- /doctest -->

**从集合构造：复制元素，之后修改原集合不影响新链表**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#constructors-collection -->
```java
List<String> source = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
LinkedList<String> copied = new LinkedList<String>(source);
source.set(0, "改");
System.out.println("从集合构造: " + copied + "，之后修改原集合不影响它");
// => 从集合构造: [甲, 乙, 丙]，之后修改原集合不影响它
```
<!-- /doctest -->

**传入 `null` 集合：抛出 `NullPointerException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#constructors-null -->
```java
try {
    new LinkedList<String>(null);
} catch (NullPointerException e) {
    System.out.println("构造传入 null 集合: " + e.getClass().getSimpleName());
// => 构造传入 null 集合: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#LinkedList, java.util.LinkedList#LinkedList-Collection}}

## 参见

- {{Jref java.util.LinkedList#add-T}}：逐个追加元素
- {{Jref java.util.LinkedList#addAll-Collection}}：一次追加整个集合
- {{Jref java.util.LinkedList#clone}}：浅拷贝一份链表
- [`LinkedList`](../index.md)：这个类型的全部成员
