---
title: add()
compat: java.util.ArrayDeque#add
---

# add()

```java
public boolean add(E element)
```

## 描述

`ArrayDeque` 的 **`add`** 把指定元素插入双端队列的末尾（队尾），等价于 `addLast`。它实现了 `Queue` 与 `Collection` 的插入约定：成功返回 `true`，队列不允许 `null` 元素。

`ArrayDeque` 没有容量限制，`add` 不会因为「队列满了」而失败；要从队头插入用 `addFirst`，想用队列风格的「尝试插入」语义可用 `offer`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到队尾的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：按 `Collection.add` 的约定，集合因这次调用发生变化时返回 `true`；`ArrayDeque` 总能接受新元素，因此每次成功调用都返回 `true`。它返回的是成功标志，不是元素本身或队列。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#add-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
System.out.println("add(a) -> " + deque.add("a"));
// => add(a) -> true
System.out.println("add(b) -> " + deque.add("b"));
// => add(b) -> true
System.out.println("结果   -> " + deque + "（加到末尾，等价 addLast）");
// => 结果   -> [a, b]（加到末尾，等价 addLast）
try {
    deque.add(null);
} catch (NullPointerException ex) {
    System.out.println("add(null) -> " + ex.getClass().getName());
// => add(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#add}}

## 参见

- {{Jref java.util.ArrayDeque#addLast}}：等价的尾部插入方法
- {{Jref java.util.ArrayDeque#addFirst}}：插入队头
- {{Jref java.util.ArrayDeque#offer}}：队列风格的尾部插入
- [`ArrayDeque`](../index.md)：这个类型的全部成员
