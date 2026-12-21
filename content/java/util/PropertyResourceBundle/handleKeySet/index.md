---
title: handleKeySet()
compat: java.util.PropertyResourceBundle#handleKeySet
---

# handleKeySet()

```java
protected Set<String> handleKeySet()
```

## 描述

返回**只属于本资源包**的键集合，不包含父资源包里的键。它覆盖了 `ResourceBundle.handleKeySet()`，供 `ResourceBundle.keySet()` 合并父链键时使用。

方法受保护，通常由子类或包内代码调用；正常取值时直接用 `ResourceBundle` 公开的 `keySet()` 即可。典型情况下，返回值直接对应属性文件里出现的那些键。

## 返回值

只包含本资源包自身键的 `Set<String>`，不包含父资源包中的键。

## 示例

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#handle-key-set -->
```java
ResourceBundle keyParent = new PropertyResourceBundle(new StringReader("shared=from-parent\nonlyParent=p\n"));
ChildBundle keyChild = new ChildBundle(new StringReader("shared=from-child\nonlyChild=c\n"), keyParent);
System.out.println("子包自己的键: " + new TreeSet<String>(keyChild.handleKeySetPublic()));
// => 子包自己的键: [onlyChild, shared]
System.out.println("父包的键不在其中: " + keyChild.handleKeySetPublic().contains("onlyParent"));
// => 父包的键不在其中: false
```
<!-- /doctest -->

示例中的子类把受保护的 `handleKeySet()` 包装成公开方法：子包自身只有 `onlyChild` 和 `shared`，父包独有的 `onlyParent` 不在其中。

## 版本兼容性

{{Compat java.util.PropertyResourceBundle#handleKeySet}}

## 参见

- {{Jref java.util.PropertyResourceBundle#getKeys}} —— 枚举资源包及父包的键
- {{Jref java.util.PropertyResourceBundle#handleGetObject}} —— 按键取对应的值
- [`PropertyResourceBundle`](../index.md) —— 这个类型的全部成员
- [`ResourceBundle.keySet`](../../ResourceBundle/) —— 包含父包键的完整键集合
