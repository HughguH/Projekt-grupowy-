# Produkty w Room

Koin udostępnia `ProductRepository` (poniżej `repository`) i `CreateProductUseCase` (poniżej `createProduct`). Wstrzyknij je do ViewModelu. Operacje zapisu uruchamiaj w korutynie, np. w `viewModelScope.launch`.

## Dodawanie

```kotlin
val product = Product(
    name = "Kiwi",
    calories = 61.0,
    protein = 1.1,
    fat = 0.5,
    carbohydrates = 14.7
)
val result = createProduct(product)
if (result is OperationResult.Success) {
    val saved = result.data
    // saved.id zawiera identyfikator nadany przez Room.
}
```

W przypadku `OperationResult.Failure` odczytaj `result.error`. Domyślną jednostką jest 100 g. Energia jest podana w kcal, a makroskładniki w gramach.

## Lista i wyszukiwanie

```kotlin
val products: Flow<List<Product>> = repository.getAllProducts()
val matches: Flow<List<Product>> = repository.searchProducts("kiw")
```

Obserwuj wybrany strumień w Compose przez `collectAsState(initialValue = emptyList())`. Room odświeża wyniki po każdym zapisie. Wyszukiwanie używa SQLite LIKE po fragmencie nazwy. Pusta fraza zwraca wszystkie produkty. Po zmianie frazy przełącz obserwację na nowy strumień.

## Edycja i usuwanie

Użyj produktu z listy lub wyniku dodawania. Metoda `copy` zachowuje ID.

```kotlin
repository.updateProduct(selected.copy(name = "Kiwi zielone"))
```

```kotlin
repository.deleteProduct(selected)
```

Edycja i usuwanie wywołują bezpośrednio repozytorium. Zadbaj o walidację zmian i obsługę wyjątków zapisu.

## Dane początkowe

Room wstawia 30 produktów z orientacyjnymi wartościami tylko przy tworzeniu bazy `calories.db`. Istniejąca baza pozostaje bez zmian, także gdy lista jest pusta.
