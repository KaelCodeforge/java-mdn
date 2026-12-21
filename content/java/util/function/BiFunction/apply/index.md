---
title: apply()
compat: java.util.function.BiFunction#apply
---

# apply()

```java
public abstract R apply(T value, U other)
```

## 描述

对给定的两个参数应用本函数，返回计算结果。

`apply` 是 `BiFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> left + right` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个函数参数，类型为 <code>T</code>。JDK 源码里叫 <code>t</code>；是否允许 <code>null</code> 由实现决定。</dd>
<dt><code>other</code></dt>
<dd>第二个函数参数，类型为 <code>U</code>。JDK 源码里叫 <code>u</code>；是否允许 <code>null</code> 由实现决定。</dd>
</dl>

## 返回值

返回函数的计算结果，类型为 `R`。结果是什么、是否可能为 `null` 都由实现决定，接口本身不限制输入与输出；实现中抛出的异常会原样传给调用方。

## 示例

**基本用法**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#apply-basic -->
```java
BiFunction<String, String, String> join = (left, right) -> left + "-" + right;
System.out.println("join.apply(\"A\", \"B\"): " + join.apply("A", "B"));
// => join.apply("A", "B"): A-B
BiFunction<Integer, Integer, Integer> max = (left, right) -> Math.max(left, right);
System.out.println("max.apply(3, 9): " + max.apply(3, 9));
// => max.apply(3, 9): 9
BiFunction<String, Integer, String> repeat = (text, times) -> {
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < times; i++) {
        builder.append(text);
    }
    return builder.toString();
};
System.out.println("repeat.apply(\"ab\", 3): " + repeat.apply("ab", 3));
// => repeat.apply("ab", 3): ababab
System.out.println("repeat.apply(\"ab\", 0): [" + repeat.apply("ab", 0) + "]");
// => repeat.apply("ab", 0): []
```
<!-- /doctest -->

**实现内部抛出的异常**

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#apply-exception -->
```java
BiFunction<String, Integer, Integer> parse = (text, radix) -> Integer.parseInt(text, radix);
System.out.println("parse.apply(\"ff\", 16): " + parse.apply("ff", 16));
// => parse.apply("ff", 16): 255
try {
    parse.apply("xyz", 10);
} catch (NumberFormatException e) {
    System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
            + "，消息: " + e.getMessage());
// => 实现内部抛出的异常原样传出: NumberFormatException，消息: For input string: "xyz"
}
```
<!-- /doctest -->

`apply` 没有声明任何受检异常；lambda 内部抛出的运行时异常直接传给调用方。

## 版本兼容性

{{Compat java.util.function.BiFunction#apply}}

## 参见

- {{Jref java.util.function.BiFunction#andThen}} —— 把当前函数的结果交给下一个函数
- {{Jref java.util.function.Function#apply}} —— 单参数版本的同名方法
- [`BiFunction`](../index.md) —— 这个接口的全部成员
