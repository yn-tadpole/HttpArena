FROM eclipse-temurin:25-jre

WORKDIR /app

COPY /data /app/data

COPY build/libs/*.jar app.jar

EXPOSE 8080
EXPOSE 8443

#ENTRYPOINT ["java", "-jar", "app.jar"]


#CMD exec java $JAVA_OPTIONS \
#    --enable-native-access=ALL-UNNAMED \
#    -XX:MaxRAMPercentage=80.0 \
#    -Dfile.encoding=UTF-8 \
#    -jar app.jar


ENTRYPOINT ["java", \
    "--enable-native-access=ALL-UNNAMED", \
    "-server", \
    "-XX:MaxRAMPercentage=80.0", \
    "-Dfile.encoding=UTF-8", \
    "-jar", "app.jar"]

# 经测试，下面的参数，基本没有什么实际效果
# ========== 参数详细说明 ==========
#
# 【Native Access (JDK 21+ 必需)】
# --enable-native-access=ALL-UNNAMED     : 授权Netty等框架调用native方法，避免警告。未来JDK版本会强制要求
#
# 【GC 配置 - 分代ZGC (JDK 21+ 最佳选择)】
# -XX:+UseZGC                      : 启用ZGC垃圾回收器，亚毫秒级停顿，适合高并发低延迟场景
# -XX:ConcGCThreads=$(nproc)       : 并发GC线程数，使用所有CPU核心并行处理GC任务
# -XX:ParallelGCThreads=$(nproc)   : 并行GC线程数，STW阶段使用的线程数，与CPU核心数一致
#
# 【内存配置】
# -XX:MaxRAMPercentage=80.0        : JVM最大堆内存占容器可用内存的75%，为元空间、线程栈、直接内存保留25%
# -XX:InitialRAMPercentage=50.0    : JVM初始堆内存占容器可用内存的50%，减少启动时内存申请开销
# -XX:+AlwaysPreTouch              : 启动时让操作系统物理提交所有堆内存，避免运行时缺页中断，降低延迟抖动
#
# 【JIT 编译器优化】
# -XX:+TieredCompilation           : 启用分层编译，混合解释器、C1、C2编译器，平衡启动速度和峰值性能
# -XX:ReservedCodeCacheSize=512M   : JIT编译后的机器码缓存大小512MB，避免大应用代码缓存溢出
# -XX:+UseStringDeduplication      : 字符串去重，检测并消除堆中重复字符串内容，节省内存（G1/ZGC适用）
#
# 【故障诊断与恢复】
# -XX:+ExitOnOutOfMemoryError      : 发生OOM时直接退出JVM（退出码2），便于容器编排系统自动重启
# -XX:HeapDumpPath=/var/log/heapdump.hprof : OOM时堆转储文件路径，便于事后内存分析
#
# 【Netty 网络层优化】
# -Dio.netty.leakDetectionLevel=disabled     : 关闭内存泄漏检测（生产环境），消除运行时开销
# -Dio.netty.allocator.type=pooled           : 使用池化ByteBuf分配器，减少内存分配和GC压力
# -Dio.netty.iouring.enabled=true            : 启用io_uring（Linux 5.1+），高性能异步IO，比epoll更高效
# -Dio.netty.buffer.checkBounds=false        : 关闭缓冲区边界检查，减少每次读写操作的开销（生产环境）
# -Dio.netty.buffer.checkAccessible=false    : 关闭缓冲区可访问性检查，进一步提升性能（需充分测试）
#
# 【Vert.x 框架优化】
# -Dvertx.disableMetrics=true                : 关闭内部指标收集，减少性能开销和内存占用
# -Dvertx.disableWebsockets=true             : 禁用WebSocket，降低内存占用（如不需要WebSocket功能）
# -Dvertx.flashPolicyHandler=false           : 禁用Flash策略处理器（Flash已淘汰），减少无意义资源消耗
# -Dvertx.threadChecks=false                 : 关闭线程检查（生产环境），消除运行时线程安全检查开销
# -Dvertx.disableContextTimings=true         : 禁用上下文计时，避免不必要的耗时统计
# -Dvertx.disableTCCL=true                   : 禁用线程上下文类加载器检查，减少类加载器查找开销
# -Dvertx.cacheImmutableHttpResponseHeaders=true : 缓存不可变HTTP响应头，提升响应构建性能
# -Dvertx.disableHttpHeadersValidation=true  : 禁用HTTP头验证（生产环境信任内部流量），降低解析开销
# -Dvertx.preferNativeTransport=true         : 优先使用Netty原生传输（epoll/io_uring），比NIO性能更高
#
# 【网络与系统配置】
# -Djava.net.preferIPv4Stack=true            : 优先使用IPv4，避免IPv6双栈查找延迟
# -Dfile.encoding=UTF-8                      : 统一文件编码为UTF-8，避免字符集转换开销
# -Djava.lang.Integer.IntegerCache.high=10000 : 扩展Integer缓存池到10000，减少高频数值自动装箱对象创建
#
# 【应用启动】
# -jar app.jar                               : 启动Spring Boot/Vert.x等Java应用