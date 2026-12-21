---
title: copyOf()
compat: java.util.EnumSet#copyOf
---

# copyOf()

```java
public static EnumSet<E> copyOf(java.util.Collection<E> collection)
public static EnumSet<E> copyOf(java.util.EnumSet<E> set)
```

## 描述

`EnumSet` 的 **`copyOf`** 从给定的枚举集合或普通集合创建一个新的枚举集合，元素类型由来源推断。

两个重载：

- `copyOf(EnumSet<E> set)`：创建一个元素类型与 `set` 相同、初始包含 `set` 全部元素的枚举集合，等价于 `set.clone()`，返回独立副本。
- `copyOf(Collection<E> collection)`：从任意集合初始化枚举集合。如果传入的 `collection` 本身就是 `EnumSet` 实例，行为与 `copyOf(EnumSet)` 完全相同；否则，这个集合必须至少包含一个元素，因为实现要靠其中一个元素来确定新集合的枚举类型。

正因为普通 `Collection` 没有携带枚举类型信息，空集合无法推断类型：传入空 `List`、空 `Set` 之类的非 `EnumSet` 集合会抛 `IllegalArgumentException`，而不是得到一个空集合。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>用来初始化枚举集合的来源集合。若是 <code>EnumSet</code> 实例，按复制处理；否则必须至少含一个元素，其类型决定结果的枚举类型。</dd>
<dt><code>set</code></dt>
<dd>用来复制的来源枚举集合，结果的元素类型与元素都与它相同。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，从给定集合初始化的新枚举集合。两个重载返回的都是独立的新集合：修改结果不影响来源，且结果按枚举常量的自然顺序排列、自动去重。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |
| `set` 为 `null` | `NullPointerException` |
| `collection` 不是 `EnumSet` 实例且不包含任何元素 | `IllegalArgumentException` |

## 示例

**从普通 `Collection` 复制**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#copyOf-collection -->
```java
EnumSet<Day> fromList = EnumSet.copyOf(Arrays.asList(Day.WED, Day.MON, Day.WED));
System.out.println("从 List 复制 = " + fromList);
// => 从 List 复制 = [MON, WED]
try {
    EnumSet.copyOf(new ArrayList<Day>());
} catch (IllegalArgumentException e) {
    System.out.println("空 Collection -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 空 Collection -> IllegalArgumentException: Collection is empty
}
try {
    EnumSet.copyOf((Collection<Day>) null);
} catch (NullPointerException e) {
    System.out.println("Collection 为 null -> NullPointerException");
// => Collection 为 null -> NullPointerException
}
```
<!-- /doctest -->

`Arrays.asList` 中的重复元素 `WED` 被合并，结果按声明顺序打印为 `[MON, WED]`；空的 `ArrayList` 无法推断枚举类型，抛出 `IllegalArgumentException`，消息为 `Collection is empty`；传入 `null` 抛 `NullPointerException`。

**从 `EnumSet` 复制**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#copyOf-enumset -->
```java
EnumSet<Day> base = EnumSet.of(Day.TUE, Day.THU);
EnumSet<Day> copied = EnumSet.copyOf(base);
System.out.println("copyOf(EnumSet) = " + copied);
// => copyOf(EnumSet) = [TUE, THU]
System.out.println("是独立副本 = " + (copied != base));
// => 是独立副本 = true
copied.add(Day.SUN);
System.out.println("修改副本后 base = " + base);
// => 修改副本后 base = [TUE, THU]
try {
    EnumSet.copyOf((EnumSet<Day>) null);
} catch (NullPointerException e) {
    System.out.println("EnumSet 为 null -> NullPointerException");
// => EnumSet 为 null -> NullPointerException
}
```
<!-- /doctest -->

`EnumSet.copyOf(base)` 得到独立副本 `[TUE, THU]`，向副本加 `SUN` 不影响 `base`；传入 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.EnumSet#copyOf-Collection, java.util.EnumSet#copyOf-EnumSet}}

## 参见

- {{Jref java.util.EnumSet#clone}} —— 与 `copyOf(EnumSet)` 效果相同的克隆方法
- {{Jref java.util.EnumSet#of}} —— 直接按元素创建
- {{Jref java.util.EnumSet#complementOf}} —— 从现有集合生成补集
- [`EnumSet`](../index.md) —— 这个类型的全部成员
