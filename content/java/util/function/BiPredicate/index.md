---
title: BiPredicate
compat: java.util.function.BiPredicate
---

# BiPredicate

**`BiPredicate`** 是接收两个参数、返回 `boolean` 的判断函数式接口，是 `Predicate` 的双参数版本。

## 描述

`Predicate<T>` 只能接收一个参数，遇到“两个对象之间是否满足某种关系”的判断（比如两个字符串是否等长、两个数谁大）就得先把它们包成一个对象。`BiPredicate<T, U>` 直接把两个参数都放进 `test` 方法签名，用 lambda 写判断最自然：

```java
public interface BiPredicate<T, U>
```

它是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.BiPredicate#test}}：

```java
BiPredicate<String, String> sameLength = (first, second) -> first.length() == second.length();
boolean ok = sameLength.test("cat", "dog");   // true
```

`test` 之外的成员都是带实现的 `default` 方法，用来把两个判断拼起来，返回的都是**新的** `BiPredicate`，原判断保持不变：

| 成员 | 含义 | 什么时候求值右侧 |
|---|---|---|
| {{Jref java.util.function.BiPredicate#and}} | 逻辑与 | 仅当前判断为 `true` 时（短路） |
| {{Jref java.util.function.BiPredicate#or}} | 逻辑或 | 仅当前判断为 `false` 时（短路） |
| {{Jref java.util.function.BiPredicate#negate}} | 逻辑取反 | 没有右侧，对结果取反 |

短路意味着右侧判断有副作用或代价很高时，当前判断的结果已经能决定最终结果就不会再调用右侧；任一判断抛出的异常都会原样传给调用方。`and` 和 `or` 在**组合时**就用 `Objects.requireNonNull` 检查传入的判断，传 `null` 会立刻抛 `NullPointerException`，而不是等到求值时才出错。

`and`、`or` 的参数类型是 `BiPredicate<? super T, ? super U>`，所以参数类型更宽的上游判断可以直接组合进来。可用方法引用时也可以直接引用已有的双参数 `static boolean` 方法；需要把单参数 `Predicate` 适配成双参数时，忽略其中一个参数即可：`(first, second) -> oneArgPredicate.test(first)`。

## 示例

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#intro -->
```java
BiPredicate<String, String> sameLength = (first, second) -> first.length() == second.length();
System.out.println("sameLength.test(\"cat\", \"dog\"): " + sameLength.test("cat", "dog"));
// => sameLength.test("cat", "dog"): true
System.out.println("sameLength.test(\"cat\", \"bird\"): " + sameLength.test("cat", "bird"));
// => sameLength.test("cat", "bird"): false
```
<!-- /doctest -->

{{Members java.util.function.BiPredicate}}

## 版本兼容性

{{Compat java.util.function.BiPredicate}}

{{MemberCompat java.util.function.BiPredicate}}

## 参见

- [`Predicate`](../Predicate/index.md) —— 单参数版本的判断接口
- [`BiFunction`](../BiFunction/index.md) —— 同样接收两个参数，但返回任意结果
- [`BiConsumer`](../BiConsumer/index.md) —— 同样接收两个参数，但没有返回值
- [`java.util`](../../index.md) —— 上层包 `java.util`
