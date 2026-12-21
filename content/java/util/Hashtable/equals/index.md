---
title: equals()
compat: java.util.Hashtable#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Hashtable` 的 **`equals(Object object)`** 方法按 `Map` 接口的定义比较指定对象与此映射是否相等：两个映射相等，当且仅当它们包含相同的映射关系。换句话说，对于此表中每个键值映射 `(k, v)`，对方映射也包含同样的映射。

具体比较规则：

- 与自身比较（`o == this`）返回 `true`。
- 参数不是 `Map` 时返回 `false`。
- 大小不同时返回 `false`。
- 逐条比较时，若比较过程中出现类型不兼容或空指针（`ClassCastException`、`NullPointerException`），返回 `false` 而不是抛出异常。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此哈希表比较相等性的对象，可以为任意对象，也可以是 <code>null</code>。</dd>
</dl>

## 返回值

如果指定对象是一个与此表内容相等的 `Map`，返回 `true`；否则返回 `false`。参数为 `null` 或不是 `Map` 时返回 `false`。

## 示例

**内容相等与不相等**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#equals-basic -->
```java
Hashtable<String, Integer> e1 = new Hashtable<String, Integer>();
e1.put("a", 1);
e1.put("b", 2);
Hashtable<String, Integer> e2 = new Hashtable<String, Integer>();
e2.put("b", 2);
e2.put("a", 1);
Map<String, Integer> e3 = new HashMap<String, Integer>();
e3.put("a", 1);
e3.put("b", 2);
System.out.println("映射相同 -> " + e1.equals(e2));
// => 映射相同 -> true
System.out.println("和 HashMap 映射相同 -> " + e1.equals(e3));
// => 和 HashMap 映射相同 -> true
e2.put("c", 3);
System.out.println("多一个映射 -> " + e1.equals(e2));
// => 多一个映射 -> false
System.out.println("和非 Map 比较 -> " + e1.equals("a=1"));
// => 和非 Map 比较 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#equals}}

## 参见

- {{Jref java.util.Hashtable#hashCode}} —— 与 equals 配套的哈希值
- {{Jref java.util.Hashtable#entrySet}} —— 遍历参与比较的映射
- {{Jref java.util.Hashtable#size}} —— 先按大小排除不等的表
- [`Hashtable`](../index.md) —— 这个类型的全部成员
