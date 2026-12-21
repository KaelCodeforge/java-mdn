---
title: cast()
compat: java.lang.Class#cast
---

# cast()

```java
public T cast(Object object)
```

## 描述

`Class` 的 **`cast(Object)`** 方法把对象转换为当前 `Class` 对象所表示的类或接口。转换成功返回原对象本身，失败抛出 `ClassCastException`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要转换的对象。</dd>
</dl>

## 返回值

返回转换后的对象引用。若 `object` 为 `null`，返回 `null`；否则返回的就是传入的原对象（引用身份不变）。若对象非 `null` 且不能赋给类型 `T`，抛出 `ClassCastException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对象非 `null`，且不能赋值给类型 `T` | `ClassCastException` |

## 示例

**正常转换：返回原对象**

<!-- doctest java/lang/Class/ClassJob009Types.java#cast-ok -->
```java
Class<String> stringClass = String.class;
Object raw = "hello";
String casted = stringClass.cast(raw);
System.out.println("cast 结果 -> " + casted);
// => cast 结果 -> hello
System.out.println("返回原对象本身 -> " + (casted == raw));
// => 返回原对象本身 -> true
```
<!-- /doctest -->

**null 直接返回 null**

<!-- doctest java/lang/Class/ClassJob009Types.java#cast-null -->
```java
String nothing = stringClass.cast(null);
System.out.println("cast(null) -> " + nothing);
// => cast(null) -> null
```
<!-- /doctest -->

**类型不匹配抛 ClassCastException**

<!-- doctest java/lang/Class/ClassJob009Types.java#cast-fail -->
```java
Class<Integer> intClass = Integer.class;
try {
    intClass.cast("hello");
} catch (ClassCastException ex) {
    System.out.println("Integer.class.cast(\"hello\") -> " + ex.getClass().getName());
// => Integer.class.cast("hello") -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#cast}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 收窄 Class 对象本身的类型
- {{Jref java.lang.Class#isInstance}} —— 只判断对象是否属于该类型
- [`Class`](../index.md) —— 这个类型的全部成员
