---
title: insertElementAt()
compat: java.util.Vector#insertElementAt
---

# insertElementAt()

```java
public void insertElementAt(E object, int index)
```

## 描述

在 `Vector` 的指定下标 `index` 处插入一个元素。原下标及之后的所有元素整体后移一位，各加 1。

`index` 的取值范围是 `0` 到当前 `size()`（含）。当 `index` 等于 `size()` 时，新元素直接追加到末尾，效果等同 `add(E)`。功能上与 `List` 的 `add(int, E)` 相同，只是参数顺序相反：`insertElementAt(E, int)` 把元素放在前、下标放在后，以贴近数组式写法 `arr[i] = x`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要插入的元素，可以为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>插入位置，取值从 <code>0</code> 到 <code>size()</code>（含）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()` | `ArrayIndexOutOfBoundsException` |

注意上界是 `size()` 而不是 `size() - 1`：插入允许紧跟在最后一个元素之后。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#insertElementAt-basic -->
```java
Vector<String> v1 = new Vector<>();
v1.add("A");
v1.add("C");
v1.insertElementAt("B", 1);
System.out.println("插入到中间: " + v1);
// => 插入到中间: [A, B, C]
v1.insertElementAt("D", v1.size());
System.out.println("插到末尾等于追加: " + v1);
// => 插到末尾等于追加: [A, B, C, D]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#insertElementAt-out-of-range -->
```java
try {
    v1.insertElementAt("E", 99);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 越界抛: ArrayIndexOutOfBoundsException -> 99 > 4
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#insertElementAt}}

## 参见

- {{Jref java.util.Vector#add-int-T}} —— 功能相同、参数顺序相反的 `List` 入口
- {{Jref java.util.Vector#setElementAt}} —— 不改变长度，只覆盖指定位置
- {{Jref java.util.Vector#removeElementAt}} —— 反向操作：删除指定位置并前移后续元素
- [`Vector`](../index.md) —— 这个类型的全部成员
