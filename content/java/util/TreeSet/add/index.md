---
title: add()
compat: java.util.TreeSet#add
---

# add()

```java
public boolean add(E element)
```

## 描述

`TreeSet` 的 **`add`** 把元素加入集合：若集合里还没有「与它相等」的元素就插入并返回 `true`；若已存在，集合保持不变并返回 `false`。这里的「相等」按集合的排序方式判断：使用自然顺序时看 `compareTo` 是否返回 0，使用比较器时看 `compare` 是否返回 0，而不是看 `equals`。因此 `TreeSet` 的排序（比较）必须与 `equals` 一致，才能正确履行 `Set` 的约定。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入这个集合的元素。</dd>
</dl>

## 返回值

插入后集合发生变化时返回 `true`，也就是集合里原本没有这个元素；元素已存在时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定对象无法与集合中现有元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**添加与去重**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#add-basic -->
```java
TreeSet<Integer> added = new TreeSet<>();
System.out.println("首次 add(3) -> " + added.add(3));
// => 首次 add(3) -> true
System.out.println("重复 add(3) -> " + added.add(3));
// => 重复 add(3) -> false
added.add(1);
added.add(2);
System.out.println("按自然顺序存放 -> " + added);
// => 按自然顺序存放 -> [1, 2, 3]
try {
    added.add(null);
} catch (NullPointerException ex) {
    System.out.println("自然顺序下加 null -> " + ex.getClass().getSimpleName());
// => 自然顺序下加 null -> NullPointerException
}
```
<!-- /doctest -->

**类型不可比较时抛 ClassCastException**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#add-errors -->
```java
TreeSet<Object> incompatible = new TreeSet<>();
incompatible.add("a");
try {
    incompatible.add(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("加不可比较的元素 -> " + ex.getClass().getSimpleName());
// => 加不可比较的元素 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#add}}

## 参见

- {{Jref java.util.TreeSet#addAll}} —— 批量添加
- {{Jref java.util.TreeSet#contains}} —— 不插入，只判断是否存在
- {{Jref java.util.TreeSet#remove}} —— 移除元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
