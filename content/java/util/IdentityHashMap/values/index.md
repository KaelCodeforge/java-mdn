---
title: values()
compat: java.util.IdentityHashMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

返回这个 map 中值的 `Collection` 视图。该集合由 map 支撑，所以对 map 的修改会反映到集合上，反之亦然。在迭代集合的过程中修改 map，迭代结果未定义。集合支持删除元素（通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll`、`clear`），相应地删除 map 中的映射；不支持 `add` 或 `addAll`。

返回的对象虽然实现了 `Collection` 接口，但**不遵守 `Collection` 的通用契约**：与背后的 map 一样，它以引用相等而不是对象相等来定义元素相等，这会影响 `contains`、`remove` 和 `containsAll` 的行为。

## 返回值

返回 map 中值的 `Collection<V>` 视图。视图与 map 联动：从视图删除值会移除对应映射；判断与删除按引用相等。视图不支持添加元素。遍历顺序没有保证。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#values -->
```java
String v = new String("v");
IdentityHashMap<String, String> vm = new IdentityHashMap<String, String>();
vm.put(new String("k"), v);
Collection<String> values = vm.values();
System.out.println("size: " + values.size());
// => size: 1
System.out.println("contains 同一引用: " + values.contains(v));
// => contains 同一引用: true
System.out.println("contains 相等但不同引用: " + values.contains(new String("v")));
// => contains 相等但不同引用: false
values.remove(v);
System.out.println("从视图 remove 后 map isEmpty: " + vm.isEmpty());
// => 从视图 remove 后 map isEmpty: true
try {
    vm.values().add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("values 不支持 add: " + e.getClass().getSimpleName());
// => values 不支持 add: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#values}}

## 参见

- {{Jref java.util.IdentityHashMap#keySet}}：键的集合视图
- {{Jref java.util.IdentityHashMap#containsValue}}：按引用判断值是否存在
- [`IdentityHashMap`](../index.md)：这个类的全部成员
