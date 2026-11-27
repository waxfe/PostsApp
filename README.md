# PostsApp

Android-приложение для просмотра публикаций с использованием [JSONPlaceholder](https://jsonplaceholder.typicode.com/).

## Возможности

- Загрузка и отображение списка публикаций.
- Просмотр подробной информации о выбранной публикации.
- Отображение индикатора загрузки.
- Обработка сетевых ошибок с понятными сообщениями.
- Возможность повторить запрос при возникновении ошибки.
- Сохранение позиции прокрутки списка при переходе между экранами.

## Технологии

- **Kotlin** — основной язык разработки.
- **Jetpack Compose** — создание пользовательского интерфейса.
- **MVVM** — архитектура приложения.
- **ViewModel и StateFlow** — управление состоянием интерфейса.
- **Kotlin Coroutines** — асинхронное выполнение запросов.
- **Retrofit** — взаимодействие с REST API.
- **Gson** — преобразование JSON в Kotlin-объекты.

## Архитектура проекта

```text
com.example.postsapp/
├── data/
│   ├── model/
│   │   └── Post.kt
│   ├── remote/
│   │   ├── PostApi.kt
│   │   └── RetrofitClient.kt
│   └── repository/
│       └── PostRepository.kt
├── presentation/
│   ├── screens/
│   │   ├── PostsScreen.kt
│   │   └── PostDetailScreen.kt
│   └── viewmodel/
│       ├── PostsUiState.kt
│       ├── PostsViewModel.kt
│       └── PostsViewModelFactory.kt
└── MainActivity.kt
```

## API

Для получения данных используется JSONPlaceholder:

- `GET /posts` — получение списка публикаций.
- `GET /posts/{id}` — получение публикации по ID.

## Запуск проекта

1. Склонировать репозиторий.
2. Открыть проект в Android Studio.
3. Дождаться завершения Gradle Sync.
4. Запустить приложение на эмуляторе или Android-устройстве.

Для работы приложения требуется подключение к интернету.

## APK

Готовый APK-файл доступен в разделе **Releases** репозитория.
