package io.gitee.nn.configuration.abstractions;

import io.gitee.nn.system.KeyValuePair;

import java.util.*;

public class ConfigurationRootExtensions {

    public static String GetDebugView(IConfigurationRoot root) {
        StringBuilder builder = new StringBuilder();

        RecurseChildren(root, builder, root.GetChildren(), "");

        return builder.toString();
    }

    private static void RecurseChildren(IConfigurationRoot root,
                                        StringBuilder stringBuilder,
                                        List<IConfigurationSection> children,
                                        String indent) {
        for (IConfigurationSection child : children) {
            KeyValuePair<String, IConfigurationProvider> valueAndProvider = GetValueAndProvider(root, child.getPath());

            if (valueAndProvider.getValue() != null) {
                stringBuilder
                        .append(indent)
                        .append(child.getKey())
                        .append('=')
                        .append(valueAndProvider.getKey())
                        .append(" (")
                        .append(valueAndProvider.getValue())
                        .append(")\n");
            } else {
                stringBuilder
                        .append(indent)
                        .append(child.getKey())
                        .append(":\n");
            }

            RecurseChildren(root, stringBuilder, child.GetChildren(), indent + "  ");
        }
    }


    private static KeyValuePair<String, IConfigurationProvider> GetValueAndProvider(
            IConfigurationRoot root,
            String key
    ) {
        Map<String, IConfigurationProvider> tmp = new HashMap<>();
        List<IConfigurationProvider> providers = root.getProviders();
        Collections.reverse(providers);
        for (IConfigurationProvider provider : providers) {
            List<String> value = new ArrayList<>();
            if (provider.TryGet(key, value)) {
                return new KeyValuePair<>(value.get(0), provider);
            }
        }

        return new KeyValuePair<>(null, null);
    }
}
