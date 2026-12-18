---
title: singletonMap()
compat: java.util.Collections#singletonMap
---

# singletonMap()

```java
public static Map<K, V> singletonMap(K key, V value)
```

## 描述

`Collections.singletonMap` 返回一个**不可变**的 `Map`，里面只包含指定的一个键值映射，相当于“一个条目的常量 Map”。返回的 Map 可序列化。

它适合表示“只有一项的映射”，例如把单个配置项交给只接受 `Map` 参数的方法，或者返回只有一个元素的查询结果。返回的 Map 不支持 `put`、`remove`、`clear` 等任何修改操作，调用会抛 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要存入返回 Map 的唯一键。</dd>
<dt><code>value</code></dt>
<dd>返回的 Map 中键 <code>key</code> 映射到的值。</dd>
</dl>

## 返回值

返回一个只包含 `key` 到 `value` 这一组映射的不可变 `Map`。它新建一个包装对象，不是某个已有 Map 的视图；`get` 只对 `key` 返回 `value`，对其他键返回 `null`。

## 示例

**基本用法**

<!-- doctest java/util/Collections/CollectionsJob013.java#singletonMap-basic -->
```java
Map<String, Integer> single = Collections.singletonMap("one", 1);
System.out.println("size = " + single.size());
// => size = 1
System.out.println("get(one) = " + single.get("one"));
// => get(one) = 1
System.out.println("get(two) = " + single.get("two"));
// => get(two) = null
System.out.println("keySet = " + single.keySet());
// => keySet = [one]
System.out.println("toString = " + single);
// => toString = {one=1}
System.out.println("equals 同内容 map = " + single.equals(Collections.singletonMap("one", 1)));
// => equals 同内容 map = true
```
<!-- /doctest -->

**不可修改**

<!-- doctest java/util/Collections/CollectionsJob013.java#singletonMap-immutable -->
```java
Map<String, Integer> fixed = Collections.singletonMap("one", 1);
try {
    fixed.put("two", 2);
} catch (UnsupportedOperationException e) {
    System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
}
try {
    fixed.remove("one");
} catch (UnsupportedOperationException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> UnsupportedOperationException
}
try {
    fixed.clear();
} catch (UnsupportedOperationException e) {
    System.out.println("clear -> " + e.getClass().getSimpleName());
// => clear -> UnsupportedOperationException
}
try {
    fixed.putAll(Collections.singletonMap("two", 2));
} catch (UnsupportedOperationException e) {
    System.out.println("putAll -> " + e.getClass().getSimpleName());
// => putAll -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#singletonMap}}

## 参见

- {{Jref java.util.Collections#singletonList}}：只含一个元素的不可变列表
- {{Jref java.util.Collections#singleton}}：只含一个元素的不可变集合
- {{Jref java.util.Collections#unmodifiableMap}}：把已有 Map 包成不可变视图
- [`Collections`](../index.md)：这个类型的全部成员
