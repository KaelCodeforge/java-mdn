---
title: removeIf()
compat: java.util.ArrayList#removeIf
---

# removeIf()

```java
public boolean removeIf(java.util.function.Predicate<? super E> filter)
```

## 描述

`ArrayList` 的 **`removeIf`** 按条件批量删元素：传一个判定函数进去，凡是返回 `true` 的全部删掉。

官方定义：移除该集合中所有满足给定谓词的元素。迭代过程中或谓词抛出的错误或运行时异常会转交给调用方。

默认实现说明（`@implSpec`）：默认实现使用集合的 `iterator()` 遍历所有元素，对每个匹配的元素调用 `Iterator.remove()` 移除。如果集合的迭代器不支持移除，则在遇到第一个匹配元素时抛出 `UnsupportedOperationException`。

它的价值在于**替你处理了迭代器**。以前要写「边遍历边删」得手动拿迭代器调 `remove()`，稍不留神就 `ConcurrentModificationException`；`removeIf` 把这段安全地封装好了，而且能一次性删干净全部匹配（{{Jref java.util.ArrayList#remove}} 只删第一个）。

## 参数

<dl class="api-list">
<dt><code>filter</code></dt>
<dd>判定函数：对要移除的元素返回 <code>true</code>。参数类型是 <code>Predicate&lt;? super E&gt;</code>，所以 <code>List&lt;String&gt;</code> 可以接 <code>Predicate&lt;Object&gt;</code>。判定函数里<strong>不能</strong>反过来修改这个列表。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 删掉了至少一个元素 | `true` |
| 一个都不满足条件 | `false` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `filter` 为 `null` | `NullPointerException` |
| 集合不支持移除元素（实现可以因为某个匹配元素无法移除，或一般来说不支持移除而抛出） | `UnsupportedOperationException` |
| `filter` 里修改了这个列表 | `ConcurrentModificationException` |

## 示例

**删掉所有偶数**

<!-- doctest java/util/ArrayList/Search.java#remove-if -->
```java
ArrayList<Integer> ints = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5, 6));
ints.removeIf(n -> n % 2 == 0);
System.out.println("删掉所有偶数: " + ints);
// => 删掉所有偶数: [1, 3, 5]
```
<!-- /doctest -->

一行顶掉了「拿迭代器 + while + if + remove」四行，且不会抛 `ConcurrentModificationException`。

**和迭代器写法对比**

```java
// 老写法：安全但要自己管迭代器
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().isEmpty()) {
        it.remove();
    }
}

// 现在：一句话
list.removeIf(String::isEmpty);
```

## 版本兼容性

{{Compat java.util.ArrayList#removeIf}}

## 参见

- {{Jref java.util.ArrayList#remove}} —— 只删第一个匹配
- {{Jref java.util.ArrayList#removeAll}} —— 条件是「是否在另一个集合里」
- {{Jref java.util.ArrayList#replaceAll}} —— 不是删，是按规则换
