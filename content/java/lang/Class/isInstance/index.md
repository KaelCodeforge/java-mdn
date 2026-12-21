---
title: isInstance()
compat: java.lang.Class#isInstance
---

# isInstance()

```java
public boolean isInstance(Object object)
```

## 描述

`Class` 的 `isInstance` 是 `instanceof` 运算符的动态版本：判断传入的对象是否可以安全地转型为当前 `Class` 所代表的引用类型。传入 `null` 一律返回 `false`；当前 `Class` 代表基本类型时也一律返回 `false`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查的对象引用，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 当前类型是类：`object` 是该类或其子类的实例时返回 `true`；
- 当前类型是数组类：`object` 能通过标识转换或拓宽引用转换变成该数组类型时返回 `true`；
- 当前类型是接口：`object` 的类或其任一父类实现了该接口时返回 `true`；
- 当前类型是基本类型：始终返回 `false`（装箱对象也不算）；
- `object` 为 `null`：返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isInstance-basic -->
```java
Object text = "abc";
System.out.println("String.class.isInstance(\"abc\") -> " + String.class.isInstance(text));
// => String.class.isInstance("abc") -> true
System.out.println("Object.class.isInstance(\"abc\") -> " + Object.class.isInstance(text));
// => Object.class.isInstance("abc") -> true
System.out.println("Integer.class.isInstance(\"abc\") -> " + Integer.class.isInstance(text));
// => Integer.class.isInstance("abc") -> false
System.out.println("String.class.isInstance(null) -> " + String.class.isInstance(null));
// => String.class.isInstance(null) -> false
System.out.println("CharSequence.class.isInstance(\"abc\") -> " + CharSequence.class.isInstance(text));
// => CharSequence.class.isInstance("abc") -> true
System.out.println("String[].class.isInstance(new String[0]) -> " + String[].class.isInstance(new String[0]));
// => String[].class.isInstance(new String[0]) -> true
System.out.println("int.class.isInstance(Integer.valueOf(1)) -> " + int.class.isInstance(Integer.valueOf(1)));
// => int.class.isInstance(Integer.valueOf(1)) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isInstance}}

## 参见

- {{Jref java.lang.Class#isAssignableFrom}}：在两个类型之间判断继承关系
- {{Jref java.lang.Class#cast}}：转型失败时抛出异常
- [`Class`](../index.md)
