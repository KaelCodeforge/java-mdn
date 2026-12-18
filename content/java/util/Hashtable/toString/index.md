---
title: toString()
compat: java.util.Hashtable#toString
---

# toString()

```java
public String toString()
```

## 描述

`Hashtable` 的 **`toString`** 把整张表渲染成一个字符串：外层是一对花括号，条目之间用逗号和空格分隔，每个条目写成「键=值」，键和值各自通过 `toString()` 转换。空表返回 `"{}"`。

这是 `AbstractMap` 风格的集合表示，例如 `{one=1, two=2}`。条目出现的顺序取决于哈希桶的遍历顺序，**不保证**与插入顺序或键的排序一致，所以不要依赖多个条目时的打印顺序做断言。如果某个键或值就是表自身，该位置会输出 `"(this Map)"`，避免无限递归。方法带 `synchronized`。

## 返回值

返回一个 `String`，内容为 `{key=value, ...}` 形式的条目集合；空表返回 `"{}"`。每次调用生成新的字符串对象，不返回原表本身。

## 示例

**空表、单条目与自引用**

<!-- doctest java/util/Hashtable/HashtableJob037.java#toString-basic -->
```java
Hashtable<String, Integer> str = new Hashtable<>();
System.out.println("空表：" + str.toString());
// => 空表：{}
str.put("one", 1);
System.out.println("单条目：" + str.toString());
// => 单条目：{one=1}
Hashtable<String, Object> self = new Hashtable<>();
self.put("me", self);
System.out.println("自引用：" + self.toString());
// => 自引用：{me=(this Map)}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#toString}}

## 参见

- {{Jref java.util.Hashtable#values}} —— 只取所有值
- {{Jref java.util.Hashtable#entrySet}} —— 遍历键值对集合
- [`Hashtable`](../index.md) —— 这个类型的全部成员
