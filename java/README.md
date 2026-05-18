# BNB Chain Java Runtime (No Scaffold)

该目录已去除自动生成骨架代码，改为可运行 Java 业务实现。

当前包含：
- `params/*`：链参数与分叉参数
- `node/BscNode`：节点生命周期
- `consensus/ParliaEngine`：基础共识时间校验
- `core/BlockHeader`、`core/BlockValidator`：区块头与校验逻辑
- `app/Main`：可直接运行的示例入口

说明：这是从骨架迁移到可运行实现的第一版主干，后续继续补齐完整 BSC 业务逻辑。
