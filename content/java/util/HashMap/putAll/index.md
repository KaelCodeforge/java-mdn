---
title: putAll()
compat: java.util.HashMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`HashMap` 的 **`putAll`** 把指定 map 中的全部映射复制到当前 map 中。

对于参数 map 中的每个键值对，效果相当于在当前 map 上依次调用 {{Jref java.util.HashMap#put}}：当前 map 已有的同键映射会被参数 map 中的值覆盖，当前 map 独有的条目保持不变。传入空 map 不会改变当前 map。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制到当前 map 中的映射集合，不能为 <code>null</code>；其中的键值对逐个放入当前 map，同键的旧值会被覆盖。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `map` 为 `null` | `NullPointerException` |

## 示例

**复制与覆盖已有映射**

<!-- doctest java/util/HashMap/HashMapJob047.java#putAll-basic -->
```java
HashMap<String, Integer> pa = new HashMap<String, Integer>();
pa.put("a", 1);
Map<String, Integer> more = new HashMap<String, Integer>();
more.put("b", 2);
more.put("a", 100);
pa.putAll(more);
System.out.println("putAll 后（a 被覆盖） -> " + new TreeMap<String, Integer>(pa));
// => putAll 后（a 被覆盖） -> {a=100, b=2}
pa.putAll(new HashMap<String, Integer>());
System.out.println("putAll 空 map 后 size -> " + pa.size());
// => putAll 空 map 后 size -> 2
try {
    pa.putAll(null);
} catch (NullPointerException ex) {
    System.out.println("putAll(null) -> " + ex.getClass().getSimpleName());
// => putAll(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#putAll}}

## 参见

- {{Jref java.util.HashMap#put}} —— 放入单个键值对
- {{Jref java.util.HashMap#HashMap}} —— 从已有 `Map` 构造一个副本
- {{Jref java.util.HashMap#clear}} —— 删除全部映射
- [`HashMap`](../index.md) —— 这个类型的全部成员
