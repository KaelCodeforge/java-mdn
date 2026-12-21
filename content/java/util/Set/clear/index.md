---
title: clear()
compat: java.util.Set#clear
---

# clear()

```java
public abstract void clear()
```

## 描述

移除这个 set 中的所有元素（可选操作）。调用返回后，这个 set 是空的。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 set 不支持 `clear` 方法 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#clear-basic -->
```java
Set<String> cleared = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
System.out.println("clear 前 size -> " + cleared.size());
// => clear 前 size -> 3
cleared.clear();
System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
// => clear 后 size -> 0，isEmpty -> true
cleared.clear();
System.out.println("对空 Set 再 clear -> isEmpty " + cleared.isEmpty());
// => 对空 Set 再 clear -> isEmpty true
Set<String> fixedClear = Collections.unmodifiableSet(new LinkedHashSet<String>(Arrays.asList("a")));
try {
    fixedClear.clear();
} catch (UnsupportedOperationException ex) {
    System.out.println("不可修改 Set clear -> " + ex.getClass().getSimpleName());
// => 不可修改 Set clear -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#clear}}

## 参见

- {{Jref java.util.Set#remove}} —— 只删掉一个元素
- {{Jref java.util.Set#isEmpty}} —— 判断是否已经清空
- [`Set`](../index.md) —— 这个接口的全部成员
