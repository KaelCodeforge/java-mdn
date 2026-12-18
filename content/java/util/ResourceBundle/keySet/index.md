---
title: keySet()
compat: java.util.ResourceBundle#keySet
---

# keySet()

```java
public Set<String> keySet()
```

## 描述

`ResourceBundle` 的 **`keySet`** 方法返回包含本资源包**及其所有父包**全部键的 `Set<String>`。它和 {{Jref java.util.ResourceBundle#getKeys}} 覆盖的键范围相同，但返回的是集合，可以直接用 `contains`、遍历或交给 `TreeSet` 排序。

`keySet()` 从当前包开始沿 {{Jref java.util.ResourceBundle#parent}} 链逐级调用 {{Jref java.util.ResourceBundle#handleKeySet}} 并合并结果，因此不会因为父包里的同名键抛错或重复。元素的遍历顺序取决于 `HashSet`，不保证稳定；需要有序输出时可以自己包一层 `TreeSet`。要判断单个键是否存在，用 {{Jref java.util.ResourceBundle#containsKey}} 更直接。

## 返回值

返回 `Set<String>`：本资源包与父包里所有键的并集。每次调用都会新建并返回一个 `HashSet`（不是内部缓存的集合），修改返回的集合不会影响资源包；父子包中同名的键只出现一次。没有父包时，集合内容就是 `handleKeySet()` 的结果。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#keySet-basic -->
```java
ResourceBundle frSet = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
Set<String> all = new TreeSet<String>(frSet.keySet());
System.out.println("keySet（含父包）-> " + all);
// => keySet（含父包）-> [colors, count, empty, greeting, ok]
System.out.println("size -> " + frSet.keySet().size());
// => size -> 5
```
<!-- /doctest -->

示例里的法语资源包只定义了自己的 `greeting` 和 `ok`，`keySet()` 把父包 `Messages` 的 `colors`、`count`、`empty` 一并合并进来，一共 5 个键。

## 版本兼容性

{{Compat java.util.ResourceBundle#keySet}}

## 参见

- {{Jref java.util.ResourceBundle#getKeys}} —— 同样覆盖父包的键枚举
- {{Jref java.util.ResourceBundle#handleKeySet}} —— 只返回本包包含的键
- {{Jref java.util.ResourceBundle#containsKey}} —— 判断单个键是否在链上
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
