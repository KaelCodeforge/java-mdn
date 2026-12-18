---
title: Predicate
compat: java.util.function.Predicate
---

# Predicate

**`Predicate<T>`** 是接收一个参数、返回 `boolean` 的函数式接口：它把「一个值满不满足某个条件」表示成一个对象，可以单独判断，也可以和别的条件用 `and`、`or`、`negate` 组合。

## 描述

`Predicate<T>` 表示一个参数的谓词（布尔值函数）。它是函数式接口，函数式方法是 `test`：对传入的参数求值，满足条件返回 `true`，否则返回 `false`。

```java
public interface Predicate<T>
```

类型参数 `T` 是谓词输入（要判断的值）的类型。因为只有一个抽象方法 `test`，可以直接用 lambda 表达式或方法引用创建实例，例如 `Predicate<String> isEmpty = s -> s.isEmpty();`。流（`Stream`）的 `filter` 接收的就是 `Predicate`：只保留 `test` 返回 `true` 的元素。

除了抽象方法 `test`，接口还提供了组合与工厂方法：

| 想做的事 | 成员 |
|---|---|
| 判断参数是否满足条件 | {{Jref java.util.function.Predicate#test}} |
| 两个条件都成立（短路与） | {{Jref java.util.function.Predicate#and}} |
| 任一条件成立（短路或） | {{Jref java.util.function.Predicate#or}} |
| 结果取反 | {{Jref java.util.function.Predicate#negate}} |
| 造一个「等于指定对象」的谓词 | {{Jref java.util.function.Predicate#isEqual}} |

`and`、`or`、`negate` 都是默认方法，返回**新的**组合谓词，不会修改原谓词；`isEqual` 是静态工厂方法。

## 示例

<!-- doctest java/util/function/Predicate/PredicateBasics.java#class-basics -->
```java
Predicate<String> isEmpty = s -> s.isEmpty();
List<String> words = Arrays.asList("a", "", "abc", "");
List<String> nonEmpty = words.stream().filter(isEmpty.negate()).collect(Collectors.toList());
System.out.println("原列表: " + words);
// => 原列表: [a, , abc, ]
System.out.println("过滤掉空串: " + nonEmpty);
// => 过滤掉空串: [a, abc]
System.out.println("是 Predicate 实例: " + (isEmpty instanceof Predicate));
// => 是 Predicate 实例: true
```
<!-- /doctest -->

`isEmpty.negate()` 得到「非空」条件，直接传给 `Stream.filter`，空串被过滤掉。

{{Members java.util.function.Predicate}}

## 版本兼容性

{{Compat java.util.function.Predicate}}

{{MemberCompat java.util.function.Predicate}}

## 参见

- {{Jref java.util.function.Predicate#test}} —— 接口的函数式方法
- {{Jref java.util.function.BiPredicate#test}} —— 接收两个参数的谓词
- {{Jref java.util.function.IntPredicate#test}} —— 专用于 `int` 的谓词，避免装箱
- [`BiPredicate`](../BiPredicate/index.md) —— 接收两个参数的谓词
