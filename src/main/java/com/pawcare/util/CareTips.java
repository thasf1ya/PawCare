
package com.pawcare.util;

import java.util.Random;

public class CareTips {

    private static final String[] TIPS = {

            "Keep fresh drinking water available throughout the day.",

            "Regular veterinary checkups help detect health problems early.",

            "Keep your pet's sleeping area clean and comfortable.",

            "Make time for safe play and enrichment every day.",

            "Keep harmful household chemicals away from curious paws.",

            "Ask your veterinarian about the right vaccination schedule.",

            "Regular grooming helps keep your pet comfortable.",

            "Provide a quiet and safe space for your pet to rest.",

            "Sudden changes in appetite or behavior may need veterinary attention.",

            "A little patience, attention and care can make a big difference."
    };

    public static String randomTip() {

        Random random = new Random();

        return TIPS[random.nextInt(TIPS.length)];
    }
}
