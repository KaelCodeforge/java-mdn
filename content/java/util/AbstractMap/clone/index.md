---
title: clone()
compat: java.util.AbstractMap#clone
---

# clone()

```java
protected Object clone()
```

## 描述

返回当前 `AbstractMap` 实例的一份**浅拷贝**：键和值对象本身**不会被克隆**，拷贝里放的是同一批引用。方法修饰符是 `protected`，只有子类能调用；子类通常把它重写为 `public` 并返回更具体的类型。

`AbstractMap` 的实现先调用 `super.clone()` 得到字段的逐字段复制，再把拷贝对象上的 `keySet` 和 `values` 视图缓存字段清空为 `null`，这样克隆出来的 map 第一次请求视图时会创建属于它自己的视图实例。如果子类没有实现 `Cloneable`，`super.clone()` 会抛出 `CloneNotSupportedException`。

## 返回值

返回 `Object`：一个与当前 map **不相等（不是同一个对象）** 的浅拷贝，`equals` 返回 `true`、映射内容相同。浅拷贝意味着：修改键值对象内部的状态会同时影响原 map 和拷贝；子类如果保存了自己的可变容器字段，也需要在重写 `clone` 时一并复制。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 子类没有实现 `Cloneable` 接口时调用 `Object.clone` | `CloneNotSupportedException` |

该异常在 `Object.clone` 的声明中，`AbstractMap` 的默认实现直接调用 `super.clone()`；子类重写时可以捕获它或继续声明抛出。

## 示例

`CloneableMap` 重写了 `clone()` 并声明实现 `Cloneable`：拷贝是不同对象、映射相等，原 map 的视图缓存保留而拷贝的视图重新创建，键值对象本身共享同一引用：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#clone -->
```java
CloneableMap<String, StringBuilder> orig = new CloneableMap<String, StringBuilder>();
StringBuilder shared = new StringBuilder("初始");
orig.put("k", shared);
Set<String> origKeys = orig.keySet();
CloneableMap<String, StringBuilder> copy = orig.clone();
System.out.println("clone 是新对象: " + (copy != orig));
// => clone 是新对象: true
System.out.println("映射相同: " + copy.equals(orig));
// => 映射相同: true
System.out.println("原 map 的视图缓存保留: " + (orig.keySet() == origKeys));
// => 原 map 的视图缓存保留: true
System.out.println("clone 的视图是另一个实例: " + (copy.keySet() != origKeys));
// => clone 的视图是另一个实例: true
copy.get("k").append("!");
System.out.println("键值本身未被克隆，共享同一个对象: " + orig.get("k"));
// => 键值本身未被克隆，共享同一个对象: 初始!
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#clone}}

## 参见

- [`AbstractMap`](../index.md) —— 这个类型的全部成员
- {{Jref java.util.AbstractMap#keySet}} —— 被拷贝时清空缓存的视图
- {{Jref java.util.AbstractMap#values}} —— 被拷贝时清空缓存的视图
