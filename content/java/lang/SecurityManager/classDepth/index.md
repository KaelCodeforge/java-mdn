---
title: classDepth()
compat: java.lang.SecurityManager#classDepth
---

# classDepth()

```java
protected int classDepth(String name)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.classDepth` 返回执行栈上指定类的第一个栈帧深度，也就是离当前执行点最近的那一帧。它是 `protected` 方法，供安全管理器子类在做安全检查时查询“某个类的代码是否正处在当前调用链上”。

查找按类名匹配栈帧所属的类；同一个类可能在栈上出现多次，方法返回最靠栈顶的那一次。它只读取调用栈，本身不做任何权限检查。子类也可以重写它，改用其他方式判断调用者的位置。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要搜索的类的全限定名，例如 <code>java.lang.String</code> 或本类所在的完整类名。</dd>
</dl>

## 返回值

返回 `int`：找到时返回对应栈帧的深度（`0` 表示最靠近当前执行点的栈帧），栈上不存在指定类的帧时返回 `-1`。注意栈深度的具体数值取决于当前调用链，判断存在性时通常只比较它是否大于等于 `0`。

## 示例

**查询本类以及不在栈上的类**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#classDepth -->
```java
Probe pDepth = new Probe();
int selfDepth = pDepth.probeClassDepth(SecurityManagerJob030.class.getName());
int missingDepth = pDepth.probeClassDepth("no.such.Example");
System.out.println("classDepth(本类) >= 0: " + (selfDepth >= 0) + "，classDepth(不存在的类): " + missingDepth);
// => classDepth(本类) >= 0: true，classDepth(不存在的类): -1
System.out.println("classDepth(java.lang.String): " + pDepth.probeClassDepth("java.lang.String"));
// => classDepth(java.lang.String): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#classDepth}}

## 参见

- {{Jref java.lang.SecurityManager#inClass}}：把 <code>classDepth</code> 的结果包装成布尔判断
- {{Jref java.lang.SecurityManager#classLoaderDepth}}：查询最近一个非系统类加载器类的栈深度
- {{Jref java.lang.SecurityManager#getClassContext}}：一次取得整个执行栈的类数组
- [`SecurityManager`](../index.md)：这个类型的全部成员
