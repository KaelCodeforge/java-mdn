---
title: containsKey()
compat: java.util.HashMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

`HashMap` 的 **`containsKey`** 判断这个 map 中是否存在指定键的映射；存在返回 `true`，否则返回 `false`。

判断按 `equals` 进行：只要有一个已存入的键与 `key` 相等（`null` 键与 `null` 视为相等），就认为存在映射。因此用新建的、内容相同的字符串对象去查，也能命中已有的键。

与 {{Jref java.util.HashMap#get}} 不同，`containsKey` 不看值是什么：即使该键被映射到 `null`，`containsKey` 依然返回 `true`。`HashMap` 允许 `null` 键，`containsKey(null)` 不会抛异常。查找是常数时间操作。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要测试是否存在于这个 map 中的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
</dl>

## 返回值

如果 map 中包含指定键的映射，返回 `true`；否则返回 `false`。键映射到 `null` 也算包含映射，返回 `true`。

## 示例

**判断键是否存在**

<!-- doctest java/util/HashMap/HashMapJob047.java#containsKey-basic -->
```java
HashMap<String, Integer> ck = new HashMap<String, Integer>();
ck.put("a", 1);
ck.put(null, 2);
ck.put("nullVal", null);
System.out.println("containsKey(\"a\") -> " + ck.containsKey("a"));
// => containsKey("a") -> true
System.out.println("containsKey(\"missing\") -> " + ck.containsKey("missing"));
// => containsKey("missing") -> false
System.out.println("containsKey(null) -> " + ck.containsKey(null));
// => containsKey(null) -> true
System.out.println("值为 null 但键存在 -> " + ck.containsKey("nullVal"));
// => 值为 null 但键存在 -> true
System.out.println("内容相同的新 String 也能命中 -> " + ck.containsKey(new String("a")));
// => 内容相同的新 String 也能命中 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#containsKey}}

## 参见

- {{Jref java.util.HashMap#containsValue}} —— 判断某个值是否被至少一个键映射
- {{Jref java.util.HashMap#get}} —— 取出键对应的值
- {{Jref java.util.HashMap#put}} —— 存入键值对
- {{Jref java.util.HashMap#remove}} —— 删除指定键的映射
- [`HashMap`](../index.md) —— 这个类型的全部成员
