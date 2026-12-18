---
title: apply()
compat: java.util.function.IntFunction#apply
---

# apply()

```java
public abstract R apply(int value)
```

## 描述

对给定的 `int` 参数应用这个函数，返回结果 `R`。

`apply` 是 `IntFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `n -> n * n` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>int</code> 参数，可以是任意 <code>int</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的结果，类型是类型参数 `R`。怎么由 `value` 得到结果完全由实现决定，接口不限制输入范围，也不要求结果非 `null`；实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntFunction/IntFunctionBasics.java#apply-basic -->
```java
IntFunction<String> repeat = n -> {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < n; i++) {
        sb.append('*');
    }
    return sb.toString();
};
System.out.println("repeat.apply(4): " + repeat.apply(4));
// => repeat.apply(4): ****
System.out.println("repeat.apply(0): [" + repeat.apply(0) + "]");
// => repeat.apply(0): []
IntFunction<Integer> sign = n -> n > 0 ? 1 : (n < 0 ? -1 : 0);
System.out.println("sign.apply(-10): " + sign.apply(-10)
        + ", sign.apply(0): " + sign.apply(0)
        + ", sign.apply(7): " + sign.apply(7));
// => sign.apply(-10): -1, sign.apply(0): 0, sign.apply(7): 1
```
<!-- /doctest -->

**按下标构造数组**

<!-- doctest java/util/function/IntFunction/IntFunctionBasics.java#apply-array-factory -->
```java
IntFunction<String[]> newArray = String[]::new;
String[] arr = newArray.apply(3);
System.out.println("newArray.apply(3).length: " + arr.length);
// => newArray.apply(3).length: 3
IntFunction<int[]> ints = int[]::new;
System.out.println("ints.apply(5).length: " + ints.apply(5).length);
// => ints.apply(5).length: 5
```
<!-- /doctest -->

方法引用 `String[]::new` 本身就是一个 `IntFunction<String[]>`：参数是数组长度，返回值是新数组。

## 版本兼容性

{{Compat java.util.function.IntFunction#apply}}

## 参见

- [`IntFunction`](../index.md) —— 这个接口的全部成员
- [`Function`](../../Function/index.md) —— 泛型版本 `Function<T, R>` 的 `apply`，入参为引用类型
- [`LongFunction`](../../LongFunction/index.md) —— 面向 `long` 的同族接口
