// @require-jdk 17
public class ModuleJob051Relations {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("addReads");
        Module unnamed = ModuleJob051Relations.class.getModule();
        Module base = Object.class.getModule();
        System.out.println("未命名模块 addReads 返回自身: " + (unnamed.addReads(base) == unnamed));
        System.out.println("调用后仍可读 java.base: " + unnamed.canRead(base));
        try {
            unnamed.addReads(null);
        } catch (NullPointerException e) {
            System.out.println("addReads(null): " + e.getClass().getSimpleName());
        }
        try {
            base.addReads(base);
        } catch (IllegalCallerException e) {
            System.out.println("非本模块调用 java.base.addReads: " + e.getClass().getSimpleName());
        }

        section("addExports");
        Module unnamed2 = ModuleJob051Relations.class.getModule();
        Module base2 = Object.class.getModule();
        System.out.println("未命名模块 addExports 是空操作并返回自身: "
                + (unnamed2.addExports("any.pkg", base2) == unnamed2));
        System.out.println("未命名模块已导出所有包: " + unnamed2.isExported("any.pkg"));
        try {
            unnamed2.addExports(null, base2);
        } catch (IllegalArgumentException e) {
            System.out.println("addExports(null, m): " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            unnamed2.addExports("any.pkg", null);
        } catch (NullPointerException e) {
            System.out.println("addExports(pn, null): " + e.getClass().getSimpleName());
        }
        try {
            base2.addExports("java.lang", unnamed2);
        } catch (IllegalCallerException e) {
            System.out.println("非本模块调用 java.base.addExports: " + e.getClass().getSimpleName());
        }

        section("addOpens");
        Module unnamed3 = ModuleJob051Relations.class.getModule();
        Module base3 = Object.class.getModule();
        System.out.println("未命名模块 addOpens 是空操作并返回自身: "
                + (unnamed3.addOpens("any.pkg", base3) == unnamed3));
        System.out.println("未命名模块已开放所有包: " + unnamed3.isOpen("any.pkg"));
        try {
            unnamed3.addOpens(null, base3);
        } catch (IllegalArgumentException e) {
            System.out.println("addOpens(null, m): " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            unnamed3.addOpens("any.pkg", null);
        } catch (NullPointerException e) {
            System.out.println("addOpens(pn, null): " + e.getClass().getSimpleName());
        }
        try {
            base3.addOpens("java.lang", unnamed3);
        } catch (IllegalCallerException e) {
            System.out.println("非本模块调用 java.base.addOpens: " + e.getClass().getSimpleName());
        }

        section("addUses");
        Module unnamed4 = ModuleJob051Relations.class.getModule();
        Module base4 = Object.class.getModule();
        System.out.println("未命名模块 addUses 是空操作并返回自身: "
                + (unnamed4.addUses(String.class) == unnamed4));
        System.out.println("未命名模块 canUse 恒为 true: " + unnamed4.canUse(String.class));
        try {
            unnamed4.addUses(null);
        } catch (NullPointerException e) {
            System.out.println("addUses(null): " + e.getClass().getSimpleName());
        }
        try {
            base4.addUses(String.class);
        } catch (IllegalCallerException e) {
            System.out.println("非本模块调用 java.base.addUses: " + e.getClass().getSimpleName());
        }
    }
}
