---
title: add()
compat: java.util.HashSet#add
---

# add()

```java
public boolean add(E element)
```

## 描述

如果集合里还没有这个元素就把它加进去，返回 `true`；如果已经存在，集合保持不变并返回 `false`。

更正式地说，当且仅当集合中不存在元素 `e2` 满足 `element == null ? e2 == null : element.equals(e2)` 时，才把 `element` 加入集合。`HashSet` 允许 `null` 元素，因此 `add(null)` 在集合尚无 `null` 时同样会成功。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入这个集合的元素，可以为 <code>null</code>。是否已存在按 <code>equals</code> 判断，重复元素不会被保存两份。</dd>
</dl>

## 返回值

返回 `boolean`：集合在调用前不包含该元素（调用确实改变了集合）时返回 `true`；集合本来就包含与它相等的元素时返回 `false`，且集合不变。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#add -->
```java
HashSet<String> set = new HashSet<String>();
System.out.println("首次 add a: " + set.add("a"));
// => 首次 add a: true
System.out.println("再次 add a: " + set.add("a"));
// => 再次 add a: false
System.out.println("add null: " + set.add(null));
// => add null: true
System.out.println("结果(排序后): " + sorted(set) + "，size=" + set.size());
// => 结果(排序后): [null, a]，size=2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#add}}

## 参见

- {{Jref java.util.HashSet#contains}}：只检查在不在，不修改集合
- {{Jref java.util.HashSet#remove}}：移除一个元素
- {{Jref java.util.HashSet#size}}：元素个数
- [`HashSet`](../index.md)：这个类型的全部成员
