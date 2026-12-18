---
title: clear()
compat: java.util.List#clear
---

# clear()

`List` 的 **`clear()`** 删除列表中的全部元素；方法返回后列表为空。

```java
public abstract void clear()
```

## 返回值

没有返回值。

## 说明

`clear()` 是可选操作。对数组实现的列表（如 `ArrayList`）来说，清空只是把元素引用置空并调整大小，底层数组的容量通常仍会保留；如果希望释放占用的空间，需要另外处理。清空后的列表 `size()` 为 `0`、{{Jref java.util.List#isEmpty}} 返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `clear` 操作（如不可修改的列表） | `UnsupportedOperationException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#clear-basic -->
```java
List<String> clearList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
clearList.clear();
System.out.println("clear() 后列表 -> " + clearList + "，size -> " + clearList.size() + "，isEmpty -> " + clearList.isEmpty());
// => clear() 后列表 -> []，size -> 0，isEmpty -> true
List<String> readOnlyClear = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
try {
    readOnlyClear.clear();
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 clear() -> " + ex.getClass().getSimpleName());
// => 不可变列表 clear() -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#clear}}

## 参见

- {{Jref java.util.List#isEmpty}} —— 清空后返回 `true`
- {{Jref java.util.List#remove-int}} —— 删除单个元素
- {{Jref java.util.List#removeAll}} —— 有条件地批量删除
- [`List`](../index.md) —— 这个类型的全部成员
