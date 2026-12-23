---
title: SequencedMap
compat: java.util.SequencedMap
---

# SequencedMap

**`SequencedMap`** 是有确定遇到顺序、支持两端操作且可以反转的映射。

## 描述

```java
public interface SequencedMap<K, V> extends java.util.Map<K, V>
```

`SequencedMap` 的遇到顺序与 `SequencedCollection` 类似，只不过排序的对象是**键值对（映射）**而不是单个元素。映射上的批量操作，包括 `forEach` 与 `replaceAll`，都按遇到顺序处理各个映射。

`keySet`、`values`、`entrySet` 以及下面三个 `sequenced` 视图都反映映射的遇到顺序：即使 `keySet()`、`values()`、`entrySet()` 的返回类型不是有序类型，其元素仍按遇到顺序排列。三个 `sequenced` 方法只是把返回类型收窄为有序接口：

| 方法 | 返回 | 说明 |
|---|---|---|
| {{Jref java.util.SequencedMap#sequencedEntrySet}} | `SequencedSet<Map.Entry<K, V>>` | `entrySet` 的有序视图 |
| {{Jref java.util.SequencedMap#sequencedKeySet}} | `SequencedSet<K>` | `keySet` 的有序视图 |
| {{Jref java.util.SequencedMap#sequencedValues}} | `SequencedCollection<V>` | `values` 的有序视图 |

### 两端操作

- **查看首尾**：{{Jref java.util.SequencedMap#firstEntry}} 与 {{Jref java.util.SequencedMap#lastEntry}} 返回第一个和最后一个映射，映射为空时返回 `null`。
- **移除首尾**：{{Jref java.util.SequencedMap#pollFirstEntry}} 与 {{Jref java.util.SequencedMap#pollLastEntry}} 移除并返回第一个和最后一个映射，映射为空时返回 `null`；它们是可选操作。
- **放到首尾**：{{Jref java.util.SequencedMap#putFirst}} 与 {{Jref java.util.SequencedMap#putLast}} 把给定映射放到最前或最后；键已存在时替换其值并返回旧值，否则返回 `null`。它们是可选操作，接口的默认实现抛出 `UnsupportedOperationException`。

### 反转视图

{{Jref java.util.SequencedMap#reversed}} 返回遇到顺序相反的视图：首与尾、前驱与后继的概念都颠倒，例如反转视图的 `forEach` 从原映射的最后一个映射开始报告。与集合的反转视图一样，它共享底层数据，修改写穿到底层映射。

`LinkedHashMap` 与 `TreeMap` 等实现都实现了这个接口。

{{Members java.util.SequencedMap}}

## 版本兼容性

{{Compat java.util.SequencedMap}}

{{MemberCompat java.util.SequencedMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`SequencedCollection`](../SequencedCollection/index.md) —— 有序集合的两端操作与反转视图
- [`Map`](../Map/index.md) —— 父接口
- [`LinkedHashMap`](../LinkedHashMap/index.md) —— 按插入顺序排列的映射
