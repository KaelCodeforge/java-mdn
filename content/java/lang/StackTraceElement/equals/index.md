---
title: equals()
compat: java.lang.StackTraceElement#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

判断指定对象是否为表示同一执行点的另一个 `StackTraceElement` 实例。

比较时文件名、类名和方法名都用 `Objects.equals` 判断，因此文件名为 `null` 时也能正确比较。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与当前栈帧元素比较的对象。</dd>
</dl>

## 返回值

当且仅当 `object` 是 `StackTraceElement` 且两个元素表示同一个执行点时返回 `true`。两个栈帧元素 `a` 和 `b` 相等的条件是：

```java
Objects.equals(a.getFileName(), b.getFileName()) &&
a.getLineNumber() == b.getLineNumber() &&
Objects.equals(a.getClassName(), b.getClassName()) &&
Objects.equals(a.getMethodName(), b.getMethodName())
```

参数为 `null` 或其它类型时返回 `false`；与自身比较返回 `true`。

## 示例

**逐字段比较与边界情况**

<!-- doctest java/lang/StackTraceElement/StackTraceElementJob073.java#equals -->
```java
StackTraceElement a = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
StackTraceElement b = new StackTraceElement("com.example.Demo", "run", "Demo.java", 42);
System.out.println("四个字段都相同 -> " + a.equals(b));
// => 四个字段都相同 -> true
System.out.println("行号不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "run", "Demo.java", 43)));
// => 行号不同 -> false
System.out.println("文件名不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "run", "Other.java", 42)));
// => 文件名不同 -> false
System.out.println("方法名不同 -> " + a.equals(new StackTraceElement("com.example.Demo", "walk", "Demo.java", 42)));
// => 方法名不同 -> false
System.out.println("类名不同 -> " + a.equals(new StackTraceElement("com.example.Other", "run", "Demo.java", 42)));
// => 类名不同 -> false
System.out.println("与 null 比较 -> " + a.equals(null));
// => 与 null 比较 -> false
System.out.println("与其它类型比较 -> " + a.equals("com.example.Demo.run(Demo.java:42)"));
// => 与其它类型比较 -> false
StackTraceElement n1 = new StackTraceElement("com.example.Demo", "run", null, -1);
StackTraceElement n2 = new StackTraceElement("com.example.Demo", "run", null, -1);
System.out.println("fileName 都为 null 也相等 -> " + n1.equals(n2));
// => fileName 都为 null 也相等 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StackTraceElement#equals}}

## 参见

- {{Jref java.lang.StackTraceElement#hashCode}} —— 与 `equals` 配套的哈希码
- {{Jref java.lang.StackTraceElement#getClassName}} —— 参与比较的类名
- {{Jref java.lang.StackTraceElement#getFileName}} —— 参与比较的文件名
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
