---
title: inClass()
compat: java.lang.SecurityManager#inClass
---

# inClass()

```java
protected boolean inClass(String name)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.inClass` 测试执行栈上是否存在来自指定类的方法，也就是判断某个类的代码是否正处在当前调用链中。它把 `classDepth` 的结果包装成布尔值，语义上等价于 `classDepth(name) >= 0`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的类的全限定名，例如 <code>java.io.File</code> 或调用方自己的完整类名。</dd>
</dl>

## 返回值

返回 `boolean`：执行栈上存在来自指定名称类的方法时返回 `true`；栈上没有这个类的任何栈帧时返回 `false`。

## 示例

**本类在调用栈上返回 `true`，不存在的类返回 `false`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#inClass -->
```java
Probe pInClass = new Probe();
System.out.println("inClass(本类全名): " + pInClass.probeInClass(SecurityManagerJob030.class.getName()));
// => inClass(本类全名): true
System.out.println("inClass(不存在的类): " + pInClass.probeInClass("no.such.Example"));
// => inClass(不存在的类): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#inClass}}

## 参见

- {{Jref java.lang.SecurityManager#classDepth}}：返回指定类在栈上的具体深度
- {{Jref java.lang.SecurityManager#getClassContext}}：返回整个执行栈的类数组
- {{Jref java.lang.SecurityManager#inClassLoader}}：判断栈上是否存在类加载器加载的类
- [`SecurityManager`](../index.md)：这个类型的全部成员
