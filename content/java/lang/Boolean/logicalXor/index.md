---
title: logicalXor()
compat: java.lang.Boolean#logicalXor
---

# logicalXor()

```java
public static boolean logicalXor(boolean value, boolean other)
```

## 描述

`logicalXor(boolean, boolean)` 对两个 `boolean` 操作数应用逻辑异或运算并返回结果，等价于 `value ^ other`：当且仅当两个操作数不同时结果为 `true`。它把运算符封装成静态方法，可以当作方法引用传给 `BinaryOperator<Boolean>` 这类函数式接口。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `boolean`：两个操作数一个为 `true`、另一个为 `false` 时返回 `true`；两个都为 `true` 或都为 `false` 时返回 `false`。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#logicalXor-truth-table -->
```java
System.out.println("false ^ false -> " + Boolean.logicalXor(false, false));
// => false ^ false -> false
System.out.println("false ^ true  -> " + Boolean.logicalXor(false, true));
// => false ^ true  -> true
System.out.println("true  ^ false -> " + Boolean.logicalXor(true, false));
// => true  ^ false -> true
System.out.println("true  ^ true  -> " + Boolean.logicalXor(true, true));
// => true  ^ true  -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#logicalXor}}

## 参见

- {{Jref java.lang.Boolean#logicalAnd}}: 逻辑与运算
- {{Jref java.lang.Boolean#logicalOr}}: 逻辑或运算
- [`Boolean`](../index.md): 这个类型的全部成员
