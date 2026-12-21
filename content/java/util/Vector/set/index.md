---
title: set()
compat: java.util.Vector#set
---

# set()

```java
public E set(int index, E element)
```

## 描述

用指定元素替换这个 `Vector` 指定位置上的元素。

操作不改变向量大小，只覆盖 `index` 位置上的引用，并返回原先存放的元素。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要替换的元素下标，范围 <code>0 &lt;= index &lt; size()</code>。</dd>
<dt><code>element</code></dt>
<dd>要存放到该位置的元素，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回位于该位置上的旧元素（`E` 类型），即被替换下来的那个引用；它不是布尔值，也不会返回新元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#set-basic -->
```java
Vector<String> v18 = new Vector<>(Arrays.asList("a", "b", "c"));
String old = v18.set(1, "B");
System.out.println("set 返回旧值: " + old + "，现在是: " + v18);
// => set 返回旧值: b，现在是: [a, B, c]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#set-out-of-range -->
```java
try {
    v18.set(3, "x");
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
// => 下标越界抛: ArrayIndexOutOfBoundsException -> Array index out of range: 3
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#set}}

## 参见

- {{Jref java.util.Vector#setElementAt}} —— 功能相同但参数顺序相反、不返回旧值
- {{Jref java.util.Vector#replaceAll}} —— 批量替换所有元素
- {{Jref java.util.Vector#get}} —— 读取指定位置而不修改
- [`Vector`](../index.md) —— 这个类型的全部成员
