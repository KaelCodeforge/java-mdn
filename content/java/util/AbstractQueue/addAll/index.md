---
title: addAll()
compat: java.util.AbstractQueue#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
```

## 描述

把指定集合中的所有元素加入此队列。试图把一个队列 `addAll` 给它自己会导致 `IllegalArgumentException`。如果在操作进行期间指定集合被修改，本次操作的行为未定义。

`AbstractQueue` 的实现遍历指定集合的迭代器，按顺序把每个元素通过 {{Jref java.util.AbstractQueue#add}} 加入此队列。由于 `add` 在失败时抛异常，如果在添加某个元素时遇到运行时异常（尤其是遇到 `null` 元素），在异常抛出时可能只有一部分元素已经成功加入。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要加入此队列的元素的集合。不能为 <code>null</code>；不能是此队列自身；在遍历期间不能被修改。</dd>
</dl>

## 返回值

返回 `boolean`：如果本次调用使此队列发生了变化，返回 `true`；集合为空、没有元素被加入时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定集合中某个元素的类阻止它被加入此队列 | `ClassCastException` |
| 指定集合包含 `null` 元素且此队列不允许 `null` 元素，或指定集合本身为 `null` | `NullPointerException` |
| 指定集合中某个元素的属性阻止它被加入此队列，或指定集合就是此队列自身 | `IllegalArgumentException` |
| 由于插入限制，此刻无法把全部元素加入 | `IllegalStateException` |

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#addAll -->
```java
BoundedQueue<String> batch = new BoundedQueue<String>(4);
System.out.println("addAll 两个元素: " + batch.addAll(Arrays.asList("a", "b")) + " -> " + batch);
// => addAll 两个元素: true -> [a, b]
System.out.println("addAll 空集合: " + batch.addAll(Collections.<String>emptyList()));
// => addAll 空集合: false
try {
    batch.addAll(batch);
} catch (IllegalArgumentException e) {
    System.out.println("把队列 addAll 给自己: " + e.getClass().getSimpleName());
// => 把队列 addAll 给自己: IllegalArgumentException
}
try {
    batch.addAll(null);
} catch (NullPointerException e) {
    System.out.println("collection 为 null: " + e.getClass().getSimpleName());
// => collection 为 null: NullPointerException
}
BoundedQueue<String> small = new BoundedQueue<String>(2);
try {
    small.addAll(Arrays.asList("x", "y", "z"));
} catch (IllegalStateException e) {
    System.out.println("空间不够时抛: " + e.getClass().getSimpleName() + "，已加入的部分保留: " + small);
// => 空间不够时抛: IllegalStateException，已加入的部分保留: [x, y]
}
```
<!-- /doctest -->

`addAll` 成功加入两个元素返回 `true`，加入空集合返回 `false`；把队列传给自己、或传 `null`，分别抛出 `IllegalArgumentException` 和 `NullPointerException`。容量为 2 的队列尝试一次加入 3 个元素时，前两个已经进入队列，第三个触发 `add` 抛出 `IllegalStateException`，队列里保留了已加入的 `[x, y]`。

## 版本兼容性

{{Compat java.util.AbstractQueue#addAll}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— `addAll` 逐个调用的入队方法
- {{Jref java.util.AbstractQueue#clear}} —— 清空队列
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
