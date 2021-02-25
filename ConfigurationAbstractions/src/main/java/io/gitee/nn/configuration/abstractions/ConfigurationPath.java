package io.gitee.nn.configuration.abstractions;

import io.gitee.nn.system.ArgumentNullException;

import java.util.List;

public class ConfigurationPath {
    public static final String KeyDelimiter = ":";

    public static String Combine(String... pathSegments) {
        if (pathSegments == null) {
            throw new ArgumentNullException("pathSegments");
        }

        return String.join(KeyDelimiter, pathSegments);
    }

    public static String Combine(List<String> pathSegments)
    {
        if (pathSegments == null)
        {
            throw new ArgumentNullException("pathSegments");
        }
        return String.join(KeyDelimiter, pathSegments);
    }

    public static String GetSectionKey(String path)
    {
        if (path==null||path.isEmpty())
        {
            return path;
        }

        int lastDelimiterIndex = path.lastIndexOf(KeyDelimiter);
        return lastDelimiterIndex == -1 ? path : path.substring(lastDelimiterIndex + 1);
    }

    public static String GetParentPath(String path)
    {
        if (path==null||path.isEmpty())
        {
            return null;
        }

        int lastDelimiterIndex = path.lastIndexOf(KeyDelimiter);
        return lastDelimiterIndex == -1 ? null : path.substring(0, lastDelimiterIndex);
    }
}
