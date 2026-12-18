---
title: addAll()
compat: java.util.LinkedList#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 描述

`LinkedList.addAll` 有两个重载：`addAll(Collection)` 把指定集合的全部元素按迭代器返回的顺序追加到链表末尾；`addAll(int, Collection)` 从指定下标开始插入，原位置及其后的元素整体右移，新元素保持集合迭代器的顺序。

如果操作进行期间指定的集合被修改，行为未定义；当传入的集合就是本链表自身且非空时就会发生这种情况，调用时应当避免自我追加。两个重载都要遍历集合，因此添加时间与要加入的元素个数成正比。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要加入链表的元素集合，不能为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>插入第一个新元素的下标，合法范围是 <code>0</code> 到 <code>size()</code>（含两端）。</dd>
</dl>

## 返回值

返回 `boolean`：链表因这次调用而发生变化（也就是集合非空、确实加入了元素）时返回 `true`；集合为空时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的集合为 `null` | `NullPointerException` |
| `addAll(int, Collection)` 的 `index < 0` 或 `index > size()` | `IndexOutOfBoundsException`，消息形如 `Index: 3, Size: 2` |

## 示例

**追加整个集合；空集合返回 `false`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#addAll-append -->
```java
LinkedList<String> target = new LinkedList<String>(Arrays.asList("甲"));
System.out.println("addAll([乙, 丙]) 返回: " + target.addAll(Arrays.asList("乙", "丙")) + "，内容: " + target);
// => addAll([乙, 丙]) 返回: true，内容: [甲, 乙, 丙]
System.out.println("addAll(空集合) 返回: " + target.addAll(new ArrayList<String>()) + "，内容: " + target);
// => addAll(空集合) 返回: false，内容: [甲, 乙, 丙]
```
<!-- /doctest -->

**从指定下标插入整个集合**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#addAll-at -->
```java
LinkedList<String> inserted = new LinkedList<String>(Arrays.asList("甲", "丁"));
System.out.println("从下标 1 插入 [乙, 丙] 返回: " + inserted.addAll(1, Arrays.asList("乙", "丙")));
// => 从下标 1 插入 [乙, 丙] 返回: true
System.out.println("插入后: " + inserted);
// => 插入后: [甲, 乙, 丙, 丁]
```
<!-- /doctest -->

**集合为 `null`：两个重载都抛出 `NullPointerException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#addAll-null -->
```java
LinkedList<String> nullTarget = new LinkedList<String>();
try {
    nullTarget.addAll(null);
} catch (NullPointerException e) {
    System.out.println("addAll(null): " + e.getClass().getSimpleName());
// => addAll(null): NullPointerException
}
try {
    nullTarget.addAll(0, null);
} catch (NullPointerException e) {
    System.out.println("addAll(0, null): " + e.getClass().getSimpleName());
// => addAll(0, null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#addAll-Collection, java.util.LinkedList#addAll-int-Collection}}

## 参见

- {{Jref java.util.LinkedList#add-T}}：逐个添加元素
- {{Jref java.util.LinkedList#addFirst}}：在头部添加单个元素
- {{Jref java.util.LinkedList#addLast}}：在尾部添加单个元素
- [`LinkedList`](../index.md)：这个类型的全部成员
