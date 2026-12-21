---
title: getComparator()
compat: java.util.Spliterator#getComparator
---

# getComparator()

```java
public Comparator<? super T> getComparator()
```

## 描述

`Spliterator` 的 **`getComparator`** 返回源元素的排序比较器：如果源的相遇顺序按某个 `Comparator` 排序（即报告了 {{Jref java.util.Spliterator#SORTED}}），返回那个 `Comparator`；如果源按 `Comparable` 的自然顺序排序，返回 `null`；如果源没有报告 `SORTED`，抛出 `IllegalStateException`。

默认实现总是抛出 `IllegalStateException`，因为抽象地看默认的 Spliterator 并不承诺源是排序的。只有报告了 `SORTED` 的实现才需要重写它并返回准确的比较器，`null` 在这里有明确含义：元素本身可比较且已按自然顺序排好，不需要外部比较器。

## 返回值

返回 `Comparator<? super T>`：源按自定义比较器排序时返回该比较器；元素按自然顺序排序时返回 `null`。源没有报告 `SORTED` 时不返回，而是抛出异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 Spliterator 没有报告 `SORTED` 特征 | `IllegalStateException`（默认实现抛出的异常没有消息） |

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#getComparator-basic -->
```java
{
TreeSet<Integer> natural = new TreeSet<Integer>(Arrays.asList(3, 1, 2));
Spliterator<Integer> naturalSp = natural.spliterator();
System.out.println("自然排序 SORTED -> " + naturalSp.hasCharacteristics(Spliterator.SORTED)
        + "，getComparator() -> " + naturalSp.getComparator());
// => 自然排序 SORTED -> true，getComparator() -> null
TreeSet<String> reversed = new TreeSet<String>(Collections.reverseOrder());
reversed.add("a");
reversed.add("b");
Spliterator<String> reversedSp = reversed.spliterator();
System.out.println("自定义比较器 SORTED -> " + reversedSp.hasCharacteristics(Spliterator.SORTED)
        + "，getComparator() == Collections.reverseOrder() -> "
        + (reversedSp.getComparator() == Collections.reverseOrder()));
// => 自定义比较器 SORTED -> true，getComparator() == Collections.reverseOrder() -> true
Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a")).spliterator();
try {
    listSp.getComparator();
} catch (IllegalStateException ex) {
    System.out.println("非 SORTED 调用 getComparator() -> IllegalStateException，消息 " + ex.getMessage());
// => 非 SORTED 调用 getComparator() -> IllegalStateException，消息 null
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#getComparator}}

## 参见

- {{Jref java.util.Spliterator#SORTED}}：源按某种顺序排序的特征
- {{Jref java.util.Spliterator#ORDERED}}：元素有相遇顺序
- {{Jref java.util.Spliterator#hasCharacteristics}}：先确认是否报告了 `SORTED`
- [`Spliterator`](../index.md)：这个接口的全部成员
