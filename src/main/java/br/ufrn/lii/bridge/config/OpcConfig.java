package br.ufrn.lii.bridge.config;

import br.ufrn.lii.bridge.config.rda.ServerConnection;
import br.ufrn.lii.bridge.config.rda.Rda;
import br.ufrn.lii.bridge.config.rda.Server;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class OpcConfig {
    private ServerConnection serverConnection;
    private Rda rda;

    public ServerConnection getConnection() {
        return serverConnection;
    }

    public void setConnection(ServerConnection serverConnection) {
        this.serverConnection = serverConnection;
    }

    public Rda getRda() {
        return rda;
    }

    public void setRda(Rda rda) {
        this.rda = rda;
    }

    public Server getServerByGroupName(String groupName) {
        return rda.getServers().stream()
                .filter(server -> Objects.equals(server.getGroupName(), groupName))
                .findFirst().orElseThrow(() -> new RuntimeException("No server with the group name was found: "+ groupName));
    }

    public List<String> getRdaGroups(){
        return rda.getServers()
                .stream()
                .map(Server::getGroupName)
                .collect(Collectors.toList());
    }

}
