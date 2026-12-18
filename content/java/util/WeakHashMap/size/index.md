---
title: size()
compat: java.util.WeakHashMap#size
---

# size()

```java
public int size()
```

## 描述

返回本 map 中键值映射的数量。

这个结果是**快照**：键是弱引用，垃圾回收器可能已经回收了某些不再被引用的键，但对应条目可能还没被清理；这些待清理的条目会在下一次尝试访问时被移除，所以 `size` 的结果不一定包含它们。实现上在返回非零结果前会先清理引用队列中的失效条目。由于弱键随时可能被回收，即使没有调用任何修改方法，反复调用 `size()` 也可能得到越来越小的值。

## 返回值

返回 `int`：当前 map 中的键值映射数量，最小为 0。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#size-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
System.out.println("新建 size: " + map.size());
// => 新建 size: 0
map.put("甲", 1);
map.put("乙", 2);
map.put("甲", 3);
System.out.println("两个键、覆盖一次后 size: " + map.size());
// => 两个键、覆盖一次后 size: 2
map.remove("甲");
System.out.println("删一个后 size: " + map.size());
// => 删一个后 size: 1
map.clear();
System.out.println("清空后 size: " + map.size());
// => 清空后 size: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#size}}

## 参见

- {{Jref java.util.WeakHashMap#isEmpty}}：判断映射数量是否为 0
- {{Jref java.util.WeakHashMap#keySet}}：键的集合视图，其 `size` 同样返回本方法的结果
- [`WeakHashMap`](../index.md)：这个类型的全部成员
