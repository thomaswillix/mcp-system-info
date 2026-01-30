package com.thomaswillix.mcp.sysinfo.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;

@Service
public class SystemInfoService {

    @Tool(description = "Get memory information (free, total, used in MB)")
    public String getMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / 1024 / 1024;
        long totalMemory = runtime.totalMemory() / 1024 / 1024;
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory() / 1024 / 1024;

        return String.format(
                "Memory Info:\n- Free: %d MB\n- Used: %d MB\n- Total: %d MB\n- Max: %d MB",
                freeMemory, usedMemory, totalMemory, maxMemory
        );
    }

    @Tool(description = "Get CPU and system information")
    public String getCpuInfo() {
        OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
        int processors = osBean.getAvailableProcessors();
        String osName = System.getProperty("os.name");
        String osVersion = System.getProperty("os.version");
        String osArch = System.getProperty("os.arch");

        return String.format(
                "System Info:\n- OS: %s %s\n- Architecture: %s\n- Available Processors: %d",
                osName, osVersion, osArch, processors
        );
    }

    @Tool(description = "Get disk space information for a specific path")
    public String getDiskInfo(
            @ToolParam(description = "Path to check (e.g., C:\\ or /)") String path
    ) {
        java.io.File file = new java.io.File(path);
        long freeSpace = file.getFreeSpace() / 1024 / 1024 / 1024;
        long totalSpace = file.getTotalSpace() / 1024 / 1024 / 1024;
        long usableSpace = file.getUsableSpace() / 1024 / 1024 / 1024;

        return String.format(
                "Disk Info for '%s':\n- Free: %d GB\n- Total: %d GB\n- Usable: %d GB",
                path, freeSpace, totalSpace, usableSpace
        );
    }

    @Tool(description = "Get Java runtime information")
    public String getJavaInfo() {
        String javaVersion = System.getProperty("java.version");
        String javaVendor = System.getProperty("java.vendor");
        String javaHome = System.getProperty("java.home");

        return String.format(
                "Java Info:\n- Version: %s\n- Vendor: %s\n- Home: %s",
                javaVersion, javaVendor, javaHome
        );
    }
}
