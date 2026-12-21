---
title: contains()
compat: java.util.AbstractCollection#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

判断集合是否包含指定元素。`AbstractCollection` 的默认实现遍历本集合，把每个元素依次与指定元素比较是否相等。

默认实现按集合的约定判断：存在元素 `e` 使得 `object == null ? e == null : object.equals(e)` 即算包含。实现上对 `null` 做了特判：`object` 为 `null` 时用 `==` 比较元素，其余情况调用 `object.equals(it.next())`。所以元素里允许有 `null` 的集合，`contains(null)` 也能正确判断。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要在本集合中检查是否存在的元素。可以是 <code>null</code>；判断时用的是参数对象的 <code>equals</code> 方法。</dd>
</dl>

## 返回值

返回 `boolean`：本集合至少含有一个满足上述相等条件的元素时返回 `true`，否则返回 `false`。集合为空时直接返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与本集合不兼容 | `ClassCastException`（可选异常，由具体实现决定是否抛） |
| 指定元素为 `null` 且本集合不允许 `null` 元素 | `NullPointerException`（可选异常，由具体实现决定是否抛） |

这里的默认实现本身不会因为 `object` 为 `null` 而抛异常：它用 `==` 检查元素是否为 `null`。

## 示例

**基本查找**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#contains-basic -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
System.out.println("contains(乙): " + list.contains("乙"));
// => contains(乙): true
System.out.println("contains(丁): " + list.contains("丁"));
// => contains(丁): false
System.out.println("空集合 contains: " + new SimpleList<String>().contains("甲"));
// => 空集合 contains: false
```
<!-- /doctest -->

**查找 `null`**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#contains-null -->
```java
SimpleList<String> withNull = new SimpleList<String>();
withNull.addAll(Arrays.asList("甲", null));
System.out.println("含 null 时 contains(null): " + withNull.contains(null));
// => 含 null 时 contains(null): true
System.out.println("不含 null 时 contains(null): " + new SimpleList<String>().contains(null));
// => 不含 null 时 contains(null): false
System.out.println("含 null 时 contains(甲): " + withNull.contains("甲"));
// => 含 null 时 contains(甲): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#contains}}

## 参见

- {{Jref java.util.AbstractCollection#containsAll}}：批量判断，逐个调用本方法
- {{Jref java.util.AbstractCollection#remove}}：按相等条件删除第一个匹配元素
- [`AbstractCollection`](../index.md)：这个类型的全部成员
