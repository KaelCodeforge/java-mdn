---
title: clear()
compat: java.util.AbstractList#clear
---

# clear()

```java
public void clear()
```

## 描述

`clear()` 删除列表中的所有元素，调用返回后列表为空。`AbstractList` 的默认实现是调用 `removeRange(0, size())`，因此除非重写了 `remove(int)` 或 `removeRange(int, int)`，对非空列表调用会抛 `UnsupportedOperationException`；空列表时 `removeRange` 的循环不会执行，所以不会抛异常。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `clear` 操作（默认实现下即 `remove(int)` 与 `removeRange` 均未重写且列表非空） | `UnsupportedOperationException` |

## 示例

**可改列表清空**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#clear-modifiable -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
list.clear();
System.out.println("clear 后 size: " + list.size() + "，isEmpty: " + list.isEmpty());
// => clear 后 size: 0，isEmpty: true
System.out.println("clear 过程中调用了 removeRange(0, size())，modCount: " + list.modCountValue());
// => clear 过程中调用了 removeRange(0, size())，modCount: 3
```
<!-- /doctest -->

**只读列表：空列表不抛异常，非空列表抛异常**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#clear-readonly -->
```java
ReadOnlyList<String> emptyReadOnly = new ReadOnlyList<String>(new ArrayList<String>());
emptyReadOnly.clear();
System.out.println("空只读列表 clear 不抛异常，isEmpty: " + emptyReadOnly.isEmpty());
// => 空只读列表 clear 不抛异常，isEmpty: true
List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(backing);
try {
    readOnly.clear();
} catch (UnsupportedOperationException e) {
    System.out.println("非空只读列表 clear 抛: " + e.getClass().getSimpleName());
// => 非空只读列表 clear 抛: UnsupportedOperationException
}
System.out.println("底层列表未被改动: " + backing);
// => 底层列表未被改动: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#clear}}

## 参见

- {{Jref java.util.AbstractList#removeRange}}: `clear` 默认实现所调用的方法
- {{Jref java.util.AbstractList#remove}}: 重写它也能让 `clear` 生效
- [`AbstractList`](../index.md): 这个类型的全部成员
