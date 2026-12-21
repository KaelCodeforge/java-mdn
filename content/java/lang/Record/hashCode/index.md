---
title: hashCode()
compat: java.lang.Record#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

`Record` 的抽象方法 `hashCode` 返回这个 record 的哈希码，遵守 `Object.hashCode` 的一般契约。对 record 来说，哈希行为还受到 `Record.equals` 细化契约的约束：由相同组件创建的两个 record 必须具有相同的哈希码。

隐式实现会组合各组件各自合适的哈希值得出结果。具体算法未作规定，在上述约束内可能变化：返回的整数不必在同一次应用程序的不同执行之间保持一致，即使各组件值的哈希本身保持一致也是如此；此外，基本类型组件对哈希码贡献其 bits 的方式可能与对应包装类的 `hashCode` 不同。

## 返回值

返回 `int` 类型的哈希码。组件相等的两个 record 实例返回相同的值；不相等的实例通常返回不同的值，但不能保证不同。

## 示例

**相等实例哈希一致，可作集合键**

<!-- doctest java/lang/Record/RecordBasics.java#hashCode-basic -->
```java
Point ha = new Point(3, 4);
Point hb = new Point(3, 4);
Point hc = new Point(4, 3);
System.out.println("相等实例哈希相同: " + (ha.hashCode() == hb.hashCode()));
// => 相等实例哈希相同: true
System.out.println("组件相等时对象也可作 Map 键: " + java.util.Objects.equals(ha, hb));
// => 组件相等时对象也可作 Map 键: true
System.out.println("与自身比较: " + (ha.hashCode() == ha.hashCode()));
// => 与自身比较: true
System.out.println("不同组件通常不同哈希: " + (ha.hashCode() != hc.hashCode()));
// => 不同组件通常不同哈希: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Record#hashCode}}

## 参见

- {{Jref java.lang.Record#equals}} —— 决定哪些 record 必须哈希相同
- {{Jref java.lang.Record#toString}} —— 文本表示
- {{Jref java.lang.Object#hashCode}} —— 一般的哈希契约
- [`Record`](../index.md) —— 这个类型的全部成员
