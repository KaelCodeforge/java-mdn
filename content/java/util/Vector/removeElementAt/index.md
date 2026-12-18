---
title: removeElementAt()
compat: java.util.Vector#removeElementAt
---

# removeElementAt()

```java
public void removeElementAt(int index)
```

## 描述

删除指定下标处的元素。下标大于或等于 `index` 的所有后续元素整体前移一位（下标减 1），向量大小减 1。

`index` 必须大于等于 `0` 且小于当前 `size()`。它与 `remove(int)` 功能相同，区别在于它不返回被删掉的旧值，而 `remove(int)` 会返回。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要删除的元素下标，范围 <code>0 &lt;= index &lt; size()</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#removeElementAt-basic -->
```java
Vector<String> v13 = new Vector<>(Arrays.asList("a", "b", "c"));
v13.removeElementAt(0);
System.out.println("删下标 0 后: " + v13 + "，size: " + v13.size());
// => 删下标 0 后: [b, c]，size: 2
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#removeElementAt-out-of-range -->
```java
try {
    v13.removeElementAt(3);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: ArrayIndexOutOfBoundsException -> 3 >= 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeElementAt}}

## 参见

- {{Jref java.util.Vector#remove-int}} —— 功能相同并返回被删除元素
- {{Jref java.util.Vector#insertElementAt}} —— 反向操作：在指定下标插入元素
- {{Jref java.util.Vector#setElementAt}} —— 只替换指定位置，不改变大小
- [`Vector`](../index.md) —— 这个类型的全部成员
