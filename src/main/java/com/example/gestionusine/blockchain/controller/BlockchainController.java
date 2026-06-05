package com.example.gestionusine.blockchain.controller;

import com.example.gestionusine.blockchain.BlockchainService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BlockchainController {

    @Autowired
    private BlockchainService blockchainService;

    @GetMapping("/blockchain")
    public String blockchain(Model model) {

        model.addAttribute(
                "blocks",
                blockchainService.getBlockchain()
        );

        return "blockchain";
    }
    
}