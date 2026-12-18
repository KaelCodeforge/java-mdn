---
title: clear()
compat: java.util.AbstractCollection#clear
---

# clear()

```java
public void clear()
```

## 描述

清空集合。`AbstractCollection` 的默认实现遍历本集合，用 `Iterator.remove` 逐个删除元素；大多数实现会为效率考虑重写这个方法。

默认实现会在迭代器不支持 `remove` 时抛异常：如果集合为空，循环一次都不执行，所以不会抛；如果集合非空，调用第一次 `remove` 就会抛 `UnsupportedOperationException`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合的 `iterator()` 返回的迭代器不支持 `remove`，且本集合非空 | `UnsupportedOperationException` |

注意条件里包含“本集合非空”：空集合调用 `clear()` 不会触发 `remove`，即使是只读集合也正常返回。

## 示例

**可修改集合**

示例里的 `SimpleList` 的迭代器支持 `remove`，所以默认的 `clear` 能把元素逐个删干净：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#clear-modifiable -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
list.clear();
System.out.println("clear 后 size: " + list.size() + "，isEmpty: " + list.isEmpty());
// => clear 后 size: 0，isEmpty: true
```
<!-- /doctest -->

**只读集合**

`ReadOnly` 的迭代器没有实现 `remove`。空集合调用 `clear` 直接返回；非空集合会在第一次 `remove` 时抛出异常，底层列表保持原样：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#clear-readonly -->
```java
List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
ReadOnly<String> empty = new ReadOnly<String>(new ArrayList<String>());
empty.clear();
System.out.println("空只读集合 clear 不抛异常，isEmpty: " + empty.isEmpty());
// => 空只读集合 clear 不抛异常，isEmpty: true
ReadOnly<String> readOnly = new ReadOnly<String>(backing);
try {
    readOnly.clear();
} catch (UnsupportedOperationException e) {
    System.out.println("非空只读集合 clear 抛: " + e.getClass().getSimpleName());
// => 非空只读集合 clear 抛: UnsupportedOperationException
}
System.out.println("底层列表未被改动: " + backing);
// => 底层列表未被改动: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#clear}}

## 参见

- {{Jref java.util.AbstractCollection#remove}}：删除单个元素，同样依赖迭代器的 `remove`
- {{Jref java.util.AbstractCollection#isEmpty}}：判断是否已经清空
- [`AbstractCollection`](../index.md)：这个类型的全部成员
