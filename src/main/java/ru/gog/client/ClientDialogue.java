package ru.gog.client;

import net.minecraft.client.Minecraft;

public final class ClientDialogue {
    private ClientDialogue() {}

    public static void open(String name, String dialogue) {
        Minecraft.getInstance().setScreen(new DialogueScreen(name, dialogue));
    }
}
