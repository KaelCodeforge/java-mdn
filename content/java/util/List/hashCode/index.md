---
title: hashCode()
compat: java.util.List#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

`List` 的 **`hashCode()`** 按元素顺序计算列表的哈希值，保证内容顺序相同的列表哈希相同，与 `equals` 保持一致。

规范给出的计算公式是：

```java
int hashCode = 1;
for (E e : list)
    hashCode = 31 * hashCode + (e == null ? 0 : e.hashCode());
```

`null` 元素的贡献按 `0` 计算，其余元素取各自的 `hashCode()`，从初始值 `1` 开始逐项乘以 `31` 累加。有了这个定义，只要 `list1.equals(list2)` 为 `true`，就一定有 `list1.hashCode() == list2.hashCode()`，满足 `Object.hashCode` 的一般契约；不同实现的列表（如 `ArrayList` 与 `LinkedList`）内容顺序相同时哈希也相同，因此可以用作 `HashMap` 的键或放入 `HashSet`。

## 返回值

返回 `int`，即列表的哈希值。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#hashCode-basic -->
```java
List<String> hashList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
int manual = 1;
for (String e : hashList) {
    manual = 31 * manual + (e == null ? 0 : e.hashCode());
}
System.out.println("list.hashCode() -> " + hashList.hashCode());
// => list.hashCode() -> 126145
System.out.println("按公式手算      -> " + manual);
// => 按公式手算      -> 126145
List<String> sameHash = new LinkedList<String>(Arrays.asList("a", "b", "c"));
System.out.println("equals 的两个列表 hashCode 相等 -> " + (hashList.hashCode() == sameHash.hashCode()));
// => equals 的两个列表 hashCode 相等 -> true
List<String> withNull = new ArrayList<String>(Arrays.asList("a", null));
int manualNull = 31 * (31 * 1 + "a".hashCode()) + 0;
System.out.println("含 null 元素按 0 计算 -> " + (withNull.hashCode() == manualNull));
// => 含 null 元素按 0 计算 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#hashCode}}

## 参见

- {{Jref java.util.List#equals}} —— 相等性约定，决定了哪些列表必须有相同哈希
- {{Jref java.lang.Object#hashCode}} —— 对象哈希的一般契约
- [`List`](../index.md) —— 这个类型的全部成员
