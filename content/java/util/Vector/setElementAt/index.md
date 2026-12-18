---
title: setElementAt()
compat: java.util.Vector#setElementAt
---

# setElementAt()

```java
public void setElementAt(E object, int index)
```

## 描述

把 `Vector` 指定下标处的元素设置为指定对象，原有元素被丢弃。

`index` 必须大于等于 `0` 且小于当前 `size()`。它与 `set(int, E)` 功能相同，但参数顺序相反（对象在前、下标在后），并且不返回旧值。若想拿到被替换掉的元素，应使用 `set`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要设置进去的新元素，可以为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>要替换的位置下标，范围 <code>0 &lt;= index &lt; size()</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#setElementAt-basic -->
```java
Vector<String> v19 = new Vector<>(Arrays.asList("a", "b", "c"));
v19.setElementAt("Z", 2);
System.out.println("替换下标 2 后: " + v19);
// => 替换下标 2 后: [a, b, Z]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#setElementAt-out-of-range -->
```java
try {
    v19.setElementAt("x", 3);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: ArrayIndexOutOfBoundsException -> 3 >= 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#setElementAt}}

## 参见

- {{Jref java.util.Vector#set}} —— 参数顺序相反的 `set(int, E)`，返回旧值
- {{Jref java.util.Vector#insertElementAt}} —— 插入元素并后移后续元素
- {{Jref java.util.Vector#removeElementAt}} —— 删除指定位置
- [`Vector`](../index.md) —— 这个类型的全部成员
