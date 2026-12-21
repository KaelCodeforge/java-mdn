---
title: test()
compat: java.util.function.IntPredicate#test
---

# test()

```java
public abstract boolean test(int value)
```

## 描述

判断给定的 `int` 值是否满足本判断条件。

`test` 是 `IntPredicate` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> value > 0` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要判断的 <code>int</code> 值。</dd>
</dl>

## 返回值

返回 `boolean`：`value` 满足条件时为 `true`，否则为 `false`。什么算满足条件由实现决定，接口本身不限制输入范围；实现中抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#test-basic -->
```java
IntPredicate isEven = value -> value % 2 == 0;
System.out.println("isEven.test(4): " + isEven.test(4));
// => isEven.test(4): true
System.out.println("isEven.test(5): " + isEven.test(5));
// => isEven.test(5): false
System.out.println("isEven.test(0): " + isEven.test(0));
// => isEven.test(0): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntPredicate#test}}

## 参见

- {{Jref java.util.function.IntPredicate#and}} —— 把两个判断做短路逻辑与
- {{Jref java.util.function.IntPredicate#negate}} —— 把判断结果取反
- {{Jref java.util.function.IntPredicate#or}} —— 把两个判断做短路逻辑或
- [`IntPredicate`](../index.md) —— 这个接口的全部成员
