---
title: containsValue()
compat: java.util.HashMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

`HashMap` 的 **`containsValue`** 判断这个 map 是否把一个或多个键映射到了指定值；是则返回 `true`，否则返回 `false`。

比较使用 `equals`：只要 map 中存在某个条目的值与 `value` 相等（`null` 值与 `null` 视为相等），就返回 `true`。`HashMap` 允许 `null` 值，所以 `containsValue(null)` 是合法的，用来检查是否有某个键映射到了 `null`。

和按哈希定位键的 {{Jref java.util.HashMap#containsKey}} 不同，值没有单独的索引，所以 `containsValue` 需要线性扫描全部条目，耗时与 map 的大小成正比。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要测试其是否存在于此 map 中的值；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
</dl>

## 返回值

如果 map 中有一个或多个键映射到指定值，返回 `true`；否则返回 `false`。空 map 对任何值（包括 `null`）都返回 `false`。

## 示例

**判断某个值是否被映射**

<!-- doctest java/util/HashMap/HashMapJob047.java#containsValue-basic -->
```java
HashMap<String, Integer> cv = new HashMap<String, Integer>();
System.out.println("空 map containsValue(1) -> " + cv.containsValue(1));
// => 空 map containsValue(1) -> false
cv.put("a", 1);
cv.put("b", 2);
cv.put("nullVal", null);
System.out.println("containsValue(2) -> " + cv.containsValue(2));
// => containsValue(2) -> true
System.out.println("containsValue(99) -> " + cv.containsValue(99));
// => containsValue(99) -> false
System.out.println("用相等的 Integer 对象 -> " + cv.containsValue(new Integer(1)));
// => 用相等的 Integer 对象 -> true
System.out.println("containsValue(null) -> " + cv.containsValue(null));
// => containsValue(null) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#containsValue}}

## 参见

- {{Jref java.util.HashMap#containsKey}} —— 判断某个键是否存在映射
- {{Jref java.util.HashMap#get}} —— 按键取值
- {{Jref java.util.HashMap#put}} —— 存入键值对
- {{Jref java.util.HashMap#entrySet}} —— 遍历全部键值对
- [`HashMap`](../index.md) —— 这个类型的全部成员
