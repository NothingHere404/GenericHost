package io.gitee.nn.dependencyinjection.servicelookup;

import java.util.HashMap;
import java.util.Map;

class CallSiteChain {
    private final Map<Class<?>, ChainItemInfo> _callSiteChain;

    public CallSiteChain() {
        _callSiteChain = new HashMap<>();
    }

    public void CheckCircularDependency(Class<?> serviceType) {
        if (_callSiteChain.containsKey(serviceType)) {
            throw new IllegalStateException(CreateCircularDependencyExceptionMessage(serviceType));
        }
    }

    public void Remove(Class<?> serviceType) {
        _callSiteChain.remove(serviceType);
    }

    public void Add(Class<?> serviceType) {
        Add(serviceType, null);
    }

    public void Add(Class<?> serviceType, Class<?> implementationType) {
        _callSiteChain.put(serviceType, new ChainItemInfo(_callSiteChain.size(), implementationType));
    }

    private String CreateCircularDependencyExceptionMessage(Class<?> type) {
        StringBuilder messageBuilder = new StringBuilder();
        messageBuilder.append(String.format("类型: {%s} 陷入了以来关系环中", type.getName()));
        messageBuilder.append("\n");

        AppendResolutionPath(messageBuilder, type);

        return messageBuilder.toString();
    }

    private void AppendResolutionPath(StringBuilder builder) {
        AppendResolutionPath(builder, null);
    }

    private void AppendResolutionPath(StringBuilder builder, Class<?> currentlyResolving) {
        _callSiteChain
                .entrySet()
                .parallelStream()
                .sorted((o1, o2) -> Integer.compare(o2.getValue().getOrder(), o1.getValue().getOrder()))
                .forEach(pair -> {
                    Class<?> serviceType = pair.getKey();
                    Class<?> implementationType = pair.getValue().getImplementationType();
                    if (implementationType == null || serviceType == implementationType) {
                        builder.append(serviceType.getName());
                    } else {
                        builder.append(String.format("{%s}({%s})",
                                serviceType.getName(),
                                implementationType.getName()));
                    }

                    builder.append(" -> ");
                });

        builder.append(currentlyResolving == null ? "" : currentlyResolving.getName());
    }

    private static class ChainItemInfo {
        private final int order;
        private final Class<?> implementationType;

        public ChainItemInfo(int order, Class<?> implementationType) {
            this.order = order;
            this.implementationType = implementationType;
        }

        public int getOrder() {
            return order;
        }

        public Class<?> getImplementationType() {
            return implementationType;
        }
    }
}
