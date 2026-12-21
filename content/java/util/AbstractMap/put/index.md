---
title: put()
compat: java.util.AbstractMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

把指定的值与指定的键关联起来（可选操作）。如果 map 之前已包含该键的映射，则用指定的值替换旧值。（按照官方定义，当且仅当 `m.containsKey(k)` 会返回 `true` 时，称 map `m` 包含键 `k` 的映射。）

`AbstractMap` 的**实现说明（@implSpec）：默认实现总是抛出 `UnsupportedOperationException`**，以此表示“这个 map 不支持修改”。想得到可修改的 map，子类必须重写 `put`，并让 `entrySet().iterator()` 支持 `remove()`。

重写后应遵循 `Map.put` 的约定：如果键已存在，用新值替换旧值并返回旧值；如果键不存在，新增一条映射并返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与值关联的键。</dd>
<dt><code>value</code></dt>
<dd>要与键关联的值。</dd>
</dl>

## 返回值

返回 `V`：按 `Map.put` 的约定，返回该键**之前关联的值**；如果之前没有该键的映射，返回 `null`（如果之前的值可以是 `null`，返回值无法区分这两种情况）。`AbstractMap` 的默认实现不返回任何值，它总是抛出 `UnsupportedOperationException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 默认实现：子类没有重写 `put` | `UnsupportedOperationException`，不带消息 |
| 指定的键或值的类不允许存入此 map | `ClassCastException` |
| 指定的键或值为 `null`，且此 map 不允许 `null` 键或值 | `NullPointerException` |
| 指定的键或值的某个属性不允许存入此 map | `IllegalArgumentException` |

后三项是 `Map.put` 约定允许具体实现抛出的：默认实现直接抛异常，不会走到检查键值的那一步。

## 示例

未重写 `put` 的 `SimpleMap` 抛异常；重写了 `put` 的 `ModifiableMap` 可以新增映射并返回旧值：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#put -->
```java
SimpleMap<String, Integer> readonly = new SimpleMap<String, Integer>();
readonly.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
try {
    readonly.put("b", 2);
} catch (UnsupportedOperationException e) {
    System.out.println("未重写 put 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 未重写 put 抛: UnsupportedOperationException，消息: null
}
ModifiableMap<String, Integer> pm = new ModifiableMap<String, Integer>();
System.out.println("新键 put 返回: " + pm.put("a", 1));
// => 新键 put 返回: null
System.out.println("已有键 put 返回旧值: " + pm.put("a", 2) + "，现在是 " + pm.get("a"));
// => 已有键 put 返回旧值: 1，现在是 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#put}}

## 参见

- {{Jref java.util.AbstractMap#putAll}} —— 批量写入另一个 map 的全部映射
- {{Jref java.util.AbstractMap#remove}} —— 删除映射
- {{Jref java.util.AbstractMap#get}} —— 按键取值
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
