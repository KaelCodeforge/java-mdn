---
title: handleKeySet()
compat: java.util.ListResourceBundle#handleKeySet
---

# handleKeySet()

```java
protected Set<String> handleKeySet()
```

## 描述

`handleKeySet` 返回一个 `Set`，只包含**本资源包自己**拥有的键，不包含父包的键。

## 返回值

返回 `Set<String>`，内容是 `getContents()` 中定义的全部键，不包含父包的键。它是受保护方法，供 `ResourceBundle.keySet()` 实现按需调用；子类可以重写它来直接返回预先算好的键集。

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#handleKeySet-basic -->
```java
Messages parent = new Messages();
Messages_fr child = new Messages_fr();
child.attach(parent);
System.out.println("子包 handleKeySet 只含本包键 -> " + child.ownKeys());
// => 子包 handleKeySet 只含本包键 -> [greeting]
System.out.println("不含父包的 answer -> " + !child.ownKeys().contains("answer"));
// => 不含父包的 answer -> true
System.out.println("父包 handleKeySet -> " + new TreeSet<String>(parent.ownKeys()));
// => 父包 handleKeySet -> [answer, greeting, ok, onlyInBase]
System.out.println("直接取子包缺失的键走父包 -> " + child.getObject("answer"));
// => 直接取子包缺失的键走父包 -> 42
```
<!-- /doctest -->

与 `getKeys()` 的区别在于：`getKeys()` 会把父包的键一并枚举出来，而 `handleKeySet()` 只反映本包自有的键。

## 版本兼容性

{{Compat java.util.ListResourceBundle#handleKeySet}}

## 参见

- {{Jref java.util.ListResourceBundle#getKeys}} —— 包含父包键的枚举
- {{Jref java.util.ListResourceBundle#getContents}} —— 本包键值对来源
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员
