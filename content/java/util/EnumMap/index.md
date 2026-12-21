---
title: EnumMap
compat: java.util.EnumMap
---

# EnumMap

**`EnumMap`** 是专门以枚举类型为键的 `Map` 实现：键必须来自同一个枚举类型，内部用数组表示，极其紧凑高效。

## 描述

这张 map 的所有键都必须来自创建时指定（或由传入映射推断）的单一枚举类型。`EnumMap` 内部用数组保存值，数组的下标就是枚举常量的序号，因此空间开销很小，基本操作（`get`、`put`、`containsKey`、`remove`）都是常数时间，通常比 `HashMap` 更快。

```java
public class EnumMap<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable, Cloneable
```

`EnumMap` 按键的**自然顺序**（枚举常量声明的顺序）维护内容，这一点体现在三个集合视图（`keySet`、`entrySet`、`values`）返回的迭代器上：遍历顺序永远与插入顺序无关，而是与枚举常量的声明顺序一致。集合视图返回的迭代器是**弱一致的**：它们从不抛 `ConcurrentModificationException`，迭代过程中发生的修改可能反映在结果中，也可能不反映。

**不允许 `null` 键。** 尝试插入 `null` 键会抛 `NullPointerException`；但用 `null` 键测试是否存在或删除映射则可以正常工作，只是返回 `false` / `null`。**`null` 值允许**，键显式映射到 `null` 与键不存在是两种不同状态，可用 `containsKey` 区分。

和大多数集合实现一样，`EnumMap` 不是同步的。如果多个线程并发访问，且至少一个线程修改了映射，就必须在外部同步；通常做法是对自然封装了该枚举映射的某个对象加锁。如果不存在这样的对象，就应该用 `Collections.synchronizedMap` 方法把映射“包装”起来。包装最好在创建时完成，以防止意外的非同步访问：

```java
Map<Day, String> m = Collections.synchronizedMap(new EnumMap<Day, String>(Day.class));
```

**实现说明：** 所有基本操作都在常数时间内执行。它们很可能（但不保证）比对应的 `HashMap` 操作更快。

本类是 Java Collections Framework 的成员。

常用成员可以按用途分组来看：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建 | [构造器](constructors/) | 传枚举类、复制 `EnumMap`、从普通 `Map` 推断 |
| 存取 | {{Jref java.util.EnumMap#put}}、{{Jref java.util.EnumMap#get}} | 键必须非 `null`；值可以为 `null` |
| 判断 | {{Jref java.util.EnumMap#containsKey}}、{{Jref java.util.EnumMap#containsValue}}、{{Jref java.util.EnumMap#size}} | `containsValue` 是线性扫描 |
| 批量与删除 | {{Jref java.util.EnumMap#putAll}}、{{Jref java.util.EnumMap#remove}}、{{Jref java.util.EnumMap#clear}} | 键类型不同的非空 `EnumMap` 不能 `putAll` |
| 视图 | {{Jref java.util.EnumMap#keySet}}、{{Jref java.util.EnumMap#values}}、{{Jref java.util.EnumMap#entrySet}} | 按枚举声明顺序迭代，与 map 联动 |
| 比较与复制 | {{Jref java.util.EnumMap#equals}}、{{Jref java.util.EnumMap#hashCode}}、{{Jref java.util.EnumMap#clone}} | `equals` 只看映射内容；`clone` 是浅拷贝 |

如果你需要保持插入顺序，或者键不是枚举类型，应该改用 `LinkedHashMap`、`TreeMap` 或 `HashMap`；同为枚举专用容器的 [`EnumSet`](../EnumSet/index.md) 则是集合版本。

## 示例

**按键的自然顺序遍历**

<!-- doctest java/util/EnumMap/EnumMapBasics.java#overview -->
```java
EnumMap<Day, String> plan = new EnumMap<Day, String>(Day.class);
plan.put(Day.FRI, "发布");
plan.put(Day.MON, "写代码");
plan.put(Day.WED, "评审");
System.out.println("size = " + plan.size());
// => size = 3
for (Map.Entry<Day, String> entry : plan.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
// => MON -> 写代码
}
System.out.println("get(MON) = " + plan.get(Day.MON));
// => WED -> 评审
try {
    plan.put(null, "x");
} catch (NullPointerException e) {
    System.out.println("put(null) 抛 " + e.getClass().getSimpleName());
// => FRI -> 发布
// => get(MON) = 写代码
// => put(null) 抛 NullPointerException
}
```
<!-- /doctest -->

{{Members java.util.EnumMap}}

## 版本兼容性

{{Compat java.util.EnumMap}}

{{MemberCompat java.util.EnumMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`EnumSet`](../EnumSet/index.md) —— 专为枚举类型设计的 `Set` 实现
- [`HashMap`](../HashMap/index.md) —— 通用键的哈希表实现
- [`Map`](../Map/index.md) —— `EnumMap` 实现的接口
