---
title: addAll()
compat: java.util.Collections#addAll
---

# addAll()

```java
public static boolean addAll(java.util.Collection<? super T> collection, T[] elements)
```

## 描述

`Collections.addAll` 把指定的若干元素一次性加到集合里，元素可以逐个作为可变参数传入，也可以整体传一个数组。它的行为等价于 `collection.addAll(Arrays.asList(elements))`，但绝大多数实现下直接调用这个方法会明显更快（不需要先包一层 `Arrays.asList` 视图再迭代）。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>接收新元素的集合，不能为 <code>null</code>。</dd>
<dt><code>elements</code></dt>
<dd>要加入集合的元素，可以逐个写，也可以传数组；不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：本次调用让集合发生了变化时返回 `true`，没有任何元素被加入（例如传入空的元素列表，或元素全部已存在于 Set 中）时返回 `false`。

## 异常

| 情况 | 抛出 |
|---|---|
| `collection` 不支持 `add` 操作（如不可变集合） | `UnsupportedOperationException` |
| `collection` 或 `elements` 为 `null`；或 `elements` 含 `null` 且 `collection` 不允许 `null` 元素 | `NullPointerException` |
| `elements` 中某个值的属性使它无法被加入 `collection` | `IllegalArgumentException` |

## 示例

**批量添加元素**

<!-- doctest java/util/Collections/CollectionsMembers011.java#addAll-basic -->
```java
List<String> flavors = new ArrayList<String>(Arrays.asList("Vanilla"));
boolean changed = Collections.addAll(flavors, "Chocolate", "Strawberry");
System.out.println("changed -> " + changed + "，flavors -> " + flavors);
// => changed -> true，flavors -> [Vanilla, Chocolate, Strawberry]
boolean emptyAdd = Collections.addAll(flavors);
System.out.println("不传元素 changed -> " + emptyAdd + "，flavors -> " + flavors);
// => 不传元素 changed -> false，flavors -> [Vanilla, Chocolate, Strawberry]
List<String> target = new ArrayList<String>();
String[] arr = {"A", "B"};
System.out.println("传数组 changed -> " + Collections.addAll(target, arr) + "，target -> " + target);
// => 传数组 changed -> true，target -> [A, B]
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/Collections/CollectionsMembers011.java#addAll-exceptions -->
```java
try {
    Collections.addAll(Collections.<String>emptyList(), "x");
} catch (UnsupportedOperationException e) {
    System.out.println("不可变列表 -> " + e.getClass().getSimpleName());
// => 不可变列表 -> UnsupportedOperationException
}
try {
    Collections.addAll(new ArrayList<String>(), (String[]) null);
} catch (NullPointerException e) {
    System.out.println("elements 为 null -> " + e.getClass().getSimpleName());
// => elements 为 null -> NullPointerException
}

// ---------- asLifoQueue ----------
```
<!-- /doctest -->

一次添加几个零散元素时，它比写一串 `list.add(...)` 或先建临时集合更简洁：`Collections.addAll(flavors, "Chocolate", "Strawberry");`。

## 版本兼容性

{{Compat java.util.Collections#addAll}}

## 参见

- {{Jref java.util.Arrays#asList}}：数组转列表视图
- {{Jref java.util.Collections#emptyList}}
- [`Collections`](../index.md)
