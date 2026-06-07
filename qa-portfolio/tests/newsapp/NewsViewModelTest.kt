package com.example.feature_news

import com.example.domain.model.Article
import com.example.domain.usecase.GetTopHeadlinesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NewsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var useCase: GetTopHeadlinesUseCase
    private lateinit var viewModel: NewsViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        useCase = mockk()
        viewModel = NewsViewModel(useCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadNews успешно загружает статьи`() = runTest {
        val fakeArticles = listOf(
            Article(
                id = 1,
                title = "Тестовый заголовок",
                description = "Описание",
                url = "https://test.com",
                imageUrl = null,
                publishedAt = "2024-01-01"
            )
        )
        coEvery { useCase("technology") } returns fakeArticles

        viewModel.loadNews("technology")
        advanceUntilIdle()

        assertEquals(fakeArticles, viewModel.articles.value)
        assertEquals(false, viewModel.isLoading.value)
        assertEquals(null, viewModel.error.value)
    }

    @Test
    fun `loadNews при ошибке показывает сообщение`() = runTest {
        coEvery { useCase("technology") } throws Exception("Нет интернета")

        viewModel.loadNews("technology")
        advanceUntilIdle()

        assertEquals(true, viewModel.error.value?.contains("Нет интернета"))
        assertEquals(false, viewModel.isLoading.value)
    }
}