---
title: accept()
compat: java.util.function.BiConsumer#accept
---

# accept()

```java
public abstract void accept(T value, U other)
```

## 描述

对给定的两个参数执行本操作，没有返回值。

`accept` 是 `BiConsumer` 唯一的抽象方法（函数式方法），写 lambda 如 `(key, count) -> log.add(key + ":" + count)` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个输入参数，类型为 <code>T</code>。JDK 源码里叫 <code>t</code>；是否允许 <code>null</code> 由实现决定。</dd>
<dt><code>other</code></dt>
<dd>第二个输入参数，类型为 <code>U</code>。JDK 源码里叫 <code>u</code>；是否允许 <code>null</code> 由实现决定。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**基本用法：记录两个参数**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#accept-basic -->
```java
List<String> log = new ArrayList<String>();
BiConsumer<String, Integer> record = (key, count) -> log.add(key + ":" + count);
record.accept("apple", 3);
record.accept("pear", 5);
System.out.println("accept 两次后: " + log);
// => accept 两次后: [apple:3, pear:5]
record.accept(null, 0);
System.out.println("第一个参数传 null 也可以: " + log.get(2));
// => 第一个参数传 null 也可以: null:0
```
<!-- /doctest -->

**副作用：用两个参数更新外部状态**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#accept-side-effect -->
```java
Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
BiConsumer<Map<String, Integer>, String> countWord = (map, word) -> map.merge(word, 1, Integer::sum);
for (String word : new String[] {"a", "b", "a", "c", "a"}) {
    countWord.accept(counts, word);
}
System.out.println("统计结果: " + counts);
// => 统计结果: {a=3, b=1, c=1}
```
<!-- /doctest -->

**实现内部抛出的异常**

<!-- doctest java/util/function/BiConsumer/BiConsumerJob096.java#accept-exception -->
```java
List<Integer> parsed = new ArrayList<Integer>();
BiConsumer<String, String> parseInt = (label, text) -> parsed.add(Integer.parseInt(text));
parseInt.accept("ok", "42");
System.out.println("解析成功: " + parsed);
// => 解析成功: [42]
try {
    parseInt.accept("bad", "abc");
} catch (NumberFormatException e) {
    System.out.println("实现内部抛出的异常原样传出: " + e.getClass().getSimpleName()
            + "，消息: " + e.getMessage());
// => 实现内部抛出的异常原样传出: NumberFormatException，消息: For input string: "abc"
}
List<Integer> sizes = new ArrayList<Integer>();
BiConsumer<String, String> length = (label, text) -> sizes.add(text.length());
try {
    length.accept("null", null);
} catch (NullPointerException e) {
    System.out.println("实现内部解引用 null 抛出: " + e.getClass().getSimpleName());
// => 实现内部解引用 null 抛出: NullPointerException
}
```
<!-- /doctest -->

`accept` 本身没有声明受检异常；实现内部抛出的运行时异常不会被接口吞掉，而是直接传给调用方。

## 版本兼容性

{{Compat java.util.function.BiConsumer#accept}}

## 参见

- {{Jref java.util.function.BiConsumer#andThen}} —— 把两个 `BiConsumer` 依次串起来
- {{Jref java.util.function.Consumer#accept}} —— 只接收一个参数的同名方法
- [`BiConsumer`](../index.md) —— 这个接口的全部成员
