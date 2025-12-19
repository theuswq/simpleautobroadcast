package me.theuswq.simpleautobroadcast;

import me.theuswq.simpleautobroadcast.broadcast.BroadcastManager;
import me.theuswq.simpleautobroadcast.commands.AutoBroadcastCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * SimpleAutoBroadcast - Plugin profissional para envio automático de mensagens
 * 
 * @author theuswq
 * @version 1.0.0
 * @see <a href="https://github.com/theuswq/simpleautobroadcast">GitHub Repository</a>
 */
public class SimpleAutoBroadcastPlugin extends JavaPlugin {

    private BroadcastManager broadcastManager;

    @Override
    public void onEnable() {
        // Salvar config padrão se não existir
        saveDefaultConfig();
        
        // Inicializar o gerenciador de broadcasts
        broadcastManager = new BroadcastManager(this);
        
        // Registrar comando
        getCommand("autobroadcast").setExecutor(new AutoBroadcastCommand(this));
        
        // Iniciar o sistema de broadcast
        broadcastManager.start();
        
        getLogger().info("SimpleAutoBroadcast v" + getDescription().getVersion() + " foi ativado com sucesso!");
        getLogger().info("Desenvolvido por theuswq - https://github.com/theuswq/simpleautobroadcast");
    }

    @Override
    public void onDisable() {
        // Parar o sistema de broadcast
        if (broadcastManager != null) {
            broadcastManager.stop();
        }
        
        getLogger().info("SimpleAutoBroadcast foi desativado.");
    }

    /**
     * Recarrega a configuração do plugin
     */
    public void reloadPluginConfig() {
        reloadConfig();
        broadcastManager.reload();
        getLogger().info("Configuração recarregada com sucesso!");
    }

    /**
     * Retorna a instância do BroadcastManager
     * 
     * @return BroadcastManager
     */
    public BroadcastManager getBroadcastManager() {
        return broadcastManager;
    }
}

