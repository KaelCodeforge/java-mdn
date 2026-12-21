---
title: noneOf()
compat: java.util.EnumSet#noneOf
---

# noneOf()

```java
public static EnumSet<E> noneOf(Class<E> elementType)
```

## 描述

`EnumSet` 的 **`noneOf`** 创建一个元素类型为指定枚举类型的空枚举集合。

这是创建枚举集合的起点方法：结果集合大小为 0，但已经确定了元素类型（枚举类），之后可以往里 `add` 或 `addAll` 该枚举的常量。集合没有公开构造器，想从一个空集合开始累积元素时就要用本方法。

## 参数

<dl class="api-list">
<dt><code>elementType</code></dt>
<dd>枚举类型的类对象，结果集合的元素类型由它决定。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，该枚举类型的空枚举集合：`size()` 为 `0`、`isEmpty()` 为 `true`，按枚举常量的自然顺序迭代。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `elementType` 为 `null` | `NullPointerException` |
| 传入的 `Class` 不是枚举类型（实现检测到没有枚举常量） | `ClassCastException` |

## 示例

**创建空集合并逐个添加**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#noneOf-basic -->
```java
EnumSet<Day> empty = EnumSet.noneOf(Day.class);
System.out.println("初始 size = " + empty.size() + ", isEmpty = " + empty.isEmpty());
// => 初始 size = 0, isEmpty = true
empty.add(Day.FRI);
System.out.println("add(FRI) 后 = " + empty);
// => add(FRI) 后 = [FRI]
try {
    EnumSet.noneOf(null);
} catch (NullPointerException e) {
    System.out.println("noneOf(null) -> NullPointerException");
// => noneOf(null) -> NullPointerException
}
```
<!-- /doctest -->

`noneOf(Day.class)` 初始大小为 0、`isEmpty()` 为 `true`；调用 `add(Day.FRI)` 后集合变成 `[FRI]`；传入 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.EnumSet#noneOf}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 包含该枚举全部常量的全集
- {{Jref java.util.EnumSet#of}} —— 一开始就带上指定元素
- {{Jref java.util.EnumSet#complementOf}} —— 空集合的补集就是全集
- [`EnumSet`](../index.md) —— 这个类型的全部成员
