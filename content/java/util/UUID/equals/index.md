---
title: equals()
compat: java.util.UUID#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

把此对象与指定对象比较是否相等。当且仅当参数不为 `null`、是一个 `UUID` 对象、具有相同的变体，并且与本 UUID 逐位包含相同的值时，结果才为 `true`。

比较的是两个 64 位字段的原始位，与字符串形式的大小写无关，也不做任何宽松匹配（例如 `UUID` 对象与它的字符串表示永远不相等）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此 UUID 比较的对象。</dd>
</dl>

## 返回值

两个对象表示同一个 UUID（两个 64 位值逐位相同）时返回 `true`；参数为 `null`、不是 `UUID` 类型或位不同时返回 `false`。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#equals-bits -->
```java
UUID sameA = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
UUID sameB = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
UUID other = UUID.fromString("123e4567-e89b-12d3-a456-426614174001");
System.out.println("大小写不同但内容相同 -> " + sameA.equals(sameB));
// => 大小写不同但内容相同 -> true
System.out.println("只在最低位不同 -> " + sameA.equals(other));
// => 只在最低位不同 -> false
System.out.println("与 null 比 -> " + sameA.equals(null));
// => 与 null 比 -> false
System.out.println("与字符串比 -> " + sameA.equals(sameA.toString()));
// => 与字符串比 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#equals}}

## 参见

- {{Jref java.util.UUID#hashCode}} —— 相等则哈希值一定相同
- {{Jref java.util.UUID#compareTo}} —— 按位有序比较
- [`UUID`](../index.md) —— 这个类的全部成员
