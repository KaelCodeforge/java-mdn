---
title: getClassContext()
compat: java.lang.SecurityManager#getClassContext
---

# getClassContext()

```java
protected Class[] getClassContext()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.getClassContext` 把当前执行栈返回为一个由各个栈帧所属类组成的数组。它是 `protected` 方法，安全检查管理器子类可以据此直接遍历调用链，自己决定要看哪些栈帧。

数组长度等于执行栈上的方法数：下标 `0` 是**当前正在执行的方法**所属的类，下标 `1` 是它的调用者所属的类，依此类推直到栈底。它只做栈快照，不检查权限；子类通常在重写某个 `check` 方法时调用它来查看调用方。

## 返回值

返回 `Class[]`：按从栈顶到栈底的顺序排列的栈帧所属类数组，`getClassContext()[0]` 是当前执行方法所在的类，之后依次是各级调用者。数组长度就是此刻栈上的方法层数。

## 示例

**读取执行栈：下标 0 是调用它的子类，随后是调用该子类的本类**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#getClassContext -->
```java
Probe pContext = new Probe();
Class[] stack = pContext.probeClassContext();
boolean hasSelf = false;
StringBuilder top = new StringBuilder();
for (int i = 0; i < stack.length; i++) {
    if (stack[i] == SecurityManagerJob030.class) {
        hasSelf = true;
    }
    if (i < 3) {
        if (i > 0) {
            top.append(", ");
        }
        top.append(stack[i].getName());
    }
}
System.out.println("栈深度 >= 2: " + (stack.length >= 2) + "，包含本类: " + hasSelf);
// => 栈深度 >= 2: true，包含本类: true
System.out.println("前几帧: " + top);
// => 前几帧: SecurityManagerJob030$Probe, SecurityManagerJob030
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#getClassContext}}

## 参见

- {{Jref java.lang.SecurityManager#classDepth}}：查找指定类在栈上的深度
- {{Jref java.lang.SecurityManager#inClass}}：判断指定类是否在栈上
- {{Jref java.lang.SecurityManager#currentLoadedClass}}：查找栈上最近一个非系统类加载器加载的类
- [`SecurityManager`](../index.md)：这个类型的全部成员
