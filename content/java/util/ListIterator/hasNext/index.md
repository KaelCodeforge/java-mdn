---
title: hasNext()
compat: java.util.ListIterator#hasNext
---

# hasNext()

```java
public abstract boolean hasNext()
```

## 描述

`ListIterator` 的 **`hasNext`** 在**向前遍历**时回答「后面还有元素吗」：如果接下来调用 {{Jref java.util.ListIterator#next}} 会返回一个元素而不是抛异常，就返回 `true`。

它只查询、不移动游标。当游标位于列表末尾（`nextIndex() == 列表长度`）时返回 `false`。它继承自 `Iterator`，语义与普通迭代器一致，只是这里还会随着 {{Jref java.util.ListIterator#previous}} 往回移动而重新变为 `true`。

## 返回值

返回 `boolean`：游标后面还有元素时为 `true`，否则为 `false`。返回的是基本类型值，不涉及原对象身份。

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#hasNext-basic -->
```java
{
    List<String> list = letters("a", "b");
    ListIterator<String> it = list.listIterator();
    System.out.println("开始 hasNext() -> " + it.hasNext());
// => 开始 hasNext() -> true
    it.next();
    System.out.println("读一个后 hasNext() -> " + it.hasNext());
// => 读一个后 hasNext() -> true
    it.next();
    System.out.println("读完后 hasNext() -> " + it.hasNext());
// => 读完后 hasNext() -> false
    System.out.println("空列表 hasNext() -> " + letters().listIterator().hasNext());
// => 空列表 hasNext() -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#hasNext}}

## 参见

- {{Jref java.util.ListIterator#next}}：返回下一个元素
- {{Jref java.util.ListIterator#hasPrevious}}：反向遍历时是否有前一个元素
- [`ListIterator`](../index.md) —— 这个接口的全部成员
