---
title: transform()
compat: java.lang.String#transform
---

# transform()

```java
public <R> R transform(Function<? super String, ? extends R> function)
```

## 描述

`String` 的 **`transform(Function)`** 把本字符串交给给定函数处理，返回函数的结果。语义就是 `function.apply(this)`，价值在于写法能挂在链式调用的中间。

它存在的唯一理由是**链式调用的位置**。`s.strip().toLowerCase()` 里每一步都得是 `String` 自己的方法，中间想插一段自己的处理就没地方放；`transform` 提供一条通道：

```java
"  hi  ".transform(String::strip).transform(s -> s + "!")   // "hi!"
```

它不做任何加工，也不包装异常：函数抛什么就抛什么，返回 `null` 就是 `null`。类型参数是 `<R> R`，所以返回类型跟着函数走——`"hello".transform(String::length)` 得到 `Integer`，可以接着当数字用。

直接调函数即可：`function.apply(s)`、`strip(s)` 语义完全一样，`transform` 只省掉一次重新开括号。因为参数类型就是 `Function`，方法引用能用的地方它都能用。

一句话结论：不是必需的能力，是写法上的便利；读别人代码时知道它等于 `function.apply(this)` 就够了。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>接收本字符串、返回结果的函数。不能为 <code>null</code>，否则抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

`function.apply(this)` 的结果，类型由函数决定（`R`）。函数返回 `String` 就得到 `String`，返回 `Integer` 就是 `Integer`。函数返回 `null` 时返回 `null`；不做任何加工，也不包装异常。

## 示例

**在链里插入自定义处理**

<!-- doctest java/lang/String/NewTextApi.java#transform-basic -->
```java
String raw = "  hi  ";
System.out.println("transform(String::strip) -> [" + raw.transform(String::strip) + "]");
// => transform(String::strip) -> [hi]
System.out.println("链式加后缀               -> " + raw.transform(String::strip).transform(s2 -> s2 + "!"));
// => 链式加后缀               -> hi!
try {
    raw.transform(null);
} catch (NullPointerException e) {
    System.out.println("函数为 null -> NullPointerException");
// => 函数为 null -> NullPointerException
}
```
<!-- /doctest -->

**返回值类型跟着函数走**

<!-- doctest java/lang/String/NewTextApi.java#transform-generic -->
```java
Integer len = "hello".transform(String::length);
System.out.println("String::length -> " + len + "，类型 " + len.getClass().getSimpleName());
// => String::length -> 5，类型 Integer
String upper = "abc".transform(s2 -> s2.toUpperCase() + s2.length());
System.out.println("lambda 结果    -> " + upper);
// => lambda 结果    -> ABC3
System.out.println("直接调用       -> " + "abc".toUpperCase() + 3);
// => 直接调用       -> ABC3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#transform}}

## 参见

- {{Jref java.lang.String#formatted}} —— 同样是方便链式写法的方法
- {{Jref java.lang.String#strip}} —— 常被当作 `transform(String::strip)` 的目标
- {{Jref java.lang.String#describeConstable}} —— 同批加入、同样很少用的方法
