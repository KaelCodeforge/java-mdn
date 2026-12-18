// @require-jdk 17
import java.lang.module.Configuration;
import java.lang.module.ModuleFinder;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ModuleLayerTour {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("class-overview");
        ModuleLayer boot = ModuleLayer.boot();
        ModuleLayer empty = ModuleLayer.empty();
        System.out.println("boot 层就是 ModuleLayer.boot(): " + (boot == ModuleLayer.boot()));
        System.out.println("java.base 在 boot 层里: " + boot.findModule("java.base").isPresent());
        System.out.println("boot 层的父层是空层: " + (boot.parents().get(0) == empty));
        System.out.println("空层里没有模块: " + empty.modules().isEmpty());

        section("boot");
        ModuleLayer bootLayer = ModuleLayer.boot();
        System.out.println("重复调用得到同一对象: " + (bootLayer == ModuleLayer.boot()));
        System.out.println("包含 java.base: " + bootLayer.findModule("java.base").isPresent());
        System.out.println("父层是空层: " + (bootLayer.parents().get(0) == ModuleLayer.empty()));

        section("configuration");
        ModuleLayer bootConfigLayer = ModuleLayer.boot();
        System.out.println("boot 的配置重复获取不变: " + (bootConfigLayer.configuration() == bootConfigLayer.configuration()));
        System.out.println("配置里有 java.base: " + bootConfigLayer.configuration().findModule("java.base").isPresent());
        Configuration cf = bootConfigLayer.configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer layer = bootConfigLayer.defineModulesWithOneLoader(cf, ClassLoader.getSystemClassLoader());
        System.out.println("新层的 configuration() 就是创建时的配置: " + (layer.configuration() == cf));

        section("Controller-basic");
        Configuration controllerCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer.Controller controller = ModuleLayer.defineModulesWithOneLoader(
                controllerCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
        ModuleLayer controlledLayer = controller.layer();
        Module jcmd = controlledLayer.findModule("jdk.jcmd").get();
        Module logging = ModuleLayer.boot().findModule("java.logging").get();
        System.out.println("controller.layer() 含 jdk.jcmd: " + controlledLayer.findModule("jdk.jcmd").isPresent());
        System.out.println("jdk.jcmd 读 java.logging（前）: " + jcmd.canRead(logging));

        section("Controller-addReads-addExports-addOpens");
        Configuration controllerCf2 = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer.Controller controller2 = ModuleLayer.defineModulesWithOneLoader(
                controllerCf2, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
        Module jcmd2 = controller2.layer().findModule("jdk.jcmd").get();
        Module logging2 = ModuleLayer.boot().findModule("java.logging").get();
        System.out.println("addReads 返回 controller 自身: " + (controller2.addReads(jcmd2, logging2) == controller2));
        System.out.println("jdk.jcmd 读 java.logging（后）: " + jcmd2.canRead(logging2));
        System.out.println("sun.tools.common 已导出（前）: " + jcmd2.isExported("sun.tools.common"));
        controller2.addExports(jcmd2, "sun.tools.common", logging2);
        System.out.println("导出给 java.logging（后）: " + jcmd2.isExported("sun.tools.common", logging2));
        System.out.println("开放给 java.logging（前）: " + jcmd2.isOpen("sun.tools.common", logging2));
        controller2.addOpens(jcmd2, "sun.tools.common", logging2);
        System.out.println("开放给 java.logging（后）: " + jcmd2.isOpen("sun.tools.common", logging2));

        section("defineModules-instance");
        List<String> mapped = new ArrayList<>();
        Configuration defineCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ClassLoader custom = new URLClassLoader(new URL[0], ClassLoader.getSystemClassLoader());
        ModuleLayer defineLayer = ModuleLayer.boot().defineModules(defineCf, name -> {
            mapped.add(name);
            return custom;
        });
        System.out.println("映射函数收到模块名: " + mapped.contains("jdk.jcmd"));
        System.out.println("模块使用的是自定义加载器: " + (defineLayer.findLoader("jdk.jcmd") == custom));
        System.out.println("父层是 boot: " + (defineLayer.parents().get(0) == ModuleLayer.boot()));

        section("defineModules-static");
        Configuration staticCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ClassLoader custom2 = new URLClassLoader(new URL[0], ClassLoader.getSystemClassLoader());
        ModuleLayer.Controller defineController = ModuleLayer.defineModules(
                staticCf, List.of(ModuleLayer.boot()), name -> custom2);
        System.out.println("静态重载返回 Controller: " + (defineController.layer().findLoader("jdk.jcmd") == custom2));
        try {
            ModuleLayer.defineModules(staticCf, List.of(ModuleLayer.boot()), name -> null);
        } catch (LayerInstantiationException e) {
            System.out.println("映射返回 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("defineModulesWithOneLoader-instance");
        Configuration oneCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd", "jdk.internal.vm.ci"));
        ModuleLayer oneLayer = ModuleLayer.boot().defineModulesWithOneLoader(oneCf, ClassLoader.getSystemClassLoader());
        System.out.println("层内模块: " + oneLayer.modules().stream().map(Module::getName).sorted().toList());
        System.out.println("所有模块共用一个加载器: " + (oneLayer.findLoader("jdk.jcmd") == oneLayer.findLoader("jdk.internal.vm.ci")));
        System.out.println("加载器父级是系统加载器: " + (oneLayer.findLoader("jdk.jcmd").getParent() == ClassLoader.getSystemClassLoader()));

        section("defineModulesWithOneLoader-static");
        Configuration oneStaticCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer.Controller oneController = ModuleLayer.defineModulesWithOneLoader(
                oneStaticCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
        System.out.println("静态重载返回 Controller: " + (oneController.layer().findModule("jdk.jcmd").isPresent()));
        try {
            ModuleLayer.empty().defineModulesWithOneLoader(oneStaticCf, null);
        } catch (IllegalArgumentException e) {
            System.out.println("父配置不匹配: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("defineModulesWithManyLoaders-instance");
        Configuration manyCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd", "jdk.internal.vm.ci"));
        ModuleLayer manyLayer = ModuleLayer.boot().defineModulesWithManyLoaders(manyCf, ClassLoader.getSystemClassLoader());
        System.out.println("层内模块: " + manyLayer.modules().stream().map(Module::getName).sorted().toList());
        System.out.println("每个模块各自的加载器: " + (manyLayer.findLoader("jdk.jcmd") != manyLayer.findLoader("jdk.internal.vm.ci")));
        System.out.println("加载器父级是系统加载器: " + (manyLayer.findLoader("jdk.jcmd").getParent() == ClassLoader.getSystemClassLoader()));

        section("defineModulesWithManyLoaders-static");
        Configuration manyStaticCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer.Controller manyController = ModuleLayer.defineModulesWithManyLoaders(
                manyStaticCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
        System.out.println("静态重载返回 Controller: " + (manyController.layer().findModule("jdk.jcmd").isPresent()));
        try {
            ModuleLayer.empty().defineModulesWithManyLoaders(manyStaticCf, null);
        } catch (IllegalArgumentException e) {
            System.out.println("父配置不匹配: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("empty");
        ModuleLayer emptyLayer = ModuleLayer.empty();
        System.out.println("没有模块: " + emptyLayer.modules().isEmpty());
        System.out.println("没有父层: " + emptyLayer.parents().isEmpty());
        System.out.println("是单例: " + (emptyLayer == ModuleLayer.empty()));
        System.out.println("findModule 恒为空: " + emptyLayer.findModule("java.base").isEmpty());
        System.out.println("toString 是空串: [" + emptyLayer.toString() + "]");

        section("findLoader");
        System.out.println("java.base 由引导加载器加载，表示为: " + ModuleLayer.boot().findLoader("java.base"));
        Configuration findLoaderCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer findLoaderLayer = ModuleLayer.boot().defineModulesWithOneLoader(
                findLoaderCf, ClassLoader.getSystemClassLoader());
        ClassLoader moduleLoader = findLoaderLayer.findLoader("jdk.jcmd");
        System.out.println("本层模块的加载器非空: " + (moduleLoader != null) + "，父级是系统加载器: " + (moduleLoader.getParent() == ClassLoader.getSystemClassLoader()));
        System.out.println("父层的 java.base 也能找到（返回 null）: " + findLoaderLayer.findLoader("java.base"));
        try {
            findLoaderLayer.findLoader("no.such.module");
        } catch (IllegalArgumentException e) {
            System.out.println("本层和父层都没有: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        try {
            ModuleLayer.empty().findLoader("java.base");
        } catch (IllegalArgumentException e) {
            System.out.println("空层没有父层可找: " + e.getMessage());
        }

        section("findModule");
        ModuleLayer findBoot = ModuleLayer.boot();
        Module base = findBoot.findModule("java.base").get();
        System.out.println("找到 java.base: " + base.getName() + "，属于 boot 层: " + (base.getLayer() == findBoot));
        System.out.println("找不到时返回空 Optional: " + findBoot.findModule("no.such.module"));
        Configuration findModuleCf = findBoot.configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer findModuleLayer = findBoot.defineModulesWithOneLoader(findModuleCf, ClassLoader.getSystemClassLoader());
        Module foundJcmd = findModuleLayer.findModule("jdk.jcmd").get();
        System.out.println("本层的模块: " + foundJcmd.getName() + "，属于新层: " + (foundJcmd.getLayer() == findModuleLayer));
        System.out.println("父层的模块也能找到: " + (findModuleLayer.findModule("java.base").get().getLayer() == findBoot));
        System.out.println("boot 层找不到子层的模块: " + findBoot.findModule("jdk.jcmd"));

        section("modules");
        ModuleLayer emptyModules = ModuleLayer.empty();
        System.out.println("空层的模块数: " + emptyModules.modules().size());
        ModuleLayer bootModules = ModuleLayer.boot();
        System.out.println("boot 层含 java.base: " + bootModules.modules().stream().map(Module::getName).anyMatch("java.base"::equals));
        Configuration modulesCf = bootModules.configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer modulesLayer = bootModules.defineModulesWithOneLoader(modulesCf, ClassLoader.getSystemClassLoader());
        System.out.println("新层的模块: " + modulesLayer.modules().stream().map(Module::getName).sorted().toList());
        try {
            modulesLayer.modules().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("返回集合不可修改: " + e.getClass().getSimpleName());
        }

        section("parents");
        ModuleLayer emptyParents = ModuleLayer.empty();
        System.out.println("空层的父层数: " + emptyParents.parents().size());
        ModuleLayer bootParents = ModuleLayer.boot();
        System.out.println("boot 层的父层是空层: " + (bootParents.parents().get(0) == emptyParents));
        Configuration parentsCf = bootParents.configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer parentsLayer = bootParents.defineModulesWithOneLoader(parentsCf, ClassLoader.getSystemClassLoader());
        System.out.println("新层只有 boot 一个父层: " + (parentsLayer.parents().size() == 1 && parentsLayer.parents().get(0) == bootParents));
        try {
            parentsLayer.parents().add(bootParents);
        } catch (UnsupportedOperationException e) {
            System.out.println("返回列表不可修改: " + e.getClass().getSimpleName());
        }

        section("toString");
        ModuleLayer emptyToString = ModuleLayer.empty();
        System.out.println("空层: [" + emptyToString.toString() + "]");
        Configuration toStringCf = ModuleLayer.boot().configuration()
                .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
        ModuleLayer singleLayer = ModuleLayer.boot().defineModulesWithOneLoader(toStringCf, ClassLoader.getSystemClassLoader());
        System.out.println("单模块层: " + singleLayer.toString());
        System.out.println("boot 层的描述包含 java.base: " + ModuleLayer.boot().toString().contains("java.base"));
    }
}
