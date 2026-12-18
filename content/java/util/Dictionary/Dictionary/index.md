---
title: Dictionary(...)
compat: java.util.Dictionary#Dictionary
---

# Dictionary(...)

```java
public Dictionary()
```

## 描述

`Dictionary` 唯一的构造器。它没有参数，通常不由使用者直接调用，而是由子类的构造器隐式调用（`super()`）；因为 `Dictionary` 是抽象类，本身不能被直接实例化。

子类里写不写 `super()` 都一样：编译器会在子类构造器的第一条语句自动插入对它的调用，用来初始化父类部分。它没有返回值。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#Dictionary-constructor -->
```java
Dictionary<String, Integer> fresh = new MiniDictionary<String, Integer>();
System.out.println("构造子类实例: " + fresh.getClass().getSimpleName());
// => 构造子类实例: MiniDictionary
System.out.println("刚构造时为空: " + fresh.isEmpty() + "，大小 " + fresh.size());
// => 刚构造时为空: true，大小 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#Dictionary}}

## 参见

- [`Dictionary`](../index.md)：这个类型的全部成员
- [`Map`](../../Map/index.md)：替代 `Dictionary` 的现代接口
