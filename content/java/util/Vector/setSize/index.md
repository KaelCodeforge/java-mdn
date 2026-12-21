---
title: setSize()
compat: java.util.Vector#setSize
---

# setSize()

```java
public void setSize(int newSize)
```

## 描述

直接把向量的元素个数设置为 `newSize`。

- 若 `newSize` 大于当前大小，在向量末尾补入若干个 `null` 元素。
- 若 `newSize` 小于当前大小，丢弃下标 `newSize` 及之后的所有元素（对应槽位置空）。

它只调整逻辑大小，通常不缩容底层数组；需要释放多余容量时配合 `trimToSize()`。

## 参数

<dl class="api-list">
<dt><code>newSize</code></dt>
<dd>新的元素个数，不能为负数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `newSize < 0` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#setSize-grow -->
```java
Vector<String> v20 = new Vector<>(Arrays.asList("a", "b"));
v20.setSize(4);
System.out.println("扩容后 size: " + v20.size() + "，内容: " + v20);
// => 扩容后 size: 4，内容: [a, b, null, null]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#setSize-shrink -->
```java
Vector<String> v21 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
v21.setSize(2);
System.out.println("缩容后 size: " + v21.size() + "，内容: " + v21);
// => 缩容后 size: 2，内容: [a, b]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#setSize-negative -->
```java
try {
    v21.setSize(-1);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("负数抛: " + e.getClass().getSimpleName());
// => 负数抛: ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#setSize}}

## 参见

- {{Jref java.util.Vector#size}} —— 查询当前元素个数
- {{Jref java.util.Vector#removeAllElements}} —— 把大小清零
- {{Jref java.util.Vector#trimToSize}} —— 把容量缩到当前大小
- [`Vector`](../index.md) —— 这个类型的全部成员
