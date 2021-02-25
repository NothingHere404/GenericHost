package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.ServiceCollection;
import io.gitee.nn.dependencyinjection.ServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.ServiceProviderServiceExtensions;
import io.gitee.nn.dependencyinjection.abstractions.extensions.ServiceCollectionServiceExtensions;

import java.util.ArrayList;
import java.util.List;

public class ServiceCollectionExtensionsTests {
    public static void main(String[] args) {
        IServiceCollection descriptors = new ServiceCollection();
        ServiceCollectionServiceExtensions.AddTransient(descriptors, ServiceA.class);
        ServiceCollectionServiceExtensions.AddScoped(descriptors, ServiceB.class);
        ServiceCollectionServiceExtensions.AddSingleton(descriptors, IServiceC.class, ServiceC.class);

        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceD.class, ServiceD.class);
        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceE.class, ServiceE.class);
        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceF.class, ServiceF.class);

        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceG.class, ServiceG.class);
        ServiceCollectionServiceExtensions.AddTransient(descriptors, Logger.class);

        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceH.class, ServiceH1.class);
        ServiceCollectionServiceExtensions.AddTransient(descriptors, IServiceH.class, ServiceH2.class);

        ServiceProvider provider = ServiceCollectionContainerBuilderExtensions.BuildServiceProvider(descriptors);
        if (
                provider.GetService(ServiceA.class) == null ||
                        provider.GetService(ServiceB.class) == null ||
                        provider.GetService(IServiceC.class) == null ||
                        provider.GetService(IServiceF.class) == null ||
                        provider.GetService(IServiceF.class).getServiceE() == null ||
                        provider.GetService(IServiceF.class).getServiceE().getServiceD() == null ||
                        provider.GetService(Logger.class) == null
        ) {
            System.out.println(-1);
            return;
        }

        int hServices = 0;
        List<IServiceH> arrayList = ServiceProviderServiceExtensions.GetServices(provider, ArrayList.class,IServiceH.class);
        for (IServiceH h : arrayList) {
            hServices++;
            if (h == null) {
                System.out.println(-1);
                return;
            }
        }

        if (hServices != 2) {
            System.out.println(-1);
            return;
        }

        System.out.println(100);
    }

    public interface IServiceC {
    }

    public interface IServiceD {
    }

    public interface IServiceE {
        IServiceD getServiceD();
    }

    public interface IServiceF {
        IServiceE getServiceE();
    }

    public interface IServiceG {
    }

    public interface IServiceH {
    }

    public static class ServiceA {
    }

    public static class ServiceB {
    }

    public static class ServiceC implements IServiceC {
    }

    public static class ServiceD implements IServiceD {
    }

    public static class ServiceE implements IServiceE {
        private final IServiceD ServiceD;

        public ServiceE(IServiceD d) {
            ServiceD = d;
        }

        public IServiceD getServiceD() {
            return ServiceD;
        }
    }

    public static class ServiceF implements IServiceF {
        private final IServiceE ServiceE;

        public ServiceF(IServiceE e) {
            ServiceE = e;
        }

        public IServiceE getServiceE() {
            return ServiceE;
        }
    }

    public static class Logger<T> {
    }

    public static class ServiceG implements IServiceG {
    }

    public static class ServiceH1 implements IServiceH {
    }

    public static class ServiceH2 implements IServiceH {
    }
}
