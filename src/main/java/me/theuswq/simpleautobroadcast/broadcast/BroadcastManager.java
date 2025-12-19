package me.theuswq.simpleautobroadcast.broadcast;

import me.theuswq.simpleautobroadcast.SimpleAutoBroadcastPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Gerenciador responsável por controlar o envio automático de mensagens
 * 
 * @author theuswq
 */
public class BroadcastManager {

    private final SimpleAutoBroadcastPlugin plugin;
    private BukkitTask broadcastTask;
    private int currentIndex = 0;
    private final Random random = new Random();

    public BroadcastManager(SimpleAutoBroadcastPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Inicia o sistema de broadcast
     */
    public void start() {
        stop(); // Garante que não há tasks duplicadas
        
        ConfigurationSection broadcastSection = plugin.getConfig().getConfigurationSection("broadcast");
        if (broadcastSection == null) {
            plugin.getLogger().warning("Seção 'broadcast' não encontrada no config.yml!");
            return;
        }

        if (!broadcastSection.getBoolean("enabled", true)) {
            plugin.getLogger().info("Broadcast está desabilitado no config.yml");
            return;
        }

        int interval = broadcastSection.getInt("interval-seconds", 300);
        List<String> messages = broadcastSection.getStringList("messages");

        if (messages.isEmpty()) {
            plugin.getLogger().warning("Nenhuma mensagem configurada no config.yml!");
            return;
        }

        // Converter ticks (20 ticks = 1 segundo)
        long intervalTicks = interval * 20L;

        // Criar task síncrona (requerido para operações do Bukkit)
        broadcastTask = Bukkit.getScheduler().runTaskTimer(plugin, this::sendBroadcast, intervalTicks, intervalTicks);

        plugin.getLogger().info("Sistema de broadcast iniciado! Intervalo: " + interval + " segundos");
    }

    /**
     * Para o sistema de broadcast
     */
    public void stop() {
        if (broadcastTask != null && !broadcastTask.isCancelled()) {
            broadcastTask.cancel();
            broadcastTask = null;
        }
    }

    /**
     * Recarrega a configuração e reinicia o sistema
     */
    public void reload() {
        stop();
        currentIndex = 0; // Resetar índice
        start();
    }

    /**
     * Envia a mensagem de broadcast para todos os jogadores online
     */
    private void sendBroadcast() {
        ConfigurationSection broadcastSection = plugin.getConfig().getConfigurationSection("broadcast");
        if (broadcastSection == null) {
            return;
        }

        List<String> messages = new ArrayList<>(broadcastSection.getStringList("messages"));
        if (messages.isEmpty()) {
            return;
        }

        String mode = broadcastSection.getString("mode", "SEQUENTIAL").toUpperCase();
        String message;

        // Selecionar mensagem baseado no modo
        if ("RANDOM".equals(mode)) {
            message = messages.get(random.nextInt(messages.size()));
        } else {
            // Modo SEQUENTIAL (padrão)
            message = messages.get(currentIndex);
            currentIndex = (currentIndex + 1) % messages.size();
        }

        // Enviar mensagem para todos os jogadores online
        String finalMessage = formatMessage(message);
        
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(finalMessage);
        }

        // Log no console (opcional, apenas para debug)
        if (plugin.getConfig().getBoolean("broadcast.log-to-console", false)) {
            plugin.getLogger().info("[Broadcast] " + ChatColor.stripColor(finalMessage));
        }
    }

    /**
     * Formata a mensagem aplicando cores e placeholders
     * 
     * @param message Mensagem original
     * @return Mensagem formatada
     */
    private String formatMessage(String message) {
        // Aplicar cores (&)
        message = ChatColor.translateAlternateColorCodes('&', message);
        
        // Substituir placeholders simples
        // {player} será substituído pelo nome do jogador (já feito individualmente)
        // Por enquanto, apenas aplicamos cores
        
        return message;
    }

    /**
     * Verifica se o sistema está ativo
     * 
     * @return true se está ativo
     */
    public boolean isRunning() {
        return broadcastTask != null && !broadcastTask.isCancelled();
    }
}

