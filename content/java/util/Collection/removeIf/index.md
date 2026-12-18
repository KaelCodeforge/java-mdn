---
title: removeIf()
compat: java.util.Collection#removeIf
---

# removeIf()

```java
public boolean removeIf(java.util.function.Predicate<? super E> filter)
```

## 描述

移除当前集合中所有满足给定谓词的元素。在迭代过程中或谓词抛出的错误、运行时异常会原样传给调用方。默认实现用 `iterator()` 遍历所有元素，对每个匹配的元素调用 `Iterator.remove()`；如果集合的迭代器不支持删除，就会在第一个匹配元素处抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>filter</code></dt>
<dd>谓词：对要移除的元素返回 <code>true</code>。</dd>
</dl>

## 返回值

有任何元素被移除时返回 `true`；没有任何元素匹配时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `filter` 为 `null` | `NullPointerException` |
| 无法从当前集合移除元素；实现可能在某个匹配元素无法移除或整体不支持移除时抛出 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#remove-if -->
```java
Collection<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5, 6));
System.out.println("removeIf 偶数: " + nums.removeIf(n -> n % 2 == 0) + ", 结果 " + nums);
// => removeIf 偶数: true, 结果 [1, 3, 5]
System.out.println("没有匹配元素: " + nums.removeIf(n -> n > 100));
// => 没有匹配元素: false
try {
    nums.removeIf(null);
} catch (NullPointerException e) {
    System.out.println("filter 为 null 抛: " + e.getClass().getSimpleName());
// => filter 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#removeIf}}

## 参见

- {{Jref java.util.Collection#remove}}：移除单个元素
- {{Jref java.util.Collection#removeAll}}：移除与另一个集合相同的元素
- [`Collection`](../index.md)：这个接口的全部成员
