---
title: accept()
compat: java.util.function.Consumer#accept
---

# accept()

```java
public abstract void accept(T value)
```

## 描述

对给定的参数执行本操作，没有返回值。

`accept` 是 `Consumer` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> seen.add("[" + value + "]")` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给操作的输入参数，类型为 <code>T</code>。JDK 源码里叫 <code>t</code>；是否允许 <code>null</code> 由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**基本用法：消费一个值**

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#accept-basic -->
```java
List<String> seen = new ArrayList<String>();
Consumer<String> collect = value -> seen.add("[" + value + "]");
collect.accept("a");
collect.accept("b");
System.out.println("accept 两次后: " + seen);
// => accept 两次后: [[a], [b]]
Consumer<String> append = seen::add;
append.accept("直接引用方法");
System.out.println("方法引用: " + seen.get(2));
// => 方法引用: 直接引用方法
```
<!-- /doctest -->

**实现内部抛出的异常**

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#accept-exception -->
```java
List<Integer> numbers = new ArrayList<Integer>();
Consumer<String> parse = text -> numbers.add(Integer.parseInt(text));
parse.accept("42");
System.out.println("解析成功: " + numbers);
// => 解析成功: [42]
try {
    parse.accept("abc");
} catch (NumberFormatException e) {
    System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
            + "，消息: " + e.getMessage());
// => 实现内部抛出的异常原样传出: NumberFormatException，消息: For input string: "abc"
}
Consumer<String> length = text -> numbers.add(text.length());
try {
    length.accept(null);
} catch (NullPointerException e) {
    System.out.println("实现内部解引用 null 抛出: " + e.getClass().getSimpleName());
// => 实现内部解引用 null 抛出: NullPointerException
}
```
<!-- /doctest -->

`accept` 本身没有声明受检异常；实现内部抛出的运行时异常不会被接口吞掉，而是直接传给调用方。

## 版本兼容性

{{Compat java.util.function.Consumer#accept}}

## 参见

- {{Jref java.util.function.Consumer#andThen}} —— 把两个 `Consumer` 依次串起来
- {{Jref java.util.function.BiConsumer#accept}} —— 接收两个参数的同名方法
- [`Consumer`](../index.md) —— 这个接口的全部成员
