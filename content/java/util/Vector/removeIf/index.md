---
title: removeIf()
compat: java.util.Vector#removeIf
---

# removeIf()

```java
public boolean removeIf(java.util.function.Predicate<? super E> filter)
```

## 描述

删除这个集合中所有满足给定谓词的元素。迭代期间或谓词抛出的错误或运行时异常会转发给调用者。

`Vector` 重写了 `Collection` 的默认实现，在同步下执行删除：先对全部元素执行 `filter.test` 记录命中位置，再统一前移存活元素并置空尾部。这样即使条件判断过程中抛异常，向量也保持调用前的状态不被部分修改；遍历期间若向量被外部并发修改，则抛 `ConcurrentModificationException`。

### 实现说明

`Collection` 的默认实现使用 `iterator()` 遍历集合的所有元素，每个匹配的元素通过 `Iterator.remove()` 删除。如果集合的迭代器不支持删除，则在遇到第一个匹配元素时抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>filter</code></dt>
<dd>谓词，对要删除的元素返回 <code>true</code>，对要保留的元素返回 <code>false</code>；不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：只要有元素被删除就返回 `true`；没有元素满足条件时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `filter` 为 `null` | `NullPointerException` |
| 无法从此集合移除元素（实现可能在无法移除匹配元素或根本不支持移除时抛出） | `UnsupportedOperationException` |
| 判断或遍历期间向量被其他线程结构修改 | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#removeIf-basic -->
```java
Vector<Integer> v14 = new Vector<>(Arrays.asList(1, 2, 3, 4, 5, 6));
boolean removedEven = v14.removeIf(n -> n % 2 == 0);
System.out.println("removeIf 返回: " + removedEven + "，剩余: " + v14);
// => removeIf 返回: true，剩余: [1, 3, 5]
boolean noMore = v14.removeIf(n -> n % 2 == 0);
System.out.println("再删返回: " + noMore + "，剩余: " + v14);
// => 再删返回: false，剩余: [1, 3, 5]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#removeIf-null -->
```java
try {
    v14.removeIf(null);
} catch (NullPointerException e) {
    System.out.println("filter 为 null 抛: " + e.getClass().getSimpleName());
// => filter 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeIf}}

## 参见

- {{Jref java.util.Vector#removeAll}} —— 按集合删元素
- {{Jref java.util.Vector#retainAll}} —— 保留集合内的元素
- {{Jref java.util.Vector#iterator}} —— 手动遍历并删除的写法
- [`Vector`](../index.md) —— 这个类型的全部成员
