package me.theuswq.simpleautobroadcast.commands;

import me.theuswq.simpleautobroadcast.SimpleAutoBroadcastPlugin;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Comando principal do plugin para gerenciar o sistema de broadcast
 * 
 * @author theuswq
 */
public class AutoBroadcastCommand implements CommandExecutor, TabCompleter {

    private final SimpleAutoBroadcastPlugin plugin;

    public AutoBroadcastCommand(SimpleAutoBroadcastPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelpMessage(sender);
            return true;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "reload":
                if (!sender.hasPermission("simpleautobroadcast.admin")) {
                    sender.sendMessage(ChatColor.RED + "Você não tem permissão para usar este comando!");
                    return true;
                }
                
                plugin.reloadPluginConfig();
                sender.sendMessage(ChatColor.GREEN + "Configuração do SimpleAutoBroadcast recarregada com sucesso!");
                return true;

            case "status":
                if (!sender.hasPermission("simpleautobroadcast.admin")) {
                    sender.sendMessage(ChatColor.RED + "Você não tem permissão para usar este comando!");
                    return true;
                }
                
                boolean enabled = plugin.getConfig().getBoolean("broadcast.enabled", true);
                boolean running = plugin.getBroadcastManager().isRunning();
                int interval = plugin.getConfig().getInt("broadcast.interval-seconds", 300);
                String mode = plugin.getConfig().getString("broadcast.mode", "SEQUENTIAL");
                int messageCount = plugin.getConfig().getStringList("broadcast.messages").size();
                
                sender.sendMessage(ChatColor.GOLD + "════════════════════════════════");
                sender.sendMessage(ChatColor.YELLOW + "Status do SimpleAutoBroadcast:");
                sender.sendMessage(ChatColor.GRAY + "Habilitado: " + (enabled ? ChatColor.GREEN + "Sim" : ChatColor.RED + "Não"));
                sender.sendMessage(ChatColor.GRAY + "Executando: " + (running ? ChatColor.GREEN + "Sim" : ChatColor.RED + "Não"));
                sender.sendMessage(ChatColor.GRAY + "Intervalo: " + ChatColor.AQUA + interval + " segundos");
                sender.sendMessage(ChatColor.GRAY + "Modo: " + ChatColor.AQUA + mode);
                sender.sendMessage(ChatColor.GRAY + "Mensagens: " + ChatColor.AQUA + messageCount);
                sender.sendMessage(ChatColor.GOLD + "════════════════════════════════");
                return true;

            default:
                sendHelpMessage(sender);
                return true;
        }
    }

    /**
     * Envia a mensagem de ajuda para o sender
     */
    private void sendHelpMessage(CommandSender sender) {
        sender.sendMessage(ChatColor.GOLD + "════════════════════════════════");
        sender.sendMessage(ChatColor.YELLOW + "SimpleAutoBroadcast - Comandos:");
        sender.sendMessage(ChatColor.GRAY + "/autobroadcast reload " + ChatColor.WHITE + "- Recarrega a configuração");
        sender.sendMessage(ChatColor.GRAY + "/autobroadcast status " + ChatColor.WHITE + "- Mostra o status do plugin");
        sender.sendMessage(ChatColor.GOLD + "════════════════════════════════");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            String input = args[0].toLowerCase();
            
            if (sender.hasPermission("simpleautobroadcast.admin")) {
                if ("reload".startsWith(input)) {
                    completions.add("reload");
                }
                if ("status".startsWith(input)) {
                    completions.add("status");
                }
            }
            
            return completions;
        }
        
        return new ArrayList<>();
    }
}

