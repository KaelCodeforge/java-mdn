---
title: containsKey()
compat: java.util.IdentityHashMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

判断指定的对象引用是否是这个 identity hash map 中的键。键按引用相等判断，内容相等但引用不同的对象不算命中。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>可能的键，按引用相等与 map 中的键比较。</dd>
</dl>

## 返回值

指定的对象引用是这个 map 的键时返回 `true`，否则返回 `false`。键被映射到 `null` 时同样返回 `true`；`null` 作为键也可以正常检查。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#contains-key -->
```java
String ck = new String("k");
IdentityHashMap<String, String> ckMap = new IdentityHashMap<String, String>();
ckMap.put(ck, "v");
System.out.println("同一引用: " + ckMap.containsKey(ck));
// => 同一引用: true
System.out.println("相等但不同引用: " + ckMap.containsKey(new String("k")));
// => 相等但不同引用: false
ckMap.put(null, "null-key");
System.out.println("null 键: " + ckMap.containsKey(null));
// => null 键: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#containsKey}}

## 参见

- {{Jref java.util.IdentityHashMap#containsValue}}：判断某个对象引用是否是值
- {{Jref java.util.IdentityHashMap#get}}：按键取值
- [`IdentityHashMap`](../index.md)：这个类的全部成员
