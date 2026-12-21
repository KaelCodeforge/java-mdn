---
title: remove()
compat: java.util.HashMap#remove
---

# remove()

```java
public V remove(Object key)
public boolean remove(Object key, Object value)
```

## 描述

`HashMap` 的 **`remove`** 有两个重载：`remove(Object key)` 删除指定键的映射并返回旧值；`remove(Object key, Object value)` 只在键当前映射到指定值时删除该条目，返回是否删除成功。

单参数重载若键不存在则什么也不做，返回 `null`；如果键存在但旧值就是 `null`，同样返回 `null`，需要区分时可在删除前用 {{Jref java.util.HashMap#containsKey}} 判断。删除一个键不会影响其他键的映射。

双参数重载相当于「先判断键存在且当前值与 `value` 相等，再删除」：比较使用 `equals`，键或值都可以是 `null`；键不存在、值不匹配时返回 `false` 且不修改 map。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要删除其映射的键（或双参数重载中要检查的键）；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>value</code></dt>
<dd>双参数重载中期望该键当前关联的值；仅当键当前映射到的值与它 <code>equals</code> 相等时才删除，可以为 <code>null</code>。</dd>
</dl>

## 返回值

`remove(Object key)` 返回该键之前关联的值；如果之前没有该键的映射，返回 `null`（返回 `null` 也可能表示该键之前映射到 `null`）。

`remove(Object key, Object value)` 返回 `boolean`：如果该键存在且当前的映射值等于 `value`，删除映射并返回 `true`；否则返回 `false`。

## 示例

**按值删除与条件删除**

<!-- doctest java/util/HashMap/HashMapJob047.java#remove-basic -->
```java
HashMap<String, Integer> rm = new HashMap<String, Integer>();
rm.put("a", 1);
rm.put("b", 2);
rm.put("c", 3);
rm.put("nullVal", null);
System.out.println("remove(\"a\") 返回旧值 -> " + rm.remove("a"));
// => remove("a") 返回旧值 -> 1
System.out.println("remove 不存在的键 -> " + rm.remove("z"));
// => remove 不存在的键 -> null
System.out.println("对映射到 null 的键 remove -> " + rm.remove("nullVal") + "，containsKey -> " + rm.containsKey("nullVal"));
// => 对映射到 null 的键 remove -> null，containsKey -> false
System.out.println("remove(b, 99) 值不匹配 -> " + rm.remove("b", 99));
// => remove(b, 99) 值不匹配 -> false
System.out.println("remove(b, 2) 值匹配 -> " + rm.remove("b", 2));
// => remove(b, 2) 值匹配 -> true
System.out.println("remove(missing, null) -> " + rm.remove("missing", null));
// => remove(missing, null) -> false
rm.put("n", null);
System.out.println("remove(n, null) 删除 null 值映射 -> " + rm.remove("n", null));
// => remove(n, null) 删除 null 值映射 -> true
System.out.println("剩余 -> " + new TreeMap<String, Integer>(rm));
// => 剩余 -> {c=3}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#remove-Object, java.util.HashMap#remove-Object-Object}}

## 参见

- {{Jref java.util.HashMap#clear}} —— 删除全部映射
- {{Jref java.util.HashMap#replace}} —— 条件替换值
- {{Jref java.util.HashMap#put}} —— 存入键值对
- {{Jref java.util.HashMap#containsKey}} —— 删除前判断键是否存在
- {{Jref java.util.Map#remove}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
