---
title: isEmpty()
compat: java.util.HashMap#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`HashMap` 的 **`isEmpty`** 判断这个 map 中是否不包含任何键值映射：为空返回 `true`，否则返回 `false`。

它等价于 `size() == 0`，只是读起来更直接。新建的 map、调用 {{Jref java.util.HashMap#clear}} 之后、或者删除了最后一个条目的 map 都返回 `true`；只要放入了至少一个条目（包括键是 `null` 或值是 `null` 的条目）就返回 `false`。

## 返回值

如果这个 map 不包含任何键值映射，返回 `true`；否则返回 `false`。判断是常数时间操作，不会遍历条目。

## 示例

**空与非空的判断**

<!-- doctest java/util/HashMap/HashMapJob047.java#isEmpty-basic -->
```java
HashMap<String, Integer> ie = new HashMap<String, Integer>();
System.out.println("新建 isEmpty -> " + ie.isEmpty());
// => 新建 isEmpty -> true
ie.put("a", 1);
System.out.println("put 后 isEmpty -> " + ie.isEmpty());
// => put 后 isEmpty -> false
ie.remove("a");
System.out.println("remove 后 isEmpty -> " + ie.isEmpty());
// => remove 后 isEmpty -> true
ie.put("b", 2);
ie.clear();
System.out.println("clear 后 isEmpty -> " + ie.isEmpty());
// => clear 后 isEmpty -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#isEmpty}}

## 参见

- {{Jref java.util.HashMap#size}} —— 返回键值映射的数量
- {{Jref java.util.HashMap#clear}} —— 删除全部映射
- {{Jref java.util.HashMap#put}} —— 存入键值对
- [`HashMap`](../index.md) —— 这个类型的全部成员
