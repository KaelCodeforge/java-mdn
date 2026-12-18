---
title: Iterator
compat: java.util.Iterator
---

# Iterator

**`Iterator`** 是遍历集合的正向迭代器：在 Java 集合框架里，它取代了早期的 `Enumeration`，把「还有没有下一个」「取下一个」「删掉刚取的」收拢成一个统一的接口。

## 描述

`Iterator` 与枚举（`Enumeration`）相比有两点不同：

- 迭代器允许调用方在遍历过程中、以**明确定义的语义**从底层集合删除元素（通过 `remove`）；
- 方法名字更短、更一致：`hasNext()` / `next()` / `remove()`。

```java
public interface Iterator<E>
```

类型参数 `E` 是迭代器返回的元素类型。

接口一共有四个成员：

| 成员 | 作用 |
|---|---|
| {{Jref java.util.Iterator#hasNext}} | 判断还有没有下一个元素 |
| {{Jref java.util.Iterator#next}} | 返回下一个元素并前进，没了抛 `NoSuchElementException` |
| {{Jref java.util.Iterator#remove}} | 删除上一次 `next()` 返回的元素，是可选操作 |
| {{Jref java.util.Iterator#forEachRemaining}} | 把剩余的每个元素依次交给一个动作 |

集合类通常通过 `iterator()` 方法暴露自己的迭代器；`for-each` 循环在编译后也等价于反复调用 `hasNext()` 和 `next()`。遍历时如果要删除元素，直接用集合的 `remove` 会破坏迭代器状态（行为未定义），应当调用迭代器的 `remove()`。

本接口是 Java 集合框架的成员。需要双向遍历或修改变更位置时，看 [`ListIterator`](../ListIterator/index.md)。

## 示例

<!-- doctest java/util/Iterator/IteratorBasics.java#class-demo -->
```java
List<String> langs = Arrays.asList("Java", "Kotlin", "Scala");
for (Iterator<String> it = langs.iterator(); it.hasNext();) {
    System.out.println("元素: " + it.next());
// => 元素: Java
// => 元素: Kotlin
// => 元素: Scala
}
```
<!-- /doctest -->

用 `hasNext()` 作循环条件、`next()` 逐个取出 `List` 里的元素，就是迭代器最基本的使用方式。

## 成员一览

{{Members java.util.Iterator}}

## 版本兼容性

{{Compat java.util.Iterator}}

{{MemberCompat java.util.Iterator}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Collection`](../Collection/index.md) —— 集合的根接口，`iterator()` 返回迭代器
- [`ListIterator`](../ListIterator/index.md) —— `List` 的双向迭代器，多了 `hasPrevious` / `add` / `set`
- [`Enumeration`](../Enumeration/index.md) —— 早于迭代器的旧式遍历接口
- [`java.lang.Iterable`](../../lang/Iterable/index.md) —— 可被 `for-each` 遍历的标记接口
