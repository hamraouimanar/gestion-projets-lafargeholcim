package com.example.gestionusine.blockchain;

import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.entity.Technicien;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BlockchainService {

    private final List<Block> blockchain =
            new ArrayList<>();

    public BlockchainService() {

        Block genesisBlock = new Block(
                0,
                LocalDateTime.now().toString(),
                "Genesis Block",
                "0",
                HashUtil.sha256("Genesis Block")
        );

        blockchain.add(genesisBlock);
    }

    public void addProjetBlock(Projet projet) {

        StringBuilder data = new StringBuilder();

        data.append("Projet : ")
                .append(projet.getNom())
                .append("\n");

        data.append("Techniciens : ");

        for (Technicien tech :
                projet.getTechniciens()) {

            data.append(tech.getNom())
                    .append(" | ");
        }

        data.append("\n");

        data.append("Tâches effectuées : ");

        for (Tache t :
                projet.getTaches()) {

            data.append(t.getTitre())
                    .append(" | ");
        }

        Block previousBlock =
                blockchain.get(blockchain.size() - 1);

        int newIndex = blockchain.size();

        String timestamp =
                LocalDateTime.now().toString();

        String previousHash =
                previousBlock.getHash();

        String hashData =
                newIndex +
                timestamp +
                data +
                previousHash;

        String newHash =
                HashUtil.sha256(hashData);

        Block newBlock = new Block(
                newIndex,
                timestamp,
                data.toString(),
                previousHash,
                newHash
        );

        blockchain.add(newBlock);
    }

    public List<Block> getBlockchain() {

        return blockchain;
    }
}