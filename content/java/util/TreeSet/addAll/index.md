---
title: addAll()
compat: java.util.TreeSet#addAll
---

# addAll()

```java
public boolean addAll(java.util.Collection<? extends E> collection)
```

## 描述

`TreeSet` 的 **`addAll`** 把另一个集合里的全部元素加入当前集合，按当前集合的排序规则重新排列；已经存在的元素会被忽略。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要加入当前集合的元素的集合。</dd>
</dl>

## 返回值

只要这次调用让集合发生了变化就返回 `true`；传入集合为空，或其中的元素全都已经存在时返回 `false`。参数集合本身不会被修改。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 提供的元素无法与集合当前已有的元素比较 | `ClassCastException` |
| 指定的集合为 `null`，或其中任一元素为 `null` 且当前集合使用自然顺序（或比较器不允许 `null`） | `NullPointerException` |

## 示例

**批量加入与去重**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#addAll-basic -->
```java
TreeSet<Integer> target = new TreeSet<>();
System.out.println("addAll 新元素 -> " + target.addAll(Arrays.asList(3, 1, 2)));
// => addAll 新元素 -> true
System.out.println("结果 -> " + target);
// => 结果 -> [1, 2, 3]
System.out.println("addAll 已存在元素 -> " + target.addAll(Arrays.asList(2, 3)));
// => addAll 已存在元素 -> false
System.out.println("addAll 空集合 -> " + target.addAll(Collections.<Integer>emptyList()));
// => addAll 空集合 -> false
System.out.println("最终 -> " + target);
// => 最终 -> [1, 2, 3]
try {
    target.addAll(null);
} catch (NullPointerException ex) {
    System.out.println("源集合为 null -> " + ex.getClass().getSimpleName());
// => 源集合为 null -> NullPointerException
}
```
<!-- /doctest -->

**集合中含 null 元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#addAll-null-element -->
```java
TreeSet<Integer> nullElems = new TreeSet<>();
try {
    nullElems.addAll(Arrays.asList(1, null));
} catch (NullPointerException ex) {
    System.out.println("集合含 null -> " + ex.getClass().getSimpleName());
// => 集合含 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#addAll}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 一次加入一个元素
- {{Jref java.util.TreeSet#remove}} —— 移除元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
