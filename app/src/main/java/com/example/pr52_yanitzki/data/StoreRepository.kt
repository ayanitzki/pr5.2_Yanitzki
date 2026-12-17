package com.example.pr52_yanitzki.data

object StoreRepository {
    val stores = listOf(
        GroceryStore(
            id = 1,
            name = "ФрешМаркет",
            description = "Свежие фермерские овощи, фрукты, охлажденное мясо и молочная продукция напрямую от производителей.",
            address = "ул. Ленина, 42",
            workingHours = "08:00 – 23:00",
            averageCheck = "850 ₽",
            hasDelivery = true,
            phoneNumber = "+79991112233"
        ),
        GroceryStore(
            id = 2,
            name = "ЭкоЛавка",
            description = "Органические продукты без ГМО, ремесленный хлеб на закваске, фермерские сыры и товары для здорового питания.",
            address = "пр. Мира, 15",
            workingHours = "09:00 – 22:00",
            averageCheck = "1 400 ₽",
            hasDelivery = true,
            phoneNumber = "+79992223344"
        ),
        GroceryStore(
            id = 3,
            name = "Продукты у дома",
            description = "Базовые товары повседневного спроса, бакалея, напитки и бытовая химия по доступным ценам.",
            address = "ул. Садовая, 8",
            workingHours = "Круглосуточно",
            averageCheck = "520 ₽",
            hasDelivery = false,
            phoneNumber = "+79993334455"
        ),
        GroceryStore(
            id = 4,
            name = "Гурман Гастроном",
            description = "Деликатесы со всего мира, выдержанные сыры, свежие морепродукты и собственная кулинария.",
            address = "ул. Центральная, 101",
            workingHours = "10:00 – 22:00",
            averageCheck = "2 300 ₽",
            hasDelivery = true,
            phoneNumber = "+79994445566"
        )
    )

    fun getStoreById(id: Int): GroceryStore {
        return stores.find { it.id == id } ?: stores.first()
    }
}