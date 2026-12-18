---
title: CONCURRENT
compat: java.util.Spliterator#CONCURRENT
---

# CONCURRENT

```java
public static final int CONCURRENT
```

## 描述

`Spliterator` 的 **`CONCURRENT`** 特征常量表示元素源可以被多个线程安全地**并发修改**（允许添加、替换、删除），不需要外部同步。报告了它时，Spliterator 应当有成文的策略说明遍历期间修改带来的影响。

顶层的 Spliterator 不应同时报告 `CONCURRENT` 和 {{Jref java.util.Spliterator#SIZED}}：已知的有限大小在并发修改时可能变化，这样的特征组合是自相矛盾的，基于它的任何计算都没有保证。子 Spliterator 在划分大小已知、且遍历时不会反映源的增删时，可以报告 `SIZED`。

大多数并发集合保持一种一致性策略：对构造 Spliterator 那一刻存在的元素保证准确，但不保证反映之后的增删。

## 字段值

类型 `int`，常量值 `0x00001000`（十进制 4096），以 `static final` 声明。用 `hasCharacteristics(Spliterator.CONCURRENT)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#CONCURRENT-basic -->
```java
{
ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<String>(Arrays.asList("a", "b", "c"));
Spliterator<String> sp = queue.spliterator();
System.out.println("ConcurrentLinkedQueue 是否 CONCURRENT -> " + sp.hasCharacteristics(Spliterator.CONCURRENT));
// => ConcurrentLinkedQueue 是否 CONCURRENT -> true
System.out.println("同时是否 SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
// => 同时是否 SIZED -> false
Spliterator<String> marked = Spliterators.spliterator(new String[]{"a"}, Spliterator.CONCURRENT);
System.out.println("显式标记 CONCURRENT 的 spliterator -> " + marked.hasCharacteristics(Spliterator.CONCURRENT));
// => 显式标记 CONCURRENT 的 spliterator -> true
System.out.println("ArrayList 是否 CONCURRENT -> "
        + new ArrayList<String>().spliterator().hasCharacteristics(Spliterator.CONCURRENT));
// => ArrayList 是否 CONCURRENT -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#CONCURRENT}}

## 参见

- {{Jref java.util.Spliterator#IMMUTABLE}}：元素源不可结构性修改
- {{Jref java.util.Spliterator#SIZED}}：已知有限且精确的大小
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- {{Jref java.util.Spliterator#hasCharacteristics}}：检查是否包含某个特征
- [`Spliterator`](../index.md)：这个接口的全部成员
