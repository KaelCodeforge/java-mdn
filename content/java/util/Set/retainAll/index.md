---
title: retainAll()
compat: java.util.Set#retainAll
---

# retainAll()

```java
public abstract boolean retainAll(java.util.Collection<?> collection)
```

## 描述

只保留这个 set 中同时也包含在指定集合里的元素（可选操作）。换句话说，删除这个 set 中所有不在指定集合里的元素。如果指定集合本身也是一个 set，那么本次操作实际上把这个 set 修改为两个 set 的**交集**。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要在此 set 中保留的元素的集合。</dd>
</dl>

## 返回值

如果本次调用改变了这个 set（至少删掉了一个元素），返回 `true`；所有元素都保留下来时返回 `false`。传入空集合会清空当前 set（若 set 本来就非空则返回 `true`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 set 不支持 `retainAll` 操作 | `UnsupportedOperationException` |
| 这个 set 中某个元素的类型与指定集合不兼容（可选） | `ClassCastException` |
| 这个 set 包含 `null` 元素且指定集合不允许 `null` 元素（可选），或者指定集合本身为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#retainAll-intersect -->
```java
Set<String> keep = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
System.out.println("retainAll [b, d] -> " + keep.retainAll(Arrays.asList("b", "d")) + "，结果 -> " + keep);
// => retainAll [b, d] -> true，结果 -> [b, d]
System.out.println("再 retainAll [b, d] -> " + keep.retainAll(Arrays.asList("b", "d")));
// => 再 retainAll [b, d] -> false
Set<String> inter = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
inter.retainAll(new LinkedHashSet<String>(Arrays.asList("b", "c", "d")));
System.out.println("两个 Set 的交集 -> " + inter);
// => 两个 Set 的交集 -> [b, c]
try {
    keep.retainAll(null);
} catch (NullPointerException ex) {
    System.out.println("retainAll(null) -> " + ex.getClass().getSimpleName());
// => retainAll(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#retainAll}}

## 参见

- {{Jref java.util.Set#removeAll}} —— 差集：删掉指定集合里出现过的元素
- {{Jref java.util.Set#addAll}} —— 并集
- {{Jref java.util.Set#containsAll}} —— 子集判断
- [`Set`](../index.md) —— 这个接口的全部成员
