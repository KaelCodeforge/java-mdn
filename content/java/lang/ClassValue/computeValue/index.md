---
title: computeValue()
compat: java.lang.ClassValue#computeValue
---

# computeValue()

```java
protected abstract T computeValue(Class<?> type)
```

## 描述

`ClassValue` 的抽象方法 `computeValue` 为给定的类型计算这个 `ClassValue` 派生出的值。它由第一个通过 `get` 访问该类型值的线程调用。

通常每个类最多调用一次；如果之后调用了 {{Jref java.lang.ClassValue#remove}}，再次读取时可能重新调用。如果本方法抛出异常，对应的 `get` 调用会以该异常异常终止，并且不会记录任何类值。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要计算类值的类型，可以是类、接口、基本类型或 <code>void.class</code>。</dd>
</dl>

## 返回值

返回为给定类型新计算出的值，类型为 `T`。这个值会被 `get` 调用方拿到，并在安装后作为该类型在此 `ClassValue` 下的缓存值。

## 示例

**按类型计算值**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#computeValue-basic -->
```java
NameLength cv = new NameLength();
System.out.println("String.class.getName(): " + String.class.getName() + "，长度 " + cv.get(String.class));
// => String.class.getName(): java.lang.String，长度 16
System.out.println("int.class.getName(): " + int.class.getName() + "，长度 " + cv.get(int.class));
// => int.class.getName(): int，长度 3
System.out.println("void.class.getName(): " + void.class.getName() + "，长度 " + cv.get(void.class));
// => void.class.getName(): void，长度 4
System.out.println("Map.class.getName(): " + Map.class.getName() + "，长度 " + cv.get(Map.class));
// => Map.class.getName(): java.util.Map，长度 13
System.out.println("String 的 computeValue 调用次数: " + cv.callsFor(String.class));
// => String 的 computeValue 调用次数: 1
```
<!-- /doctest -->

**计算抛异常时不记录值，下次读取重新计算**

<!-- doctest java/lang/ClassValue/ClassValueBasics.java#computeValue-throws -->
```java
Flaky flaky = new Flaky();
try {
    flaky.get(String.class);
} catch (IllegalStateException e) {
    System.out.println("computeValue 抛异常，get 原样传出: " + e.getClass().getSimpleName() + ": " + e.getMessage() + "，计算次数 " + flaky.calls);
// => computeValue 抛异常，get 原样传出: IllegalStateException: 首次计算失败，计算次数 1
}
System.out.println("未记录值时再次 get 会重新计算: " + flaky.get(String.class) + "，计算次数 " + flaky.calls);
// => 未记录值时再次 get 会重新计算: retry:String，计算次数 2
System.out.println("成功后被缓存: " + flaky.get(String.class) + "，计算次数 " + flaky.calls);
// => 成功后被缓存: retry:String，计算次数 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassValue#computeValue}}

## 参见

- {{Jref java.lang.ClassValue#get}} —— 触发计算的读取方法
- {{Jref java.lang.ClassValue#remove}} —— 让后续读取重新计算
- [`ClassValue`](../index.md) —— 这个类型的全部成员
