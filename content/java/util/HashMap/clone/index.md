---
title: clone()
compat: java.util.HashMap#clone
---

# clone()

```java
public Object clone()
```

## 描述

`HashMap` 的 **`clone`** 返回这个 `HashMap` 实例的浅拷贝：键和值对象本身不会被克隆。

新 map 与原 map 是两个独立对象，键值对集合相等（`equals` 为 `true`），对新 map 做增删改不会影响原 map，反之亦然。但「浅」体现在键和值上：如果值是可变对象（如 `StringBuilder`、数组、集合），新 map 里存的仍是同一个引用，通过任一 map 修改该对象，两边看到的变化是一样的。需要互不影响时应自行深拷贝值对象。

## 返回值

返回这个 map 的浅拷贝，类型声明为 `Object`，实际对象是 `HashMap`，使用时可强转为 `HashMap<K, V>`。返回的是新对象，`clone() == 原 map` 为 `false`，但它的内容与原 map 相等；键和值本身不复制，仍是原来的引用。

## 示例

**浅拷贝的独立性与共享引用**

<!-- doctest java/util/HashMap/HashMapJob047.java#clone-shallow -->
```java
HashMap<String, StringBuilder> original = new HashMap<String, StringBuilder>();
StringBuilder shared = new StringBuilder("hi");
original.put("k", shared);
@SuppressWarnings("unchecked")
HashMap<String, StringBuilder> cloned = (HashMap<String, StringBuilder>) original.clone();
System.out.println("cloned == original -> " + (cloned == original));
// => cloned == original -> false
System.out.println("cloned.equals(original) -> " + cloned.equals(original));
// => cloned.equals(original) -> true
System.out.println("value 是同一个对象（浅拷贝） -> " + (cloned.get("k") == original.get("k")));
// => value 是同一个对象（浅拷贝） -> true
shared.append("!");
System.out.println("改原 value 后副本也变 -> " + cloned.get("k"));
// => 改原 value 后副本也变 -> hi!
cloned.put("k2", new StringBuilder("new"));
System.out.println("副本新增键不影响原 map -> " + new TreeSet<String>(original.keySet()));
// => 副本新增键不影响原 map -> [k]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#clone}}

## 参见

- {{Jref java.util.HashMap#putAll}} —— 把另一张 map 的映射全部放入当前 map
- {{Jref java.util.HashMap#entrySet}} —— 遍历拷贝出来的全部条目
- {{Jref java.util.HashMap#clear}} —— 清空 map
- [`HashMap`](../index.md) —— 这个类型的全部成员
