# QA Portfolio

This repository showcases unit and integration tests written during Android development projects.

## 🛠 Tech Stack

- **Language:** Kotlin
- **Frameworks:** JUnit4, MockK, Kotlin Coroutines Test
- **Test types:** Unit tests, Integration tests

---

## 📁 Projects

### 1. Android Adv23b
`tests/android_adv23b/`

| File | Type | Description |
|------|------|-------------|
| `CardIntegrationTest.kt` | Integration | Validates card data integrity (names and ratings) |
| `RandomizerTest.kt` | Unit | Verifies randomizer always returns a different index |

### 2. NewsApp
`tests/newsapp/`

| File | Type | Description |
|------|------|-------------|
| `NewsViewModelTest.kt` | Unit | Tests ViewModel with mocked UseCase — covers success and error states |

**Highlights of NewsViewModelTest:**
- Uses **MockK** for mocking dependencies
- Tests **coroutine** behavior with `StandardTestDispatcher`
- Covers two scenarios: successful data load and error handling

---

## 📌 Test Examples

### Integration Test — Card Data Validation
```kotlin
@Test
fun testCardDataMatches() {
    val names = arrayOf("T-Rex", "Triceratops", ...)
    val ratings = arrayOf(5, 4, 5, 3, 4, 4)
    for (i in names.indices) {
        assertTrue(names[i].isNotEmpty())
        assertTrue(ratings[i] in 0..5)
    }
}
```

### Unit Test — ViewModel Error Handling
```kotlin
@Test
fun `loadNews при ошибке показывает сообщение`() = runTest {
    coEvery { useCase("technology") } throws Exception("Нет интернета")
    viewModel.loadNews("technology")
    advanceUntilIdle()
    assertEquals(true, viewModel.error.value?.contains("Нет интернета"))
}
```

---

*Tests written as part of Android development coursework.*
