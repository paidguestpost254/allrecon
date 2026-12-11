package com.allrecon.utils

import android.content.Context

object ToolAccessManager {
    
    enum class ToolCategory {
        BASIC,
        ROOT_ONLY
    }
    
    data class Tool(
        val name: String,
        val category: ToolCategory,
        val description: String
    )
    
    val basicTools = listOf(
        Tool("WiFi Analyzer", ToolCategory.BASIC, "Scan nearby WiFi networks"),
        Tool("Network Scanner", ToolCategory.BASIC, "Scan network devices"),
        Tool("Port Scanner", ToolCategory.BASIC, "Check open ports"),
        Tool("DNS Lookup", ToolCategory.BASIC, "DNS information lookup"),
        Tool("Whois Lookup", ToolCategory.BASIC, "Domain WHOIS info"),
        Tool("Ping Tool", ToolCategory.BASIC, "Ping any host"),
        Tool("Traceroute", ToolCategory.BASIC, "Trace route to host")
    )
    
    val rootTools = listOf(
        Tool("Nmap", ToolCategory.ROOT_ONLY, "Network exploration tool"),
        Tool("Aircrack-ng", ToolCategory.ROOT_ONLY, "WiFi password cracker"),
        Tool("Hydra", ToolCategory.ROOT_ONLY, "Brute force login tool"),
        Tool("SQLMap", ToolCategory.ROOT_ONLY, "SQL injection tool"),
        Tool("Metasploit", ToolCategory.ROOT_ONLY, "Penetration framework"),
        Tool("Wireshark", ToolCategory.ROOT_ONLY, "Packet analyzer"),
        Tool("Netcat", ToolCategory.ROOT_ONLY, "Network utility"),
        Tool("John the Ripper", ToolCategory.ROOT_ONLY, "Password cracker")
    )
    
    fun getAvailableTools(context: Context): List<Tool> {
        val tools = mutableListOf<Tool>()
        tools.addAll(basicTools)
        
        if (RootChecker.isRooted()) {
            tools.addAll(rootTools)
        }
        
        return tools
    }
    
    fun canUseTool(context: Context, tool: Tool): Boolean {
        if (tool.category == ToolCategory.BASIC) return true
        return RootChecker.isRooted()
    }
}
