package io.gitee.nn.system;

public class ArgumentNullException extends RuntimeException {
    public ArgumentNullException(String argumentName) {
        super("parameter [" + argumentName + "] cannot be null.");
    }
}
