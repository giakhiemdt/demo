package com.example.demo.config

import com.example.demo.entity.user.User
import com.example.demo.entity.user.UserDetail
import com.example.demo.entity.user.UserContact
import com.example.demo.entity.recipe.*
import com.example.demo.entity.order.*
import com.example.demo.entity.payment.*
import com.example.demo.enum.Role
import com.example.demo.enum.ItemType
import com.example.demo.enum.OrderStatus
import com.example.demo.enum.EffectType
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDate

@Configuration
class DataInitializer {

    @Bean
    fun initData(
        userRepository: com.example.demo.repository.user.UserRepository,
        recipeRepository: com.example.demo.repository.recipe.RecipeRepository,
        ingredientRepository: com.example.demo.repository.recipe.IngredientRepository,
        nutrientRepository: com.example.demo.repository.recipe.NutrientRepository,
        cookingMethodRepository: com.example.demo.repository.recipe.CookingMethodRepository,
        paymentMethodRepository: com.example.demo.repository.payment.PaymentMethodRepository,
        orderRepository: com.example.demo.repository.order.OrderRepository,
        passwordEncoder: PasswordEncoder
    ) = CommandLineRunner {

        // ====== USER ======
        val admin = User(
            username = "admin",
            email = "admin@example.com",
            password = passwordEncoder.encode("123456"),
            role = Role.ADMIN,
            verifyEmail = true
        )
        val userDetail = UserDetail(
            user = admin,
            firstName = "System",
            lastName = "Admin",
            birthDay = LocalDate.of(1990, 1, 1)
        )
        admin.userDetail = userDetail
        val userContact = UserContact(
            user = admin,
            fullname = "Admin Example",
            phone = "0123456789",
            address = "123 Main St",
            location = "Hanoi",
            isDefault = true
        )
        admin.userContact = userContact
        userRepository.save(admin)

        // ====== NUTRIENT ======
        val protein = Nutrient(name = "Protein", baseUnit = "g")
        val carb = Nutrient(name = "Carbohydrate", baseUnit = "g")
        val fat = Nutrient(name = "Fat", baseUnit = "g")
        nutrientRepository.saveAll(listOf(protein, carb, fat))

        // ====== INGREDIENT ======
        val chicken = Ingredient(name = "Chicken Breast", baseUnit = "g", baseQuantity = 100, basePrice = 20000)
        val rice = Ingredient(name = "Rice", baseUnit = "g", baseQuantity = 100, basePrice = 5000)
        val oil = Ingredient(name = "Olive Oil", baseUnit = "ml", baseQuantity = 10, basePrice = 1000)
        ingredientRepository.saveAll(listOf(chicken, rice, oil))

        // ====== COOKING METHOD ======
        val grill = CookingMethod(name = "Grill", description = "Grilled on charcoal", basePrice = 5000)
        val boil = CookingMethod(name = "Boil", description = "Boiled in water", basePrice = 2000)
        cookingMethodRepository.saveAll(listOf(grill, boil))

        // Cooking effect (example: boiling reduces vitamin loss)
        val effect = CookingEffect(method = boil, nutrient = protein, effectType = EffectType.DECREASE, value = 10)
        grill.effects.add(effect)
        cookingMethodRepository.saveAll(listOf(grill, boil))

        // ====== RECIPE ======
        val recipe = Recipe(
            name = "Grilled Chicken with Rice",
            description = "Healthy meal with grilled chicken and rice",
            isCustomizable = true,
            basePrice = 30000,
            baseCal = 500
        )
        recipeRepository.save(recipe)

        // ====== PAYMENT METHOD ======
        val cash = PaymentMethod(name = "Cash", description = "Pay with cash")
        val card = PaymentMethod(name = "Card", description = "Visa/MasterCard")
        paymentMethodRepository.saveAll(listOf(cash, card))

        // ====== ORDER ======
        val order = Order(
            user = admin,
            totalPrice = 30000,
            status = OrderStatus.PENDING
        )
        val orderItem = OrderItem(
            order = order,
            recipe = recipe,
            itemType = ItemType.MEAL,
            quantity = 1,
            recipeSnapshot = "{\"name\": \"Grilled Chicken with Rice\"}",
            lineTotalPrice = 30000,
            lineTotalCal = 500
        )
        order.orderItems.add(orderItem)
        orderRepository.save(order)

        println("✅ Sample data initialized!")
    }
}
