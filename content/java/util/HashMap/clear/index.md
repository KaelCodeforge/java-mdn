---
title: clear()
compat: java.util.HashMap#clear
---

# clear()

```java
public void clear()
```

## 描述

`HashMap` 的 **`clear`** 删除这个 map 中的全部映射，调用返回后 map 为空。

清空后 `size()` 变为 0、`isEmpty()` 为 `true`，所有键都查不到值，但 map 对象本身仍可继续使用，可以立刻再调用 `put` 写入新映射。与 `keySet`、`entrySet` 等视图的关系是双向的：通过视图删除条目也会反映到 map，而 `clear()` 之后这些视图自然变空。

## 返回值

没有返回值。

## 示例

**清空映射**

<!-- doctest java/util/HashMap/HashMapJob047.java#clear-basic -->
```java
HashMap<String, Integer> clearMap = new HashMap<String, Integer>();
clearMap.put("a", 1);
clearMap.put("b", 2);
System.out.println("清空前 size=" + clearMap.size());
// => 清空前 size=2
clearMap.clear();
System.out.println("清空后 size=" + clearMap.size() + "，isEmpty=" + clearMap.isEmpty());
// => 清空后 size=0，isEmpty=true
System.out.println("get(\"a\") -> " + clearMap.get("a"));
// => get("a") -> null
System.out.println("清空后再 put: " + clearMap.put("c", 3) + "，size=" + clearMap.size());
// => 清空后再 put: null，size=1
HashMap<String, Integer> alreadyEmpty = new HashMap<String, Integer>();
alreadyEmpty.clear();
System.out.println("对空 map 调 clear 也正常: size=" + alreadyEmpty.size());
// => 对空 map 调 clear 也正常: size=0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#clear}}

## 参见

- {{Jref java.util.HashMap#isEmpty}} —— 清空之后它返回 `true`
- {{Jref java.util.HashMap#size}} —— 清空之后它返回 0
- {{Jref java.util.HashMap#remove}} —— 只删除指定键的映射
- {{Jref java.util.HashMap#keySet}} —— 键的集合视图，清空后也为空
- [`HashMap`](../index.md) —— 这个类型的全部成员
