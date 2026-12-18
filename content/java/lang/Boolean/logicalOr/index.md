---
title: logicalOr()
compat: java.lang.Boolean#logicalOr
---

# logicalOr()

```java
public static boolean logicalOr(boolean value, boolean other)
```

## 描述

`logicalOr(boolean, boolean)` 对两个 `boolean` 操作数应用逻辑或运算并返回结果，等价于 `value || other`。它把运算符封装成静态方法，可以当作方法引用传给 `BinaryOperator<Boolean>` 这类函数式接口。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `boolean`：两个操作数中只要有一个为 `true` 就返回 `true`，两者都为 `false` 时返回 `false`。与 `||` 运算符不同，作为方法调用时两个参数都会先被求值，不存在短路求值效果。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#logicalOr-truth-table -->
```java
System.out.println("false || false -> " + Boolean.logicalOr(false, false));
// => false || false -> false
System.out.println("false || true  -> " + Boolean.logicalOr(false, true));
// => false || true  -> true
System.out.println("true  || false -> " + Boolean.logicalOr(true, false));
// => true  || false -> true
System.out.println("true  || true  -> " + Boolean.logicalOr(true, true));
// => true  || true  -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#logicalOr}}

## 参见

- {{Jref java.lang.Boolean#logicalAnd}}: 逻辑与运算
- {{Jref java.lang.Boolean#logicalXor}}: 逻辑异或运算
- [`Boolean`](../index.md): 这个类型的全部成员
