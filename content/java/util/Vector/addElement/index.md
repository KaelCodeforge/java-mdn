---
title: addElement()
compat: java.util.Vector#addElement
---

# addElement()

```java
public void addElement(E object)
```

## 描述

`Vector.addElement(E)` 把指定元素追加到表的末尾，使大小加一；如果大小超过容量，会自动扩容。功能上与 `List` 接口的 `add(E)` 完全相同。

这是集合框架之前就有的老式方法：参数顺序和语义都与今天一致，只是不返回布尔值。新代码通常直接写 `add(E)`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要添加的元素。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#addElement -->
```java
Vector<String> grow = new Vector<String>(2);
grow.addElement("甲");
grow.addElement("乙");
grow.addElement("丙");
System.out.println("addElement 三次后: " + grow + "，size=" + grow.size() + "，capacity=" + grow.capacity());
// => addElement 三次后: [甲, 乙, 丙]，size=3，capacity=4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#addElement}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 对应的 `List` 接口方法，返回 `boolean`
- {{Jref java.util.Vector#addAll-Collection}} —— 一次追加整个集合
- {{Jref java.util.Vector#insertElementAt}} —— 老式按索引插入方法
- [`Vector`](../index.md) —— 这个类型的全部成员
