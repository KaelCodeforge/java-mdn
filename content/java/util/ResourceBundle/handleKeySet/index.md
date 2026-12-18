---
title: handleKeySet()
compat: java.util.ResourceBundle#handleKeySet
---

# handleKeySet()

```java
protected Set<String> handleKeySet()
```

## 描述

`ResourceBundle` 的 **`handleKeySet`** 方法返回**只包含在本资源包中**的键的集合，不含父包的键。默认实现遍历 {{Jref java.util.ResourceBundle#getKeys}} 返回的键，跳过 {{Jref java.util.ResourceBundle#handleGetObject}} 返回 `null` 的那些，并把算好的 `Set` 缓存在实例里；子类可以重写它以获得更快的实现。默认实现的具体步骤：

1. 调用 `getKeys()` 取得候选键（某个子类的 `getKeys()` 可能同时包含父包的键）；
2. 对每个键调用 `handleGetObject(key)`，只保留返回值非 `null` 的键；
3. 把得到的 `HashSet` 保存在实例字段里，后续调用直接返回同一个 `Set` 对象，不再重复计算。

- 这是 `protected` 方法，供 {{Jref java.util.ResourceBundle#containsKey}} 和 {{Jref java.util.ResourceBundle#keySet}} 沿父链遍历时调用，也可以由子类暴露给外部使用。
- 重写时只需要返回本包自己的键，**不要**包含父包的键，父链的合并由 `containsKey` / `keySet` 完成。
- 默认实现的结果会被永久缓存，如果资源包内容在运行时变化，重写版本需要自己决定是否缓存。`ListResourceBundle` 已经重写了它，直接返回自身内容表的键集合。
- 注意返回的集合不应被调用方修改，重写实现一般返回不可变集合或防御性副本更稳妥。

## 返回值

返回 `Set<String>`：只属于这个 `ResourceBundle` 自身（不包含父包）的键集合。对默认实现连续调用两次，拿到的是**同一个** `Set` 引用（`==` 成立）。

## 示例

**默认实现：只保留本包有效键并缓存结果**

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#handleKeySet-default -->
```java
MapBundle hBase = new MapBundle("parentOnly", "p");
MapBundle hChild = new MapBundle("a", "1", "b", "2", "ghost", null);
hChild.attach(hBase);
Set<String> first = hChild.ownKeySet();
Set<String> second = hChild.ownKeySet();
System.out.println("默认 handleKeySet 只含本包有效键 -> " + new TreeSet<String>(first));
// => 默认 handleKeySet 只含本包有效键 -> [a, b]
System.out.println("getKeys 里有 ghost 但 handleGetObject 返回 null，被排除 -> " + !first.contains("ghost"));
// => getKeys 里有 ghost 但 handleGetObject 返回 null，被排除 -> true
System.out.println("不含父包键 parentOnly -> " + !first.contains("parentOnly"));
// => 不含父包键 parentOnly -> true
System.out.println("结果被缓存，两次调用返回同一个 Set -> " + (first == second));
// => 结果被缓存，两次调用返回同一个 Set -> true
```
<!-- /doctest -->

示例里 `MapBundle` 的 `getKeys()` 同时列出了父包的 `parentOnly` 和本包里值为 `null` 的 `ghost`：前者在本包 `handleGetObject` 返回 `null`，后者同样返回 `null`，所以默认 `handleKeySet()` 把两者都过滤掉了，只剩 `[a, b]`，并且两次调用返回同一个 `Set`。

**重写：直接返回预先算好的集合**

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#handleKeySet-override -->
```java
FastKeySetBundle fast = new FastKeySetBundle();
fast.attach(new MapBundle("parentOnly", "p"));
Set<String> s1 = fast.ownKeySet();
Set<String> s2 = fast.ownKeySet();
System.out.println("重写后的 handleKeySet -> " + new TreeSet<String>(s1));
// => 重写后的 handleKeySet -> [x, y]
System.out.println("两次调用返回同一个 Set -> " + (s1 == s2));
// => 两次调用返回同一个 Set -> true
System.out.println("不含父包键 parentOnly -> " + !s1.contains("parentOnly"));
// => 不含父包键 parentOnly -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ResourceBundle#handleKeySet}}

## 参见

- {{Jref java.util.ResourceBundle#keySet}} —— 汇总本包与所有父包的键
- {{Jref java.util.ResourceBundle#containsKey}} —— 利用 `handleKeySet` 判断键是否存在
- {{Jref java.util.ResourceBundle#getKeys}} —— 默认实现的键来源
- {{Jref java.util.ResourceBundle#handleGetObject}} —— 默认实现用它过滤无效键
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
