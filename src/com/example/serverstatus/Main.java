package com.example.serverstatus;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class ServerStatusPlugin extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        getCommand("serverstatus").setExecutor(this);
        getCommand("checkserver").setExecutor(this);
    }

    @Override
    public void onDisable() {
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String cmd = command.getName().toLowerCase();

        if (cmd.equals("serverstatus")) {
            int online = Bukkit.getOnlinePlayers().size();
            int max = Bukkit.getMaxPlayers();
            sender.sendMessage(ChatColor.GREEN + "Sunucu AÇIK " + ChatColor.WHITE + online + "/" + max);
            return true;
        }

        if (cmd.equals("checkserver")) {
            if (args.length == 0) {
                sender.sendMessage(ChatColor.RED + "Kullanım: /checkserver <host> [port]");
                return true;
            }

            String host = args[0];
            int port = 25565;

            if (args.length >= 2) {
                try {
                    port = Integer.parseInt(args[1]);
                } catch (Exception ignored) {}
            }

            boolean up = isTcpOpen(host, port, 1000);

            if (up) {
                sender.sendMessage(ChatColor.GREEN + "Sunucu AÇIK: " + host + ":" + port);
            } else {
                sender.sendMessage(ChatColor.RED + "Sunucu KAPALI: " + host + ":" + port);
            }

            return true;
        }

        return false;
    }

    private boolean isTcpOpen(String host, int port, int timeoutMillis) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMillis);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
