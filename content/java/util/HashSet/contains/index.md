---
title: contains()
compat: java.util.HashSet#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

如果集合包含指定元素就返回 `true`。更正式地说，当且仅当集合中存在元素 `e` 满足 `object == null ? e == null : object.equals(e)` 时返回 `true`。

查找按 `equals` 比较，与对象是否为同一个实例无关；在哈希函数均匀分散元素的前提下，耗时为常数时间。集合允许 `null`，传入 `null` 可以检查是否含有 `null` 元素。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否存在于此集合中的元素，可以为 <code>null</code>。其类型不受泛型约束，任意对象都可以传入，靠 <code>equals</code> 判断是否相等。</dd>
</dl>

## 返回值

返回 `boolean`：集合包含与 `object` 相等的元素时返回 `true`，否则返回 `false`。不修改集合。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#contains -->
```java
HashSet<String> fruits = new HashSet<String>(Arrays.asList("apple", "banana"));
System.out.println("contains(\"apple\"): " + fruits.contains("apple"));
// => contains("apple"): true
System.out.println("contains(\"pear\"): " + fruits.contains("pear"));
// => contains("pear"): false
fruits.add(null);
System.out.println("contains(null) 在加入 null 后: " + fruits.contains(null));
// => contains(null) 在加入 null 后: true
System.out.println("contains 按 equals 判断，不同对象只要相等也命中: " + new HashSet<String>(Arrays.asList("a")).contains(new String("a")));
// => contains 按 equals 判断，不同对象只要相等也命中: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#contains}}

## 参见

- {{Jref java.util.HashSet#add}}：加入元素
- {{Jref java.util.HashSet#remove}}：按相等性移除元素
- {{Jref java.util.HashSet#size}}：元素个数
- [`HashSet`](../index.md)：这个类型的全部成员
