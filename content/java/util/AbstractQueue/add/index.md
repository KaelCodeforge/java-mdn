---
title: add()
compat: java.util.AbstractQueue#add
---

# add()

```java
public boolean add(E element)
```

## 描述

在不违反容量限制的前提下立即把指定元素插入此队列：成功时返回 `true`，当前没有可用空间时抛出 `IllegalStateException`。

`AbstractQueue` 的实现直接调用 {{Jref java.util.Queue#offer}}：`offer` 返回 `true` 就返回 `true`，否则抛出 `IllegalStateException`。因此子类的 `offer` 负责判断能否加入（例如队列已满时返回 `false`），而 `add` 把这种「暂时加不进去」升级成异常，符合 `Queue` 接口对 `add` 的约定。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要添加的元素。队列不允许 <code>null</code> 时传入 <code>null</code> 会抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：底层的 `offer` 成功把元素加入队列时返回 `true`（与 `Collection.add` 的约定一致）；加入失败时不会返回 `false`，而是抛出 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 由于容量限制，元素此刻无法加入（即 `offer` 返回 `false`） | `IllegalStateException` |
| 指定元素的类阻止它被加入此队列 | `ClassCastException` |
| 指定元素为 `null` 且此队列不允许 `null` 元素 | `NullPointerException` |
| 指定元素的某个属性阻止它被加入此队列 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#add -->
```java
BoundedQueue<String> limited = new BoundedQueue<String>(2);
System.out.println("第一次 add: " + limited.add("first"));
// => 第一次 add: true
System.out.println("第二次 add: " + limited.add("second"));
// => 第二次 add: true
try {
    limited.add("third");
} catch (IllegalStateException e) {
    System.out.println("队列满时 add: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 队列满时 add: IllegalStateException: Queue full
}
try {
    limited.add(null);
} catch (NullPointerException e) {
    System.out.println("不允许 null 时 add(null): " + e.getClass().getSimpleName());
// => 不允许 null 时 add(null): NullPointerException
}
System.out.println("队列内容未变: " + limited);
// => 队列内容未变: [first, second]
```
<!-- /doctest -->

容量为 2 的队列前两次 `add` 都返回 `true`；第三次 `add` 时子类 `offer` 返回 `false`，`AbstractQueue.add` 抛出 `IllegalStateException("Queue full")`。不允许 `null` 的队列 `add(null)` 抛出 `NullPointerException`。两次失败的 `add` 都没有改变队列内容。

## 版本兼容性

{{Compat java.util.AbstractQueue#add}}

## 参见

- {{Jref java.util.Queue#offer}} —— 子类必须实现的底层入队操作
- {{Jref java.util.AbstractQueue#addAll}} —— 批量添加，逐个调用 `add`
- {{Jref java.util.AbstractQueue#remove}} / {{Jref java.util.AbstractQueue#element}} —— 对应的取队头方法
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
