---
title: containsValue()
compat: java.util.WeakHashMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

判断 `WeakHashMap` 是否把一个或多个键映射到指定值。值相等通过 `value.equals(e.value)` 判断；`WeakHashMap` 支持 `null` 值，传入 `null` 时会检查表中是否存在值显式为 `null` 的条目。

与键不同，值是被普通强引用持有的，不会被垃圾回收器单独清除；但条目本身仍会随键被回收而消失。遍历查找时会跳过已失效的条目。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查是否存在于本表中的值。可以是 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：表中至少有一个键映射到该值时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#containsValue -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", null);
System.out.println("containsValue(1): " + map.containsValue(1));
// => containsValue(1): true
System.out.println("containsValue(2): " + map.containsValue(2));
// => containsValue(2): false
System.out.println("存在显式 null 值时 containsValue(null): " + map.containsValue(null));
// => 存在显式 null 值时 containsValue(null): true
map.remove("乙");
System.out.println("移除后 containsValue(null): " + map.containsValue(null));
// => 移除后 containsValue(null): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#containsValue}}

## 参见

- {{Jref java.util.WeakHashMap#containsKey}}：检查键是否存在
- {{Jref java.util.WeakHashMap#values}}：值的集合视图
- [`WeakHashMap`](../index.md)：这个类型的全部成员
