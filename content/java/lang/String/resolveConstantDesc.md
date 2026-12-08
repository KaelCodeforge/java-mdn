---
title: String.resolveConstantDesc()
compat: java.lang.String#resolveConstantDesc
---

# String.resolveConstantDesc()

`String` 的 **`resolveConstantDesc(MethodHandles.Lookup lookup)`** 把本实例解析成常量描述符对应的值，返回的就是字符串本身。

## 语法

```java
public String resolveConstantDesc(MethodHandles.Lookup lookup)
```

### 参数

<dl class="api-list">
<dt><code>lookup</code></dt>
<dd>查找上下文。解析字段、方法句柄这类需要解析符号引用的常量时才用得上；<code>String</code> 的实现里根本没用它，传 <code>null</code> 也能正常返回。</dd>
</dl>

### 返回值

接收者本身，同一个对象引用，不抛异常。

## 描述

Java 12 起才有这个方法，Java 8 里没有它。

它是 `ConstantDesc` 接口的方法：给定查找上下文，把这个"常量描述"变成实际能用的值。`String` 不需要链接也不需要在类里查什么，`this` 已经是最终值，所以方法体等于 `return this`。

和 {{Jref java.lang.String#describeConstable}} 的关系是互逆的：`describeConstable()` 得到 `Optional<String>`（描述），再对里面的值调 `resolveConstantDesc(lookup)` 又能拿回同一个对象。对 `String` 来说这一来一回没有任何变换，纯粹是让 `String` 满足常量 API 的接口约定。

普通业务代码用不到它；需要它的地方是字节码工具、`invokedynamic` 引导方法、动态常量（condy）相关代码。

## 示例

### 返回的就是自己，lookup 传 null 也一样

<!-- doctest java/lang/String/NewTextApi.java#resolveConstantDesc-basic -->
```java
MethodHandles.Lookup lookup = MethodHandles.lookup();
String target = "abc";
String resolved = target.resolveConstantDesc(lookup);
System.out.println("resolveConstantDesc() -> " + resolved);
// => resolveConstantDesc() -> abc
System.out.println("就是它自己            -> " + (resolved == target));
// => 就是它自己            -> true
System.out.println("lookup 传 null 也行   -> " + (target.resolveConstantDesc(null) == target));
// => lookup 传 null 也行   -> true
System.out.println("实现了 ConstantDesc   -> " + (target instanceof java.lang.constant.ConstantDesc));
// => 实现了 ConstantDesc   -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#resolveConstantDesc}}

## 参见

- {{Jref java.lang.String#describeConstable}} —— 反方向：拿到 `Optional` 形式的常量描述
- {{Jref java.lang.String#intern}} —— 与"常量语义"相关的字符串池
