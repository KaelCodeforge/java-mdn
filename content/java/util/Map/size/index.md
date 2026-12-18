---
title: size()
compat: java.util.Map#size
---

# size()

`Map` 的 **`size()`** 返回当前映射中键值对（映射条目）的数量。空映射返回 `0`；同一个键反复放入只会覆盖值，数量不变。

```java
public abstract int size()
```

## 返回值

返回 `int`，表示当前映射里键值映射的个数。

- 空映射返回 `0`。
- 如果映射里的条目数超过 `Integer.MAX_VALUE`，按接口约定返回 `Integer.MAX_VALUE`，不会溢出成负数。
- 覆盖已有键的值不会改变数量；删除键会减少数量。
- 这是查询操作，不会修改映射。它与 `isEmpty()` 的关系是：`size() == 0` 等价于 `isEmpty()`。

## 示例

**基本用法**

<!-- doctest java/util/Map/MapJob045.java#size-basic -->
```java
Map<String, Integer> basicScores = new LinkedHashMap<>();
System.out.println("空映射 size = " + basicScores.size());
// => 空映射 size = 0
basicScores.put("张三", 90);
basicScores.put("李四", 85);
basicScores.put("王五", 78);
System.out.println("放入 3 个键后 size = " + basicScores.size());
// => 放入 3 个键后 size = 3
```
<!-- /doctest -->

**覆盖与删除**

<!-- doctest java/util/Map/MapJob045.java#size-replace-and-remove -->
```java
Map<String, Integer> scores = new LinkedHashMap<>();
scores.put("张三", 90);
scores.put("李四", 85);
scores.put("王五", 78);
scores.put("张三", 95);
System.out.println("覆盖已有键后 size 不变 = " + scores.size());
// => 覆盖已有键后 size 不变 = 3
scores.remove("李四");
System.out.println("删除 1 个键后 size = " + scores.size());
// => 删除 1 个键后 size = 2
scores.clear();
System.out.println("clear 后 size = " + scores.size());
// => clear 后 size = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#size}}

## 参见

- {{Jref java.util.Map#isEmpty}}：判断映射是否没有条目
- {{Jref java.util.Map#entrySet}}：遍历全部键值对
- {{Jref java.util.Map#values}}：遍历全部值
- [`Map`](../index.md)：这个类型的全部成员
