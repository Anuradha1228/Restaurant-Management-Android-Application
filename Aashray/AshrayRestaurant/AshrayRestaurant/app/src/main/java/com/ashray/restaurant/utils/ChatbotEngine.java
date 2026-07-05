package com.ashray.restaurant.utils;

import java.util.Random;

/**
 * Simple rule-based chatbot that recommends food items.
 * Can be extended with API integration for more advanced AI.
 */
public class ChatbotEngine {

    private static final String[] GREETINGS = {
        "Hello! Welcome to Ashray Restaurant. How can I help you today?",
        "Hi there! I'm your Ashray food assistant. What are you in the mood for?",
        "Welcome! Let me help you find the perfect meal."
    };

    private static final String[] SPICY_RECOMMENDATIONS = {
        "🌶️ If you love spicy food, try our Chicken Tikka Masala or Spicy Paneer Curry! Both are customer favorites.",
        "🔥 For spice lovers, I recommend our Andhra Chicken or Schezwan Noodles. They pack a punch!",
        "🌶️ Our Chef's Special Vindaloo is perfect for spice enthusiasts!"
    };

    private static final String[] BUDGET_RECOMMENDATIONS = {
        "💰 On a budget? Our Dal Tadka (₹120) and Jeera Rice combo is delicious and affordable!",
        "💰 Try our Veg Thali at just ₹150 - it comes with 3 curries, rice, roti, and dessert!",
        "💰 Our lunch specials start at ₹99. The Mini Meals are great value!"
    };

    private static final String[] POPULAR_RECOMMENDATIONS = {
        "⭐ Our most popular dishes are: Butter Chicken, Paneer Butter Masala, and Biryani!",
        "⭐ Customers love our Tandoori Platter and Hyderabadi Biryani. Highly recommended!",
        "⭐ The Chef's Special today is Lamb Rogan Josh - it's a must-try!"
    };

    private static final String[] DESSERT_RECOMMENDATIONS = {
        "🍰 For dessert, try our Gulab Jamun or Rasmalai. Both are heavenly!",
        "🍨 Our Kulfi Falooda is the perfect way to end your meal!",
        "🍮 The Chocolate Lava Cake is our newest addition and it's amazing!"
    };

    private static final String[] DEFAULT_RESPONSES = {
        "I can help you with food recommendations! Try asking about spicy dishes, budget meals, popular items, or desserts.",
        "Tell me what you're looking for - spicy food, something budget-friendly, our popular dishes, or sweet treats?",
        "I'm here to help! Ask me about our menu, recommendations, or today's specials."
    };

    private final Random random = new Random();

    /**
     * Process user message and return a response.
     */
    public String getResponse(String userMessage) {
        String msg = userMessage.toLowerCase().trim();

        if (msg.contains("hello") || msg.contains("hi") || msg.contains("hey") || msg.contains("start")) {
            return pick(GREETINGS);
        }
        if (msg.contains("spicy") || msg.contains("hot") || msg.contains("spice")) {
            return pick(SPICY_RECOMMENDATIONS);
        }
        if (msg.contains("budget") || msg.contains("cheap") || msg.contains("affordable") || msg.contains("value")) {
            return pick(BUDGET_RECOMMENDATIONS);
        }
        if (msg.contains("popular") || msg.contains("best") || msg.contains("recommend") || msg.contains("favorite")) {
            return pick(POPULAR_RECOMMENDATIONS);
        }
        if (msg.contains("dessert") || msg.contains("sweet") || msg.contains("cake") || msg.contains("ice cream")) {
            return pick(DESSERT_RECOMMENDATIONS);
        }
        if (msg.contains("veg")) {
            return "🥗 Our vegetarian favorites include Paneer Butter Masala, Dal Makhani, Veg Biryani, and Mushroom Do Pyaza!";
        }
        if (msg.contains("non-veg") || msg.contains("nonveg") || msg.contains("chicken") || msg.contains("mutton")) {
            return "🍗 For non-veg lovers: Butter Chicken, Tandoori Chicken, Mutton Biryani, and Fish Fry are amazing!";
        }
        if (msg.contains("drink") || msg.contains("beverage")) {
            return "🥤 We have Fresh Lime Soda, Mango Lassi, Masala Chai, and Cold Coffee. What sounds good?";
        }
        if (msg.contains("thank")) {
            return "You're welcome! Enjoy your meal at Ashray! 😊";
        }

        return pick(DEFAULT_RESPONSES);
    }

    private String pick(String[] options) {
        return options[random.nextInt(options.length)];
    }
}
