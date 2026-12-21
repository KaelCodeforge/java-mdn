---
title: add()
compat: java.util.Deque#add
---

# add()

```java
public abstract boolean add(E element)
```

## 描述

`Deque` 的 **`add`** 把一个元素插入队列表示的尾部（也就是双端队列的末尾），等价于 {{Jref java.util.Deque#addLast}}。它继承自 `Queue` / `Collection` 的约定：容量受限的双端队列在放不下时**抛异常**，而不是返回 `false`。

绝大多数双端队列实现没有固定容量，所以 `add` 实际上不会失败；如果是容量受限的实现，优先用带返回值的 {{Jref java.util.Deque#offer}}。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入队列尾部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
</dl>

## 返回值

加入成功返回 `true`（按 `Collection.add` 的约定）。容量不足时不会返回 `false`，而是抛 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 因容量限制当前无法加入 | `IllegalStateException` |
| 元素的类型不允许加入这个双端队列 | `ClassCastException` |
| 元素为 `null` 且该实现不允许 `null` | `NullPointerException` |
| 元素的某个属性不允许加入 | `IllegalArgumentException` |

## 示例

在尾部依次加入元素：

<!-- doctest java/util/Deque/DequeJob041.java#add-basic -->
```java
{
Deque<String> d = new ArrayDeque<>();
System.out.println("add(a) -> " + d.add("a"));
// => add(a) -> true
System.out.println("add(b) -> " + d.add("b"));
// => add(b) -> true
System.out.println("结果 -> " + d + "（加到尾部，等价 addLast）");
// => 结果 -> [a, b]（加到尾部，等价 addLast）
try {
    d.add(null);
} catch (NullPointerException ex) {
    System.out.println("add(null) -> " + ex.getClass().getName());
// => add(null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#add}}

## 参见

- {{Jref java.util.Deque#addLast}}：等价的方法，名字直接点明加到尾部
- {{Jref java.util.Deque#offer}}：容量不足时返回 `false` 而不抛异常
- {{Jref java.util.Deque#addFirst}}：加到头部
- [`Deque`](../index.md)：这个类型的全部成员
