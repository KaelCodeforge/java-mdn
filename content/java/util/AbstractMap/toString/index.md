---
title: toString()
compat: java.util.AbstractMap#toString
---

# toString()

```java
public String toString()
```

## 描述

返回 map 的**字符串表示**。格式是：按 `entrySet()` 视图迭代器返回的顺序，把每个键值对写成 `键=值`，相邻映射之间用 `", "`（逗号和空格）分隔，整体用花括号 `"{}"` 包起来；键和值都按 `String.valueOf(Object)` 转成字符串。

几个细节：

- 空 map 返回 `"{}"`；
- 如果键或值就是 map **自身**，该位置输出 `"(this Map)"`，避免无限递归；
- `null` 键或值输出字面量 `null`；
- 顺序取决于具体 map 的 `entrySet()` 迭代顺序，`AbstractMap` 本身不规定顺序。

## 返回值

返回 `String`：形如 `{a=1, b=2}` 的字符串；空 map 返回 `"{}"`。每次调用都会重新拼接一个新字符串，不缓存。

## 示例

空 map、多条目、自引用与 `null` 键值的输出：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#toString -->
```java
ModifiableMap<String, Object> ts = new ModifiableMap<String, Object>();
System.out.println("空 map: " + ts.toString());
// => 空 map: {}
ts.put("a", 1);
ts.put("b", 2);
System.out.println("有映射: " + ts.toString());
// => 有映射: {a=1, b=2}
ts.put("self", ts);
ts.put(null, null);
System.out.println("自引用与 null: " + ts.toString());
// => 自引用与 null: {a=1, b=2, self=(this Map), null=null}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#toString}}

## 参见

- {{Jref java.util.AbstractMap#entrySet}} —— 输出的顺序由它的迭代器决定
- [`AbstractCollection#toString`](../../AbstractCollection/toString/index.md) —— 集合侧的同类格式
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
