---
title: set()
compat: java.util.ListIterator#set
---

# set()

```java
public abstract void set(E element)
```

## 描述

`ListIterator` 的 **`set`** 用指定元素替换**最近一次调用 {{Jref java.util.ListIterator#next}} 或 {{Jref java.util.ListIterator#previous}} 返回的那个元素**。这是一个可选操作。注意它按「最后返回的元素」定位，而不是按游标位置。

只有当上一次 `next()` 或 `previous()` 之后**既没有调用过 {{Jref java.util.ListIterator#remove}}，也没有调用过 {{Jref java.util.ListIterator#add}}** 时，才能调用 `set()`。替换不会改变列表长度，也不会移动游标位置。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>用来替换最后返回元素的新元素。元素类型必须与该列表兼容，否则可能抛 <code>ClassCastException</code> 或 <code>IllegalArgumentException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个列表迭代器不支持 `set` 操作 | `UnsupportedOperationException` |
| 指定元素的类型不允许加入该列表 | `ClassCastException` |
| 指定元素的某些方面不允许加入该列表 | `IllegalArgumentException` |
| 既没有调用过 `next()` 也没有调用过 `previous()`，或者在上次调用它们之后已经调用过 `remove()` 或 `add()` | `IllegalStateException` |

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#set-basic -->
```java
{
    List<String> list = letters("a", "b", "c");
    ListIterator<String> it = list.listIterator();
    it.next();
    it.set("A");
    System.out.println("next() 后 set(\"A\") -> " + list);
// => next() 后 set("A") -> [A, b, c]
    it.next();
    it.next();
    it.previous();
    it.set("C");
    System.out.println("previous() 后 set(\"C\") -> " + list);
// => previous() 后 set("C") -> [A, b, C]
    ListIterator<String> fresh = letters("a").listIterator();
    try {
        fresh.set("x");
    } catch (IllegalStateException e) {
        System.out.println("没调用 next/previous 就 set() -> " + e.getClass().getSimpleName());
// => 没调用 next/previous 就 set() -> IllegalStateException
    }
    ListIterator<String> afterRemove = letters("a", "b").listIterator();
    afterRemove.next();
    afterRemove.remove();
    try {
        afterRemove.set("x");
    } catch (IllegalStateException e) {
        System.out.println("remove() 后再 set() -> " + e.getClass().getSimpleName());
// => remove() 后再 set() -> IllegalStateException
    }
    List<String> fixed = Collections.unmodifiableList(letters("x"));
    ListIterator<String> fixedIt = fixed.listIterator();
    fixedIt.next();
    try {
        fixedIt.set("y");
    } catch (UnsupportedOperationException e) {
        System.out.println("不可修改列表 set() -> " + e.getClass().getSimpleName());
// => 不可修改列表 set() -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#set}}

## 参见

- {{Jref java.util.ListIterator#next}} 与 {{Jref java.util.ListIterator#previous}}：确定要替换哪个元素
- {{Jref java.util.ListIterator#add}}：在游标前插入新元素
- {{Jref java.util.ListIterator#remove}}：删除最后返回的元素
- [`ListIterator`](../index.md) —— 这个接口的全部成员
