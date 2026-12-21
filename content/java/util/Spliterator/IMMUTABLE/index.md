---
title: IMMUTABLE
compat: java.util.Spliterator#IMMUTABLE
---

# IMMUTABLE

```java
public static final int IMMUTABLE
```

## 描述

`Spliterator` 的 **`IMMUTABLE`** 特征常量表示元素源**不能被结构性修改**：元素不能被添加、替换或删除，因此遍历期间不可能发生这类变化。

既没有报告 `IMMUTABLE` 也没有报告 {{Jref java.util.Spliterator#CONCURRENT}} 的 Spliterator，应当有一份成文的策略来说明如何处理遍历期间检测到的结构性干扰，例如抛出 `ConcurrentModificationException`。`CopyOnWriteArrayList` 这类并发写时复制的集合就是不可变源的典型例子。

## 字段值

类型 `int`，常量值 `0x00000400`（十进制 1024），以 `static final` 声明。用 `hasCharacteristics(Spliterator.IMMUTABLE)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#IMMUTABLE-basic -->
```java
{
String[] data = {"a", "b"};
Spliterator<String> immutable = Spliterators.spliterator(data, Spliterator.IMMUTABLE);
System.out.println("声明 IMMUTABLE 的 spliterator -> " + immutable.hasCharacteristics(Spliterator.IMMUTABLE));
// => 声明 IMMUTABLE 的 spliterator -> true
List<String> copy = new CopyOnWriteArrayList<String>(Arrays.asList("a", "b"));
System.out.println("CopyOnWriteArrayList 的 spliterator 是否 IMMUTABLE -> "
        + copy.spliterator().hasCharacteristics(Spliterator.IMMUTABLE));
// => CopyOnWriteArrayList 的 spliterator 是否 IMMUTABLE -> true
System.out.println("ArrayList 的 spliterator 是否 IMMUTABLE -> "
        + new ArrayList<String>(Arrays.asList("a")).spliterator().hasCharacteristics(Spliterator.IMMUTABLE));
// => ArrayList 的 spliterator 是否 IMMUTABLE -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#IMMUTABLE}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}}：元素源可被安全地并发修改
- {{Jref java.util.Spliterator#NONNULL}}：遇到的元素不为 `null`
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- {{Jref java.util.Spliterator#hasCharacteristics}}：检查是否包含某个特征
- [`Spliterator`](../index.md)：这个接口的全部成员
