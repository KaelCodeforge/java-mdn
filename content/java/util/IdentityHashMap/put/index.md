---
title: put()
compat: java.util.IdentityHashMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

在 identity hash map 中把指定值与指定键关联。如果 map 此前已经包含该键的映射（键按引用相等判断），旧值会被替换。内容相等但引用不同的另一个对象会被当作不同的键，各自保存一条映射。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>与指定值关联的键；按对象身份（==）与已有键比较。</dd>
<dt><code>value</code></dt>
<dd>与指定键关联的值。</dd>
</dl>

## 返回值

返回该键此前关联的值；如果此前没有该键的映射则返回 `null`。返回 `null` 也可能表示该键此前被显式映射到 `null`。返回的是值引用本身，不做复制。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#put -->
```java
String p1 = new String("a");
String p2 = new String("a");
IdentityHashMap<String, String> putMap = new IdentityHashMap<String, String>();
System.out.println("首次 put 返回: " + putMap.put(p1, "1"));
// => 首次 put 返回: null
System.out.println("同引用再 put 返回旧值: " + putMap.put(p1, "2"));
// => 同引用再 put 返回旧值: 1
System.out.println("相等但不同引用 put 返回: " + putMap.put(p2, "3"));
// => 相等但不同引用 put 返回: null
System.out.println("size: " + putMap.size() + ", p1 -> " + putMap.get(p1) + ", p2 -> " + putMap.get(p2));
// => size: 2, p1 -> 2, p2 -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#put}}

## 参见

- {{Jref java.util.IdentityHashMap#get}}：按键取值
- {{Jref java.util.IdentityHashMap#remove}}：移除键的映射并返回旧值
- [`IdentityHashMap`](../index.md)：这个类的全部成员
