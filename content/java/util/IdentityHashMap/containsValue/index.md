---
title: containsValue()
compat: java.util.IdentityHashMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

判断指定的对象引用是否是这个 identity hash map 中的值。判断同样按引用相等（==），而不是 `equals`。与 `containsKey` 不同，这个方法需要线性扫描整个表。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要测试是否存在于 map 中的值，按引用相等比较。</dd>
</dl>

## 返回值

map 把一个或多个键映射到这个指定的对象引用时返回 `true`，否则返回 `false`。内容相等但引用不同的对象不算命中。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#contains-value -->
```java
String value = new String("v");
IdentityHashMap<String, String> cv = new IdentityHashMap<String, String>();
cv.put(new String("k"), value);
System.out.println("同一引用值: " + cv.containsValue(value));
// => 同一引用值: true
System.out.println("相等但不同引用值: " + cv.containsValue(new String("v")));
// => 相等但不同引用值: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#containsValue}}

## 参见

- {{Jref java.util.IdentityHashMap#containsKey}}：判断某个对象引用是否是键
- {{Jref java.util.IdentityHashMap#values}}：值的集合视图
- [`IdentityHashMap`](../index.md)：这个类的全部成员
