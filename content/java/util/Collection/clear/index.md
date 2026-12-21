---
title: clear()
compat: java.util.Collection#clear
---

# clear()

```java
public abstract void clear()
```

## 描述

移除当前集合中的所有元素（可选操作）。方法返回后集合为空。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前集合不支持 `clear` 操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#clear -->
```java
Collection<String> gone = new ArrayList<String>(Arrays.asList("a", "b"));
gone.clear();
System.out.println("clear 后 isEmpty: " + gone.isEmpty() + ", size: " + gone.size());
// => clear 后 isEmpty: true, size: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#clear}}

## 参见

- {{Jref java.util.Collection#isEmpty}}：判断集合是否为空
- {{Jref java.util.Collection#remove}}：只删一个元素
- [`Collection`](../index.md)：这个接口的全部成员
