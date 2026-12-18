---
title: remove()
compat: java.util.List#remove
---

# remove()

```java
public abstract boolean remove(Object object)
public abstract E remove(int index)
```

## 描述

`List` 的 **`remove`** 有两个重载：`remove(Object)` 按值删除第一个匹配的元素，`remove(int)` 按下标删除元素并返回被删掉的那个元素。

两个重载都是可选操作。

注意重载选择的坑：如果列表元素是 `Integer` 之类的数值类型，`list.remove(1)` 会匹配到 `remove(int)`（按**下标**删），而不是按值删 `1`。要按值删除包装类型的数字，需要装箱成对象传参：`list.remove(Integer.valueOf(1))`。

更正式地说，`remove(Object)` 删除满足 `(object == null ? get(i) == null : object.equals(get(i)))` 的**最小下标** `i` 处的元素。

`remove(int)` 删除元素后，该位置之后的所有元素整体左移一位，下标减一。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd><code>remove(Object)</code> 中要删除的元素；只删除第一次出现的匹配项，比较时 <code>null</code> 用引用相等，其余用 <code>equals</code>。</dd>
<dt><code>index</code></dt>
<dd><code>remove(int)</code> 中要删除的元素下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

`remove(Object)` 返回 `boolean`：列表原本包含该元素（也就是这次调用改变了列表）时返回 `true`，否则列表保持不变并返回 `false`。

`remove(int)` 返回 `E`：被删除的那个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `remove` 操作 | `UnsupportedOperationException` |
| `remove(Object)`：指定元素的类型与此列表不兼容（可选） | `ClassCastException` |
| `remove(Object)`：指定元素为 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |
| `remove(int)`：`index` 越界（`index < 0 || index >= size()`） | `IndexOutOfBoundsException` |

## 示例

**按值删与按下标删**

<!-- doctest java/util/List/ListMembersJob048.java#remove-basic -->
```java
List<String> removeList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
boolean removed = removeList.remove("a");
System.out.println("remove(\"a\") 删除第一个匹配，返回 -> " + removed + "，列表 -> " + removeList);
// => remove("a") 删除第一个匹配，返回 -> true，列表 -> [b, a, c]
boolean missing = removeList.remove("z");
System.out.println("remove(\"z\") 没有该元素，返回 -> " + missing + "，列表 -> " + removeList);
// => remove("z") 没有该元素，返回 -> false，列表 -> [b, a, c]
String byIndex = removeList.remove(0);
System.out.println("remove(0) 返回被删元素 -> " + byIndex + "，后面的元素左移 -> " + removeList);
// => remove(0) 返回被删元素 -> b，后面的元素左移 -> [a, c]
```
<!-- /doctest -->

**越界与不支持删除**

<!-- doctest java/util/List/ListMembersJob048.java#remove-exceptions -->
```java
List<String> removeErr = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    removeErr.remove(5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("remove(5) -> " + ex.getClass().getSimpleName());
// => remove(5) -> IndexOutOfBoundsException
}
List<String> readOnlyRemove = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
try {
    readOnlyRemove.remove("a");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 remove(\"a\") -> " + ex.getClass().getSimpleName());
// => 不可变列表 remove("a") -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#remove-Object, java.util.List#remove-int}}

## 参见

- {{Jref java.util.List#removeAll}} —— 批量删除另一个集合里出现过的元素
- {{Jref java.util.List#retainAll}} —— 只保留另一个集合里也有的元素
- {{Jref java.util.List#add-int-T}} —— 与之相反的插入操作
- {{Jref java.util.List#get}} —— 按下标取元素
- [`List`](../index.md) —— 这个类型的全部成员
