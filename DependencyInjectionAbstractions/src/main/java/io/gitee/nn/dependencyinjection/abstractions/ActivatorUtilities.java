package io.gitee.nn.dependencyinjection.abstractions;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;

public class ActivatorUtilities {

    public static <T> T CreateInstance(
            IServiceProvider provider,
            Class<T> instanceType,
            Object[]... parameters
    ) {
        int bestLength = -1;
        boolean seenPreferred = false;

        ConstructorMatcher<T> bestMatcher = null;
        if (!Modifier.isAbstract(instanceType.getModifiers())) {
            for (Constructor<?> constructor : instanceType.getDeclaredConstructors()) {
                ConstructorMatcher<T> matcher = new ConstructorMatcher<T>((Constructor<T>) constructor);
                boolean isPreferred = constructor.getAnnotation(ActivatorUtilitiesConstructor.class) != null;
                int length = matcher.Match(parameters);
                if (isPreferred) {
                    if (seenPreferred) {
                        ThrowMultipleCtorsMarkedWithAttributeException();
                    }
                    if (length == -1) {
                        ThrowMarkedCtorDoesNotTakeAllProvidedArguments();
                    }
                }
                if (isPreferred || bestLength < length) {
                    bestLength = length;
                    bestMatcher = matcher;
                }
                seenPreferred |= isPreferred;
            }
        }
        if (bestLength == -1) {
            String message = "A suitable constructor for type '{instanceType}' could not be located. Ensure the type is concrete and all parameters of a public constructor are either registered as services or passed as arguments. Also ensure no extraneous arguments are provided.";
            throw new RuntimeException(message);
        }
        return bestMatcher.CreateInstance(provider);
    }

    public static <T> T GetServiceOrCreateInstance(
            IServiceProvider provider,
            Class<T> type
    ) {
        T object = provider.GetService(type);
        if (object == null) {
            object = CreateInstance(provider, type);
        }
        return object;
    }

    private static void ThrowMultipleCtorsMarkedWithAttributeException() {
        throw new RuntimeException("Multiple constructors were marked with ActivatorUtilitiesConstructorAttribute.");
    }

    private static void ThrowMarkedCtorDoesNotTakeAllProvidedArguments() {
        throw new RuntimeException("Constructor marked with ActivatorUtilitiesConstructorAttribute does not accept all given argument types.");
    }

    private static class ConstructorMatcher<T> {
        private final Constructor<T> _constructor;
        private final Parameter[] _parameters;
        private final Object[] _parameterValues;

        public ConstructorMatcher(Constructor<T> constructor) {
            _constructor = constructor;
            _parameters = _constructor.getParameters();
            _parameterValues = new Object[_parameters.length];
        }

        public int Match(Object[] givenParameters) {
            int applyIndexStart = 0;
            int applyExactLength = 0;
            for (int givenIndex = 0; givenIndex != givenParameters.length; givenIndex++) {
                Class<?> givenType = givenParameters[givenIndex].getClass();
                boolean givenMatched = false;

                for (int applyIndex = applyIndexStart; !givenMatched && applyIndex != _parameters.length; ++applyIndex) {
                    if (_parameterValues[applyIndex] == null &&
                            _parameters[applyIndex].getParameterizedType().getClass().isAssignableFrom(givenType)) {
                        givenMatched = true;
                        _parameterValues[applyIndex] = givenParameters[givenIndex];
                        if (applyIndexStart == applyIndex) {
                            applyIndexStart++;
                            if (applyIndex == givenIndex) {
                                applyExactLength = applyIndex;
                            }
                        }
                    }
                }

                if (!givenMatched) {
                    return -1;
                }
            }
            if (givenParameters.length == _parameters.length) {
                return applyExactLength + 1;
            }
            return applyExactLength;
        }

        public T CreateInstance(IServiceProvider provider) {
            for (int index = 0; index < _parameters.length; index++) {
                if (_parameterValues[index] == null) {
                    Object value = provider.GetService(_parameters[index].getType());
                    if (value == null) {
                        throw new RuntimeException("Unable to resolve service for type '" + _parameters[index].getType() + "' while attempting to activate '" + _constructor.getDeclaringClass() + "'.");
                    } else {
                        _parameterValues[index] = value;
                    }
                }
            }
            try {
                return _constructor.newInstance(_parameterValues);
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
