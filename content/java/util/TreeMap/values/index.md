---
title: values()
compat: java.util.TreeMap#values
---

# values()

`TreeMap` 的 **`values()`** 返回 map 中所含值的 `Collection` 视图。迭代器按**对应键的升序**返回值；视图由 map 支撑，双方的修改互相反映。

```java
public Collection<V> values()
```

## 返回值

返回类型是 `Collection<V>`：值的视图，不是独立副本。

- 迭代顺序是对应键的升序；`spliterator` 是 late-binding、fail-fast，并报告 `ORDERED`。
- 视图支持通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素（会同步删除 map 中对应的映射）；**不支持** `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。
- 如果迭代进行中修改了 map（迭代器自己的 `remove` 除外），迭代结果是未定义的。

## 示例

按 key 升序返回全部值：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#values-basic -->
```java
TreeMap<String, Integer> valuesMap = new TreeMap<String, Integer>();
valuesMap.put("b", 20);
valuesMap.put("a", 10);
valuesMap.put("c", 30);
Collection<Integer> values = valuesMap.values();
System.out.println("values() 按 key 升序排列 -> " + values);
// => values() 按 key 升序排列 -> [10, 20, 30]
System.out.println("contains 20 -> " + values.contains(20) + "，size -> " + values.size());
// => contains 20 -> true，size -> 3
```
<!-- /doctest -->

视图与 map 双向联动、不支持新增：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#values-view -->
```java
TreeMap<String, Integer> valuesViewMap = new TreeMap<String, Integer>();
valuesViewMap.put("a", 10);
valuesViewMap.put("b", 20);
valuesViewMap.put("c", 20);
Collection<Integer> viewValues = valuesViewMap.values();
System.out.println("视图 remove(20) 删掉第一条匹配项 -> " + viewValues.remove(20) + "，map 变成 " + valuesViewMap);
// => 视图 remove(20) 删掉第一条匹配项 -> true，map 变成 {a=10, c=20}
valuesViewMap.put("d", 40);
System.out.println("改 map 后视图同步 -> " + viewValues);
// => 改 map 后视图同步 -> [10, 20, 40]
try {
    viewValues.add(99);
} catch (UnsupportedOperationException ex) {
    System.out.println("values 视图不支持 add -> " + ex.getClass().getName());
// => values 视图不支持 add -> java.lang.UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#values}}

## 参见

- {{Jref java.util.TreeMap#keySet}}：键的视图
- {{Jref java.util.TreeMap#entrySet}}：键值对的视图
- {{Jref java.util.TreeMap#replaceAll}}：批量改写值
- {{Jref java.util.TreeMap#size}}：条目数与值视图的 `size()` 一致
- [`TreeMap`](../index.md)：这个类型的全部成员
