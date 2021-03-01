package io.gitee.nn.dependencyinjection;

public class ServiceProviderOptions {
    public static final ServiceProviderOptions Default = new ServiceProviderOptions();
    private boolean validateScopes;
    private boolean ValidateOnBuild;

    public boolean isValidateScopes() {
        return validateScopes;
    }

    public void setValidateScopes(boolean validateScopes) {
        this.validateScopes = validateScopes;
    }

    public boolean isValidateOnBuild() {
        return ValidateOnBuild;
    }

    public void setValidateOnBuild(boolean validateOnBuild) {
        ValidateOnBuild = validateOnBuild;
    }
}
