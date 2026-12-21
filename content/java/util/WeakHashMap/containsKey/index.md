---
title: containsKey()
compat: java.util.WeakHashMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

判断 `WeakHashMap` 是否包含指定键的映射。键相等按 `key == null ? k == null : key.equals(k)` 判断；`WeakHashMap` 支持 `null` 键，因此 `containsKey(null)` 也可能为 `true`。

查找时会顺便清理已失效的弱引用条目。即使某个键映射的值是 `null`，只要这条映射还在，`containsKey` 就返回 `true`；这正好可以用来区分“键不存在”和“键显式映射到 `null`”。反过来，由于键是弱引用，如果某个键已经没有外部强引用而被回收，它的条目随时可能消失，`containsKey` 的结果也可能从 `true` 变成 `false`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在于本表中的键。可以是 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：表中存在该键的映射时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#containsKey -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put(null, 0);
System.out.println("containsKey(甲): " + map.containsKey("甲"));
// => containsKey(甲): true
System.out.println("containsKey(丙): " + map.containsKey("丙"));
// => containsKey(丙): false
System.out.println("containsKey(null): " + map.containsKey(null));
// => containsKey(null): true
map.remove(null);
System.out.println("移除 null 键后 containsKey(null): " + map.containsKey(null));
// => 移除 null 键后 containsKey(null): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#containsKey}}

## 参见

- {{Jref java.util.WeakHashMap#get}}：按值区分“不存在”和“值为 null”
- {{Jref java.util.WeakHashMap#containsValue}}：检查值是否存在
- {{Jref java.util.WeakHashMap#keySet}}：直接获取键的视图
- [`WeakHashMap`](../index.md)：这个类型的全部成员
