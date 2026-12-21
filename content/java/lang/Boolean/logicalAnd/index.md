---
title: logicalAnd()
compat: java.lang.Boolean#logicalAnd
---

# logicalAnd()

```java
public static boolean logicalAnd(boolean value, boolean other)
```

## 描述

`logicalAnd(boolean, boolean)` 对两个 `boolean` 操作数应用逻辑与运算并返回结果，等价于 `value && other`。它把运算符封装成静态方法，可以当作方法引用传给 `BinaryOperator<Boolean>` 这类函数式接口。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `boolean`：两个操作数都为 `true` 时返回 `true`，否则返回 `false`。与 `&&` 运算符不同，作为方法调用时两个参数都会先被求值，不存在短路求值效果。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#logicalAnd-truth-table -->
```java
System.out.println("false && false -> " + Boolean.logicalAnd(false, false));
// => false && false -> false
System.out.println("false && true  -> " + Boolean.logicalAnd(false, true));
// => false && true  -> false
System.out.println("true  && false -> " + Boolean.logicalAnd(true, false));
// => true  && false -> false
System.out.println("true  && true  -> " + Boolean.logicalAnd(true, true));
// => true  && true  -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#logicalAnd}}

## 参见

- {{Jref java.lang.Boolean#logicalOr}}: 逻辑或运算
- {{Jref java.lang.Boolean#logicalXor}}: 逻辑异或运算
- [`Boolean`](../index.md): 这个类型的全部成员
