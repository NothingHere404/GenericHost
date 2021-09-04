//package io.gitee.nn.dependencyinjection.servicelookup;
//
//import io.gitee.nn.dependencyinjection.ServiceCollection;
//import io.gitee.nn.dependencyinjection.ServiceProvider;
//import io.gitee.nn.dependencyinjection.abstractions.ActivatorUtilities;
//import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
//import io.gitee.nn.dependencyinjection.abstractions.extensions.ServiceCollectionServiceExtensions;
//
//public class ActivatorUtilitiesTests {
//    public static void main(String[] args) {
//        IServiceCollection serviceCollection = ServiceCollectionServiceExtensions.withServices(new ServiceCollection())
//                .AddSingleton(ServiceC.class, ServiceC.class)
//                .toServiceCollection();
//        ServiceProvider provider = ServiceCollectionContainerBuilderExtensions.BuildServiceProvider(serviceCollection);
//
//        ServiceB serviceB = ActivatorUtilities.CreateInstance(provider, ServiceB.class);
//        ServiceD serviceD = ActivatorUtilities.GetServiceOrCreateInstance(provider, ServiceD.class);
//        int result;
//        if (serviceB == null || serviceD == null) {
//            result = -1;
//        } else {
//            result = 100;
//        }
//        System.out.println(result);
//    }
//
//    public static class ServiceB {
//    }
//
//    public static class ServiceC {
//    }
//
//    public static class ServiceD {
//        private final ServiceC serviceC;
//
//        public ServiceD(ServiceC serviceC) {
//            this.serviceC = serviceC;
//        }
//    }
//}
