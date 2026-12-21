---
title: remove()
compat: java.util.IdentityHashMap#remove
---

# remove()

```java
public V remove(Object key)
```

## 描述

如果存在该键的映射（键按引用相等判断），就从 map 中移除它。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要从中移除映射的键，按对象身份（==）匹配。</dd>
</dl>

## 返回值

返回该键此前关联的值；如果此前没有该键的映射则返回 `null`。返回 `null` 也可能表示该键此前被显式映射到 `null`，此时调用后该键确实已被移除（可用 `containsKey` 确认）。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#remove -->
```java
String rk = new String("k");
IdentityHashMap<String, String> rm = new IdentityHashMap<String, String>();
rm.put(rk, "v");
System.out.println("remove 返回旧值: " + rm.remove(rk));
// => remove 返回旧值: v
System.out.println("再次 remove: " + rm.remove(rk));
// => 再次 remove: null
rm.put(rk, null);
System.out.println("映射为 null 时 remove 返回: " + rm.remove(rk) + ", 之后 containsKey: " + rm.containsKey(rk));
// => 映射为 null 时 remove 返回: null, 之后 containsKey: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#remove}}

## 参见

- {{Jref java.util.IdentityHashMap#put}}：写入映射
- {{Jref java.util.IdentityHashMap#clear}}：清空所有映射
- [`IdentityHashMap`](../index.md)：这个类的全部成员
