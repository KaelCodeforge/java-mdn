---
title: equals()
compat: java.util.IdentityHashMap#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

将指定对象与当前 map 比较是否相等。当且仅当指定对象也是 map 且两个 map 表示完全相同的对象引用映射时返回 `true`。更正式地说，当且仅当 `this.entrySet().equals(m.entrySet())` 时，当前 map 与另一个 map `m` 相等。

由于这个 map 以引用相等来比较键值，当 `IdentityHashMap` 与普通 map 比较时，可能违反 `Object.equals` 约定的对称性和传递性；不过在多个 `IdentityHashMap` 实例之间，`Object.equals` 的约定是保证成立的。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>与当前 map 比较是否相等的对象。</dd>
</dl>

## 返回值

指定对象与当前 map 相等时返回 `true`，否则返回 `false`。与自身比较返回 `true`；与 `null` 或非 map 对象比较返回 `false`。键或值内容相等但引用不同时，两个 map 不相等。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#equals -->
```java
String ek = new String("k");
IdentityHashMap<String, String> ea = new IdentityHashMap<String, String>();
IdentityHashMap<String, String> eb = new IdentityHashMap<String, String>();
ea.put(ek, "v");
eb.put(ek, "v");
System.out.println("同一键值引用: " + ea.equals(eb));
// => 同一键值引用: true
IdentityHashMap<String, String> ec = new IdentityHashMap<String, String>();
ec.put(new String("k"), "v");
System.out.println("相等但不同键引用: " + ea.equals(ec));
// => 相等但不同键引用: false
System.out.println("自己和自己: " + ea.equals(ea));
// => 自己和自己: true
System.out.println("与 null: " + ea.equals(null));
// => 与 null: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#equals}}

## 参见

- {{Jref java.util.IdentityHashMap#hashCode}}：与 `equals` 配套的哈希约定
- {{Jref java.util.IdentityHashMap#entrySet}}：相等性基于条目集合
- [`IdentityHashMap`](../index.md)：这个类的全部成员
