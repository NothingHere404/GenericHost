# LearnHost

仿造dotnet 通用主机的项目 
## 实现功能

    - IoC容器
    - 基于构造函数的依赖注入(DI)
    - 根据获取实例函数入参自动匹配最佳构造函数
    - 通用配置接口IConfiguration
    - 通用托管服务接口IHostedService

## 托管服务原理
当主机启动时，获取容器集合中注册的所有 IHostedService 实例，并调用IHostedService.StartAsync启动服务