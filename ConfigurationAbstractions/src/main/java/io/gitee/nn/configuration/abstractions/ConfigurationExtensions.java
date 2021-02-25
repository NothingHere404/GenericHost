package io.gitee.nn.configuration.abstractions;

import io.gitee.nn.system.ArgumentNullException;
import io.gitee.nn.system.KeyValuePair;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConfigurationExtensions {
    public static <TSource extends IConfigurationSource> IConfigurationBuilder Add(IConfigurationBuilder builder, Consumer<TSource> configureSource, Class<TSource> sourceType) {
        TSource source = null;
        try {
            source = sourceType.getDeclaredConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        configureSource.accept(source);
        return builder.Add(source);
    }

    public static String GetConnectionString(IConfiguration configuration, String name) {
        if (configuration != null) {
            IConfigurationSection section = configuration.GetSection("ConnectionStrings");
            if (section != null) {
                return section.get(name);
            }
        }
        return null;
    }

    public static List<KeyValuePair<String, String>> AsEnumerable(IConfiguration configuration) {
        return AsEnumerable(configuration, false);
    }

    public static List<KeyValuePair<String, String>> AsEnumerable(IConfiguration configuration, boolean makePathsRelative) {
        // todo 实现Configuration to List
        return new ArrayList<>();
    }

    public static boolean Exists(IConfigurationSection section) {
        if (section == null) {
            return false;
        }
        return section.getValue() != null || !section.GetChildren().isEmpty();
    }

    public static IConfigurationSection GetRequiredSection(IConfiguration configuration, String key) {
        if (configuration == null) {
            throw new ArgumentNullException("configuration");
        }

        IConfigurationSection section = configuration.GetSection(key);
        if (ConfigurationExtensions.Exists(section)) {
            return section;
        }

        throw new IllegalStateException("InvalidSectionName: " + key);
    }
}
