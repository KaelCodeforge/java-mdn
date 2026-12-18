---
title: Object(...)
compat: java.lang.Object#Object
---

# Object(...)

```java
public Object()
```

## 描述

唯一的构造器，无参数，不做任何初始化。普通类即使不写构造器，编译器生成的默认构造器最后也链到它。

`new Object()` 本身很少直接出现——它的意义在于**任何类型都能当 `Object` 用**：装进 `Object[]`、接受 `Object` 参数、接受自动装箱后的基本类型。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#construct -->
```java
Object o = new Object();
System.out.println("new Object() 拿到的是 Object 的实例：" + (o instanceof Object));
// => new Object() 拿到的是 Object 的实例：true
System.out.println("\"abc\" 也是 Object：" + ("abc" instanceof Object));
// => "abc" 也是 Object：true
System.out.println("Integer.valueOf(42) 也是 Object：" + (Integer.valueOf(42) instanceof Object));
// => Integer.valueOf(42) 也是 Object：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Object#Object}}
