package com.example.examplemod;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = "hololiveplushies", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(Items.CARVED_PUMPKIN,
                    ResourceLocation.parse("hololiveplushies:nome_customizado"),
                    (stack, level, entity, seed) -> {
                        // Verifica se o item foi renomeado na bigorna
                        if (stack.has(DataComponents.CUSTOM_NAME)) {
                            // Extrai o nome, deixa tudo minúsculo e remove os espaços!
                            String name = stack.getHoverName().getString().toLowerCase().replace(" ", "");

                            switch (name) {
                                case "fubuplushie": case "fubukiplushie": return 1.0f;
                                case "mioplushie1": return 2.0f;
                                case "mioplushie2": return 3.0f;
                                case "okayuplushie1": return 4.0f;
                                case "okayuplushie2": return 5.0f;
                                case "koroplushie1": case "koroneplushie1": return 6.0f;
                                case "koroplushie2": case "koroneplushie2": return 7.0f;
                                case "koroplushie3": case "koroneplushie3": return 8.0f;
                                case "soraplushie1": return 9.0f;
                                case "soraplushie2": return 10.0f;
                                case "azkiplushie1": return 11.0f;
                                case "azkiplushie2": return 12.0f;
                                case "suiseiplushie1": return 13.0f;
                                case "suiseiplushie2": return 14.0f;
                                case "mikoplushie1": return 15.0f;
                                case "mikoplushie2": return 16.0f;
                                case "robocoplushie": return 17.0f;
                                case "melplushie": return 18.0f;
                                case "akiplushie": return 19.0f;
                                case "matsuriplushie": return 20.0f;
                                case "haatoplushie": return 21.0f;
                                case "haachamaplushie": return 22.0f;
                                case "aquaplushie": return 23.0f;
                                case "chocoplushie": return 24.0f;
                                case "ayameplushie": return 25.0f;
                                case "shionplushie1": return 26.0f;
                                case "shionplushie2": return 27.0f;
                                case "subaruplushie1": return 28.0f;
                                case "subaruplushie2": return 29.0f;
                                case "subaruplushie3": return 30.0f;
                                case "pekoplushie1": case "pekoraplushie1": return 31.0f;
                                case "pekoplushie2": case "pekoraplushie2": return 32.0f;
                                case "flareplushie1": return 33.0f;
                                case "flareplushie2": return 34.0f;
                                case "flareplushie3": return 35.0f;
                                case "noelplushie1": return 36.0f;
                                case "noelplushie2": return 37.0f;
                                case "marineplushie1": return 38.0f;
                                case "marineplushie2": return 39.0f;
                                case "marineplushie3": return 40.0f;
                                case "rushiaplushie1": return 41.0f;
                                case "rushiaplushie2": return 42.0f;
                                case "rushiaplushie3": return 43.0f;
                                case "cocoplushie1": return 44.0f;
                                case "cocoplushie2": return 45.0f;
                                case "cocoplushie3": return 46.0f;
                                case "kanataplushie": return 47.0f;
                                case "wataplushie": return 48.0f;
                                case "lunaplushie": return 49.0f;
                                case "towaplushie": return 50.0f;
                                case "aloeplushie": return 51.0f;
                                case "botanplushie1": return 52.0f;
                                case "botanplushie2": return 53.0f;
                                case "botanplushie3": return 54.0f;
                                case "lamyplushie1": return 55.0f;
                                case "lamyplushie2": return 56.0f;
                                case "neneplushie1": return 57.0f;
                                case "neneplushie2": return 58.0f;
                                case "polkaplushie": return 59.0f;
                                case "laplusplushie1": return 60.0f;
                                case "laplusplushie2": return 61.0f;
                                case "chloeplushie1": return 62.0f;
                                case "chloeplushie2": return 63.0f;
                                case "luiplushie1": return 64.0f;
                                case "luiplushie2": return 65.0f;
                                case "irohaplushie": return 66.0f;
                                case "koyoplushie": return 67.0f;
                                case "aoplushie1": return 68.0f;
                                case "aoplushie2": return 69.0f;
                                case "hajimeplushie1": return 70.0f;
                                case "kanadeplushie1": return 71.0f;
                                case "radenplushie1": return 72.0f;
                                case "radenplushie2": return 73.0f;
                                case "ririkaplushie1": return 74.0f;
                                case "ririkaplushie2": return 75.0f;
                                case "risuplushie": return 76.0f;
                                case "moonaplushie": return 77.0f;
                                case "iofiplushie": return 78.0f;
                                case "reineplushie": return 79.0f;
                                case "anyaplushie": return 80.0f;
                                case "ollieplushie": return 81.0f;
                                case "kaelaplushie1": return 82.0f;
                                case "koboplushie1": return 83.0f;
                                case "zetaplushie1": return 84.0f;
                                case "guraplushie1": return 85.0f;
                                case "guraplushie2": return 86.0f;
                                case "guraplushie3": return 87.0f;
                                case "ameplushie1": return 88.0f;
                                case "ameplushie2": return 89.0f;
                                case "kiaraplushie1": return 90.0f;
                                case "kiaraplushie2": return 91.0f;
                                case "kiaraplushie3": return 92.0f;
                                case "calliplushie1": return 93.0f;
                                case "calliplushie2": return 94.0f;
                                case "calliplushie3": return 95.0f;
                                case "inaplushie": return 96.0f;
                                case "sanaplushie": return 97.0f;
                                case "kroniiplushie1": return 98.0f;
                                case "kroniiplushie2": return 99.0f;
                                case "kroniiplushie3": return 100.0f;
                                case "kroniiplushie4": return 101.0f;
                                case "mumeiplushie1": return 102.0f;
                                case "mumeiplushie2": return 103.0f;
                                case "mumeiplushie3": return 104.0f;
                                case "faunaplushie": return 105.0f;
                                case "baeplushie1": return 106.0f;
                                case "baeplushie2": return 107.0f;
                                case "irysplushie": return 108.0f;
                                case "bibooplushie1": return 109.0f;
                                case "shioriplushie1": return 110.0f;
                                case "shioriplushie2": return 111.0f;
                                case "nerissaplushie1": return 112.0f;
                                case "nerissaplushie2": return 113.0f;
                                case "fuwawaplushie1": return 114.0f;
                                case "fuwawaplushie2": return 115.0f;
                                case "mococoplushie1": return 116.0f;
                                case "mococoplushie2": return 117.0f;
                                case "ceciplushie1": case "ceciliaplushie1": return 118.0f;
                                case "gigiplushie1": return 119.0f;
                                case "gigiplushie2": return 120.0f;
                                case "lizplushie1": case "elizabethplushie1": return 121.0f;
                                case "lizplushie2": case "elizabethplushie2": return 122.0f;
                                case "raoraplushie1": return 123.0f;
                                case "raoraplushie2": return 124.0f;
                            }
                        }
                        return 0.0f; // Mantém como abóbora normal se não achar o nome
                    });
        });
    }
}