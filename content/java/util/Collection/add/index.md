---
title: add()
compat: java.util.Collection#add
---

# add()

```java
public abstract boolean add(E element)
```

## 描述

确保这个集合包含指定元素（可选操作）。如果调用导致集合发生了变化就返回 `true`；不允许重复元素的集合本来就有这个元素时返回 `false`。

支持该操作的集合可能对可添加的元素有限制，例如有的集合拒绝 `null`，有的限制元素类型。如果集合因为「已经包含该元素」以外的任何原因拒绝添加，就**必须**抛出异常而不是返回 `false`，这样才能保证方法返回后集合一定包含该元素。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要确保存在于集合中的元素。</dd>
</dl>

## 返回值

调用导致集合发生变化时返回 `true`；集合未发生变化（例如不允许重复且已包含该元素）时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个集合不支持 `add` 操作 | `UnsupportedOperationException` |
| 指定元素的类型不允许加入这个集合 | `ClassCastException` |
| 指定元素为 `null` 且集合不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许它加入这个集合 | `IllegalArgumentException` |
| 由于插入限制，当前无法添加该元素 | `IllegalStateException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#add -->
```java
Collection<String> bag = new ArrayList<String>();
System.out.println("首次 add a: " + bag.add("a"));
// => 首次 add a: true
System.out.println("重复 add a: " + bag.add("a") + ", 结果 " + bag);
// => 重复 add a: true, 结果 [a, a]
Collection<String> fixed = Collections.unmodifiableList(new ArrayList<String>());
try {
    fixed.add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("不可修改集合 add 抛: " + e.getClass().getSimpleName());
// => 不可修改集合 add 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#add}}

## 参见

- {{Jref java.util.Collection#addAll}}：一次加入另一个集合的全部元素
- {{Jref java.util.Collection#remove}}：移除一个元素
- [`Collection`](../index.md)：这个接口的全部成员
