---
title: remove()
compat: java.util.TreeSet#remove
---

# remove()

```java
public boolean remove(Object object)
```

## 描述

`TreeSet` 的 **`remove`** 移除集合中的指定元素（如果存在）。更形式化地说，若集合中存在满足 `(o == null ? e == null : o.equals(e))` 的元素 `e` 就把它移除；不过实际查找走的是排序比较路径，比较结果为 0 即视为命中。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从集合中移除的对象（如果存在）。</dd>
</dl>

## 返回值

如果集合原本包含这个元素，返回 `true`（等价于这次调用改变了集合）；否则返回 `false`。调用返回后集合里不再包含该元素。移除失败（元素不存在）时集合保持不变，不会抛 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定对象无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**移除元素与异常情况**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#remove-basic -->
```java
TreeSet<String> removeSet = new TreeSet<>();
removeSet.addAll(Arrays.asList("a", "b", "c"));
System.out.println("remove(\"b\") -> " + removeSet.remove("b"));
// => remove("b") -> true
System.out.println("remove(\"z\") 不存在 -> " + removeSet.remove("z"));
// => remove("z") 不存在 -> false
System.out.println("移除后 -> " + removeSet);
// => 移除后 -> [a, c]
try {
    removeSet.remove(null);
} catch (NullPointerException ex) {
    System.out.println("自然顺序下 remove(null) -> " + ex.getClass().getSimpleName());
// => 自然顺序下 remove(null) -> NullPointerException
}
TreeSet<Object> removeMixed = new TreeSet<>();
removeMixed.add("a");
try {
    removeMixed.remove(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#remove}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 加入元素
- {{Jref java.util.TreeSet#contains}} —— 判断元素是否存在
- {{Jref java.util.TreeSet#pollFirst}} —— 取出并移除最小元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
