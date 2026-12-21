---
title: checkMemberAccess()
compat: java.lang.SecurityManager#checkMemberAccess
---

# checkMemberAccess()

```java
public void checkMemberAccess(Class<?> type, int which)
```

## 描述

> **已废弃并已删除**：`SecurityManager` 已废弃，本成员随之废弃，且已在后续 JDK 中删除；此处仅保留供对照旧代码。

`SecurityManager` 的 **`checkMemberAccess(Class<?> type, int which)`** 检查调用线程是否有权通过反射访问某个类的成员；没有权限时抛出 `SecurityException`。默认策略允许访问 `PUBLIC` 成员，也允许访问与调用方由同一个类加载器加载的类；其他情况调用 `checkPermission`，传入 `RuntimePermission("accessDeclaredMembers")`。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要执行反射访问的类；不能为 <code>null</code>。</dd>
<dt><code>which</code></dt>
<dd>访问类型，取 <code>Member.PUBLIC</code> 或 <code>Member.DECLARED</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用方没有访问该类成员的权限 | `SecurityException` |
| `type` 为 `null` | `NullPointerException` |

默认实现判断是否拒绝 `DECLARED` 访问时，依赖「被检查的调用方位于栈深度 4」这一约定：如果直接调用时栈上没有足够的调用帧，或栈上第 4 层的类加载器与 `type` 的类加载器不同，就会要求 `RuntimePermission("accessDeclaredMembers")`。正因为这种栈深度假设既脆弱又无法由运行时强制，**覆写此方法时不能再调用 `super.checkMemberAccess`**；需要检查权限时直接调用 `checkPermission`。

## 示例

`PUBLIC` 放行、`DECLARED` 请求权限、`type` 为 `null` 抛异常：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkMemberAccess-basic -->
```java
SecurityManager memberSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => PUBLIC 成员默认放行，未请求权限
    }
};
memberSm.checkMemberAccess(String.class, Member.PUBLIC);
System.out.println("PUBLIC 成员默认放行，未请求权限");
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "accessDeclaredMembers")
memberSm.checkMemberAccess(String.class, Member.DECLARED);
try {
    memberSm.checkMemberAccess(null, Member.PUBLIC);
} catch (NullPointerException ex) {
    System.out.println("clazz 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => clazz 为 null -> java.lang.NullPointerException - class can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkMemberAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- `java.lang.reflect.Member.PUBLIC` 与 `java.lang.reflect.Member.DECLARED`：`which` 参数的两个取值
- [`SecurityManager`](../index.md)：这个类型的全部成员
