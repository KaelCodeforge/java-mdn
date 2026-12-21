---
title: AbstractMap(...)
compat: java.util.AbstractMap#AbstractMap
---

# AbstractMap(...)

```java
protected AbstractMap()
```

## 描述

`AbstractMap` 的**唯一构造器**，修饰符是 `protected`：它只供子类构造器调用（通常由编译器隐式插入 `super()`），不能直接 `new AbstractMap()`。构造器本身不做任何初始化，子类的全部职责就是实现 `entrySet()`。

子类要得到一个可用的 map，需要：

- 实现 `entrySet()`，返回映射的集合视图；
- 只读 map 到此为止，`put` 会抛 `UnsupportedOperationException`；
- 可修改 map 还要重写 `put`，并让 `entrySet().iterator()` 支持 `remove`。

日常使用时更常见的做法是继承一个已经实现了上述约定的具体类，比如 `HashMap` 或 `TreeMap`，而不是直接继承 `AbstractMap`。

## 返回值

没有返回值。

## 示例

直接写一个匿名子类，在 `entrySet()` 里返回一个只含单个条目的集合视图，构造完成后就能用 `get`、`size`、`toString` 等默认实现：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#AbstractMap-constructor -->
```java
AbstractMap<String, Integer> anonymous = new AbstractMap<String, Integer>() {
    @Override
    public Set<Map.Entry<String, Integer>> entrySet() {
        SimpleMap<String, Integer> backing = new SimpleMap<String, Integer>();
        backing.entries.add(new AbstractMap.SimpleEntry<String, Integer>("甲", 1));
        return backing.entrySet();
    }
};
System.out.println("匿名子类 toString: " + anonymous + "，size: " + anonymous.size());
// => 匿名子类 toString: {甲=1}，size: 1
System.out.println("get: " + anonymous.get("甲"));
// => get: 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#AbstractMap}}

## 参见

- [`AbstractMap`](../index.md) —— 这个类型的全部成员
- {{Jref java.util.AbstractMap#entrySet}} —— 子类必须实现的唯一抽象方法
- {{Jref java.util.AbstractMap#put}} —— 要支持修改时还需要重写的方法
