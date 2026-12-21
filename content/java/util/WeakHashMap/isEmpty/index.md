---
title: isEmpty()
compat: java.util.WeakHashMap#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

判断本 map 是否不包含任何键值映射。返回 `true` 表示没有任何映射。

这个结果是**快照**：键是弱引用，垃圾回收器可能随时回收不再被引用的键，尚未被清理的失效条目会在下一次访问时被移除，因此 `isEmpty` 的结果可能不会反映这些待清理的条目。实现上它等价于 `size() == 0`，而 `size()` 会先清理失效条目。所以即使没有调用任何修改方法，`isEmpty` 也可能随垃圾回收过程从 `false` 变成 `true`。

## 返回值

返回 `boolean`：map 中没有任何键值映射时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#isEmpty -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
System.out.println("新建 isEmpty: " + map.isEmpty());
// => 新建 isEmpty: true
map.put("甲", 1);
System.out.println("放入后 isEmpty: " + map.isEmpty());
// => 放入后 isEmpty: false
map.clear();
System.out.println("清空后 isEmpty: " + map.isEmpty());
// => 清空后 isEmpty: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#isEmpty}}

## 参见

- {{Jref java.util.WeakHashMap#size}}：返回映射数量
- {{Jref java.util.WeakHashMap#clear}}：清空 map
- [`WeakHashMap`](../index.md)：这个类型的全部成员
