---
title: UnsupportedOperationException
compat: java.lang.UnsupportedOperationException
---

# UnsupportedOperationException

**`UnsupportedOperationException`** 表示请求的操作当前对象不支持，例如向不可变集合调用 `add`。它是 Java Collections Framework 中的一员。

```java
public class UnsupportedOperationException extends RuntimeException
```

## 描述

javadoc 的说明是：当请求的操作不被支持时抛出 `UnsupportedOperationException`；该类是 Java Collections Framework 的成员。

集合框架的接口只规定方法语义，并不要求每个实现都支持全部操作。例如 `Collection` 的 `add`、`remove`、`clear`，`List` 的 `set`，`Map` 的 `put` 等操作都可能被实现选择为「不支持」；此时实现就会抛出 `UnsupportedOperationException`，而且接口文档明确允许这么做。常见会抛出它的场景：

| 场景 | 说明 |
|---|---|
| 不可变包装 | `Collections.unmodifiableList`、`unmodifiableSet`、`unmodifiableMap` 等返回的视图拒绝一切修改操作 |
| 空集合与单元素集合 | `Collections.emptyList()`、`singletonList()` 等返回的集合不支持增删 |
| `Arrays.asList` | 返回的是定长列表：`set` 可以修改元素，但 `add`、`remove`、`clear` 会抛出本异常 |
| 迭代器删除 | 某些集合的 `Iterator.remove()` 或 `ListIterator.add()` 没有实现，会抛出本异常 |
| 自定义集合 | 继承 `AbstractList` 等骨架类时，没有覆写的修改方法默认就抛出 `UnsupportedOperationException` |

**与相邻异常的区别。**

| 异常 | 含义 |
|---|---|
| `UnsupportedOperationException` | 这个实现根本不支持这类操作 |
| `IllegalArgumentException` | 支持该操作，但传入的参数值不合法 |
| `IllegalStateException` | 操作本身支持，但当前对象状态不允许 |
| `IndexOutOfBoundsException` | 操作支持，但下标越界 |

**非受检。** 它直接继承 `RuntimeException`，不需要在方法签名里声明 `throws`。

**怎么处理。** 需要修改集合时，不要对不可变视图或定长列表做修改；先复制成可变集合再修改（例如 `new ArrayList<>(list)`）。在自定义集合实现中，可以在文档或 `Javadoc` 中说明哪些操作不支持，并统一抛出本异常。若操作是否支持取决于运行期拿到的具体实现，可以在调用前判断，或者捕获 `UnsupportedOperationException` 后走降级分支。

**构造对象。** 它有四个构造器：`UnsupportedOperationException()`、`UnsupportedOperationException(String)`、`UnsupportedOperationException(String, Throwable)` 和 `UnsupportedOperationException(Throwable)`，详见 [`UnsupportedOperationException(...)`](constructors/)。

## 示例

**不可变列表的 `add`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionJob106.java#unmodifiable-list-add -->
```java
List<String> readOnly = Collections.unmodifiableList(Arrays.asList("a", "b"));
try {
    readOnly.add("c");
} catch (UnsupportedOperationException e) {
    System.out.println("不可变列表 add -> " + e.getClass().getName());
// => 不可变列表 add -> java.lang.UnsupportedOperationException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**不可变列表的 `set`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionJob106.java#unmodifiable-list-set -->
```java
List<String> readOnlyForSet = Collections.unmodifiableList(Arrays.asList("a", "b"));
try {
    readOnlyForSet.set(0, "z");
} catch (UnsupportedOperationException e) {
    System.out.println("不可变列表 set -> " + e.getClass().getSimpleName());
// => 不可变列表 set -> UnsupportedOperationException
}
```
<!-- /doctest -->

**空集合的 `add`**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionJob106.java#empty-list-add -->
```java
try {
    Collections.emptyList().add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("emptyList().add -> " + e.getClass().getSimpleName());
// => emptyList().add -> UnsupportedOperationException
}
```
<!-- /doctest -->

**定长列表：`set` 可用，`remove` 不行**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionJob106.java#fixed-size-list -->
```java
List<String> fixed = Arrays.asList("a", "b");
System.out.println("set 允许并返回旧值 -> " + fixed.set(0, "z"));
// => set 允许并返回旧值 -> a
System.out.println("修改后的列表 -> " + fixed);
// => 修改后的列表 -> [z, b]
try {
    fixed.remove(0);
} catch (UnsupportedOperationException e) {
    System.out.println("定长列表 remove -> " + e.getClass().getSimpleName());
// => 定长列表 remove -> UnsupportedOperationException
}
```
<!-- /doctest -->

**手工构造并抛出**

<!-- doctest java/lang/UnsupportedOperationException/UnsupportedOperationExceptionJob106.java#throw-and-catch -->
```java
try {
    throw new UnsupportedOperationException("当前实现不支持该操作");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.UnsupportedOperationException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 当前实现不支持该操作
}
```
<!-- /doctest -->

{{Members java.lang.UnsupportedOperationException}}

## 版本兼容性

{{Compat java.lang.UnsupportedOperationException}}

{{MemberCompat java.lang.UnsupportedOperationException}}

## 参见

- [`UnsupportedOperationException(...)`](constructors/) —— 四个构造器的用法与参数
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`IllegalArgumentException`](../IllegalArgumentException/index.md) —— 参数不合法时抛出
- [`IllegalStateException`](../IllegalStateException/index.md) —— 对象状态不允许操作时抛出
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`java.lang`](../index.md) —— 本包全部类型
