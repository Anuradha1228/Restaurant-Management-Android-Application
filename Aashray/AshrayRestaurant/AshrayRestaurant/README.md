# Ashray Smart Restaurant Management System

A complete Android application for restaurant management with Customer, Chef, and Admin modules.

## Features

### Customer Module
- Login & Registration with role-based access
- Home screen with offers, discounts, and popular dishes
- Full menu with search, quantity controls, and special instructions
- Cart management and order placement
- Visual table booking (green=available, red=booked)
- Payment: Cash on Delivery + Online (Razorpay test mode)
- Detailed bill generation
- Feedback with rating system
- AI chatbot for food recommendations

### Chef Module
- Real-time order dashboard
- Order status management (Pending → Completed)
- Special instructions display
- Chat with admin
- FCM notifications to customers

### Admin Module
- Analytics dashboard (total orders, revenue)
- Menu CRUD operations
- Offers & discounts management
- Table availability control
- Customer feedback viewing
- Chef management (add/remove)
- Internal chat with chefs

## Tech Stack
- **Language**: Java
- **UI**: XML with Material Design 3
- **Backend**: Firebase (Auth, Firestore, Cloud Messaging, Storage)
- **Architecture**: MVC pattern
- **Image Loading**: Glide
- **Payments**: Razorpay (test mode)
- **Charts**: MPAndroidChart

## Setup Instructions

### 1. Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named "AshrayRestaurant"
3. Add an Android app with package name: `com.ashray.restaurant`
4. Download `google-services.json` and replace the placeholder in `app/` folder
5. Enable **Email/Password** authentication in Firebase Console → Authentication → Sign-in method
6. Create a **Firestore Database** in test mode

### 2. Firestore Collections
The app auto-creates documents, but you can pre-populate:
- `users` - User accounts with roles
- `menu` - Food items
- `orders` - Customer orders
- `tables` - Restaurant tables (add 10-12 tables with tableNumber, capacity, available fields)
- `offers` - Current offers/discounts
- `feedback` - Customer reviews
- `chats` - Chef-Admin messages

### 3. Sample Table Data
Add documents to `tables` collection:
```json
{ "tableNumber": 1, "capacity": 2, "available": true }
{ "tableNumber": 2, "capacity": 4, "available": true }
{ "tableNumber": 3, "capacity": 4, "available": false }
...
```

### 4. Sample Menu Data
Add documents to `menu` collection:
```json
{
  "name": "Butter Chicken",
  "description": "Creamy tomato-based curry with tender chicken",
  "price": 320,
  "imageUrl": "https://example.com/butter-chicken.jpg",
  "category": "Main Course",
  "popular": true
}
```

### 5. Razorpay (Optional)
- Sign up at [Razorpay Dashboard](https://dashboard.razorpay.com/)
- Use test mode API keys
- Replace in PaymentActivity if needed

### 6. FCM Setup (Optional)
- Enable Cloud Messaging in Firebase Console
- For production, implement server-side notification sending

### 7. Build & Run
1. Open project in Android Studio
2. Sync Gradle files
3. Connect Android device or start emulator (API 24+)
4. Run the app

## Project Structure
```
app/src/main/java/com/ashray/restaurant/
├── models/          # Data models (User, MenuItem, Order, etc.)
├── adapters/        # RecyclerView adapters
├── ui/
│   ├── auth/        # Login & Registration
│   ├── customer/    # Customer screens
│   ├── chef/        # Chef screens
│   └── admin/       # Admin screens
├── utils/           # CartManager, ChatbotEngine
└── services/        # FCM Service
```

## Color Theme
- Primary: #E64A19 (Deep Orange)
- Primary Dark: #BF360C
- Accent: #FF5722
- Available Table: #4CAF50 (Green)
- Booked Table: #F44336 (Red)

## Notes
- The app uses Firestore for real-time data sync
- Razorpay payment is in test/simulation mode
- The chatbot uses rule-based logic (can be upgraded to API-based AI)
- FCM notifications require server-side implementation for production
- All screens follow Material Design 3 guidelines
