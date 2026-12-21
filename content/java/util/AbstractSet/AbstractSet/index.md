---
title: AbstractSet(...)
compat: java.util.AbstractSet#AbstractSet
---

# AbstractSet(...)

```java
protected AbstractSet()
```

## 描述

`AbstractSet` 的唯一构造器，声明为 `protected`，仅用于子类构造器调用（通常是隐式调用，也可以显式写 `super()`）。它本身不做任何初始化。

构造器是 `protected` 的，无法在类外直接 `new AbstractSet<E>()`；而且 `AbstractSet` 是抽象类，子类必须至少实现 `iterator()` 和 `size()` 才能真正实例化。子类构造器里不需要为父类准备任何状态：父类没有自己的字段，所有行为都建立在子类提供的 `iterator()`、`size()` 等方法之上。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#AbstractSet-ctor -->
```java
ArraySet<String> ctorSet = new ArraySet<String>();
ctorSet.add("alpha");
ctorSet.add("beta");
System.out.println("子类构造器隐式调用 super() 后可用: " + ctorSet + "，size=" + ctorSet.size());
// => 子类构造器隐式调用 super() 后可用: [alpha, beta]，size=2
TracedSet traced = new TracedSet();
traced.add("x");
System.out.println("显式调用 super() 的子类: " + traced + "，是否 AbstractSet 实例: " + (traced instanceof AbstractSet));
// => 显式调用 super() 的子类: [x]，是否 AbstractSet 实例: true
```
<!-- /doctest -->

`ArraySet` 的构造器没有写 `super()`，编译器自动插入了对 `AbstractSet()` 的调用；`TracedSet` 则显式调用了 `super()`。两者都能正常创建实例，说明这个构造器只负责构造器链的连通，不涉及任何初始化逻辑。

## 版本兼容性

{{Compat java.util.AbstractSet#AbstractSet}}

## 参见

- {{Jref java.util.AbstractSet#equals}} —— 本类为子类提供的一致性实现之一
- {{Jref java.util.AbstractSet#hashCode}} —— 本类为子类提供的一致性实现之一
- [`AbstractSet`](../index.md) —— 这个类型的全部成员
