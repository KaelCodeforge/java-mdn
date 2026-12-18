---
title: put()
compat: java.util.WeakHashMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

把指定值与指定键关联到本 map 中。如果 map 之前已经包含该键的映射，旧值会被替换。

键是弱引用：新条目以弱引用的形式指向键，一旦键不再被普通强引用指向，它就可能被垃圾回收器回收，条目随之自动消失。`WeakHashMap` 同时支持 `null` 键和 `null` 值；键相等按 `key == null ? k == null : key.equals(k)` 判断。写入时会顺带清理已失效的弱引用条目。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>与指定值关联的键。可以是 <code>null</code>；注意调用方应保证在需要这条映射期间，该键仍有强引用可达，否则条目可能随时被回收。</dd>
<dt><code>value</code></dt>
<dd>与指定键关联的值。可以是 <code>null</code>。值被强引用持有，不应直接或间接反向强引用自己的键，否则键无法被回收。</dd>
</dl>

## 返回值

返回 `V`：该键之前关联的值；如果之前没有该键的映射则返回 `null`。返回 `null` 也可能表示之前显式关联的值就是 `null`，两种情况无法仅靠返回值区分。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#put-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
System.out.println("首次 put 返回: " + map.put("甲", 1));
// => 首次 put 返回: null
System.out.println("覆盖 put 返回旧值: " + map.put("甲", 2) + "，新值: " + map.get("甲"));
// => 覆盖 put 返回旧值: 1，新值: 2
System.out.println("put(null, 0) 返回: " + map.put(null, 0) + "，get(null): " + map.get(null));
// => put(null, 0) 返回: null，get(null): 0
map.put("空", null);
System.out.println("把 null 值覆盖成 5，put 返回: " + map.put("空", 5));
// => 把 null 值覆盖成 5，put 返回: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#put}}

## 参见

- {{Jref java.util.WeakHashMap#get}}：读取映射的值
- {{Jref java.util.WeakHashMap#putAll}}：批量写入另一个 map 的映射
- {{Jref java.util.WeakHashMap#remove}}：删除映射并返回旧值
- [`WeakHashMap`](../index.md)：这个类型的全部成员
