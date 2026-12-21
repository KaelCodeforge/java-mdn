---
title: equals()
compat: java.util.Vector#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Vector.equals(Object)` 把这个 `Vector` 与指定对象按相等性比较。

当且仅当指定对象也是一个 `List`、两个列表大小相同、且所有对应位置的元素都相等时返回 `true`。两个元素 `e1` 和 `e2` 相等是指 `(e1 == null ? e2 == null : e1.equals(e2))`。换句话说，两个列表包含相同顺序的相同元素就相等：顺序不同不相等。比较只要求对方是 `List`，所以 `Vector` 与含相同元素、相同顺序的 `ArrayList` 也相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此 <code>Vector</code> 比较相等性的对象。</dd>
</dl>

## 返回值

返回 `boolean`：指定对象与这个 `Vector` 相等时返回 `true`，否则返回 `false`。传入 `null` 或非 `List` 对象返回 `false`；元素顺序不同、大小不同也返回 `false`。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#equals -->
```java
Vector<String> a = new Vector<String>(Arrays.asList("甲", "乙"));
Vector<String> b = new Vector<String>(Arrays.asList("甲", "乙"));
Vector<String> c = new Vector<String>(Arrays.asList("乙", "甲"));
List<String> equalsList = new ArrayList<String>(Arrays.asList("甲", "乙"));
System.out.println("内容顺序相同: " + a.equals(b));
// => 内容顺序相同: true
System.out.println("顺序不同: " + a.equals(c));
// => 顺序不同: false
System.out.println("和 ArrayList 同内容: " + a.equals(equalsList));
// => 和 ArrayList 同内容: true
System.out.println("和 null 比: " + a.equals(null));
// => 和 null 比: false
System.out.println("少一个元素: " + a.equals(Arrays.asList("甲")));
// => 少一个元素: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#equals}}

## 参见

- {{Jref java.util.Vector#hashCode}} —— 与 `equals` 配套的哈希值，相等则哈希必相同
- {{Jref java.util.Vector#contains}} —— 按 `equals` 判断是否包含单个元素
- [`Vector`](../index.md) —— 这个类型的全部成员
