---
title: remove()
compat: java.util.Vector#remove
---

# remove()

```java
public boolean remove(Object object)
public E remove(int index)
```

## 描述

`Vector` 上的 `remove` 有两个重载：一个按元素值删除，一个按下标删除。

- `remove(Object)` 删除第一个出现的指定元素（下标最小的那个）；若向量不包含该元素则保持不变。
- `remove(int)` 删除指定位置的元素，其后所有元素左移一位（下标减 1），并返回被删除的元素。

两个重载靠参数类型区分：传 `int` 走下标删除，传对象走值删除。判定相等时 `remove(Object)` 使用 `o == null ? get(i) == null : o.equals(get(i))`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要删除的元素（若存在），可以为 <code>null</code>。</dd>
<dt><code>index</code></dt>
<dd>要删除的元素下标。</dd>
</dl>

## 返回值

- `remove(Object)` 返回 `boolean`：如果 `Vector` 包含指定元素并成功删除，返回 `true`；否则返回 `false`。
- `remove(int)` 返回被删除的 `E` 类型元素本身，不是 `boolean`；没有可删除元素时抛出异常，不返回任何值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `remove(int)` 的 `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#remove-object -->
```java
Vector<String> v8 = new Vector<>(Arrays.asList("a", "b", "a"));
System.out.println("remove(Object) 返回: " + v8.remove("a") + "，剩余: " + v8);
// => remove(Object) 返回: true，剩余: [b, a]
System.out.println("再删不存在的: " + v8.remove("z") + "，剩余: " + v8);
// => 再删不存在的: false，剩余: [b, a]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#remove-index -->
```java
Vector<String> v9 = new Vector<>(Arrays.asList("a", "b", "c"));
String removed = v9.remove(1);
System.out.println("remove(int) 返回被删元素: " + removed + "，剩余: " + v9);
// => remove(int) 返回被删元素: b，剩余: [a, c]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#remove-index-out-of-range -->
```java
try {
    v9.remove(5);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: ArrayIndexOutOfBoundsException -> Array index out of range: 5
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#remove-Object, java.util.Vector#remove-int}}

## 参见

- {{Jref java.util.Vector#removeElement}} —— 与 `remove(Object)` 功能相同的老式接口
- {{Jref java.util.Vector#removeElementAt}} —— 与 `remove(int)` 功能相同，但不返回旧值
- {{Jref java.util.Vector#removeIf}} —— 按条件批量删除
- [`Vector`](../index.md) —— 这个类型的全部成员
