# Быстрый старт: Sparky для Apache NetBeans

Sparky — инженерный ассистент и инструмент планирования задач, встроенный в среду разработки Apache NetBeans. Репозиторий проекта доступен на [GitHub](https://github.com/alexCRAZY74/Sparky).

---

## 1. Требования к среде и JavaFX

Для работы интерфейса плагина (встроенный браузер ментальной карты и чата) требуется среда исполнения Java с полноценной поддержкой **JavaFX (OpenJFX)**.

* **Рекомендуемая сборка:** **BellSoft Liberica JDK 21 (пакет Full)**. Стандартные сборки OpenJDK или Oracle JDK без JavaFX вызовут ошибку `ClassNotFoundException: javafx.*` при открытии окон плагина.
* **Среда разработки:** Apache NetBeans 21 или новее.
* **Конфигурация:** Убедитесь, что NetBeans запущен именно под этой JDK (параметр `jdkhome` в `etc/netbeans.conf`).

---

## 2. Установка плагина

1. Скачайте бинарный пакет плагина `*.nbm` из раздела [Releases](https://github.com/alexCRAZY74/Sparky/releases).
2. В главном меню NetBeans откройте: **Tools → Plugins → вкладка Downloaded**.
3. Нажмите кнопку **Add Plugins...**, выберите скачанный `.nbm` файл и подтвердите установку (**Install**).
4. Перезапустите IDE при необходимости.

---

## 3. Настройка ИИ-провайдера

Файл конфигурации открывается в один клик через главное меню: **Window → Sparky → Настройки** (при отсутствии плагин создаёт его автоматически в `config/crazy_sparky/settings.json`).

Минимальная конфигурация для старта:

```json
{
  "language": "ru",
  "defaultCompany": {
    "ai-models": {
      "gemini-flash-latest": {
        "default": true,
        "title": "Gemini Flash Latest (3.8)",
        "group": "latest",
        "provider": "gemini"
      },
      "gemini-flash-lite-latest": {
        "title": "Gemini Flash Lite Latest",
        "group": "latest",
        "provider": "gemini"
      },
      "gemini-3.8-flash": {
        "title": "Gemini 3.8 Flash",
        "group": "gemini-flash",
        "provider": "gemini"
      },
      "gemini-3.7-flash": {
        "title": "Gemini 3.7 Flash",
        "group": "gemini-flash",
        "provider": "gemini"
      },
      "gemini-3.6-flash": {
        "title": "Gemini 3.6 Flash",
        "group": "gemini-flash",
        "provider": "gemini"
      },
      "gemini-3.5-flash": {
        "title": "Gemini 3.5 Flash",
        "group": "gemini-flash",
        "provider": "gemini"
      },
      "gemini-3.5-flash-lite": {
        "title": "Gemini 3.5 Flash Lite",
        "group": "gemini-lite",
        "provider": "gemini"
      },
      "gemini-3.1-flash-lite": {
        "title": "Gemini 3.1 Flash Lite",
        "group": "gemini-lite",
        "provider": "gemini"
      },
      "gemini-2.5-flash": {
        "title": "Gemini 2.5 Flash",
        "group": "gemini-flash",
        "provider": "gemini"
      },
      "gemini-2.5-flash-lite": {
        "title": "Gemini 2.5 Flash Lite",
        "group": "gemini-lite",
        "provider": "gemini"
      },
      "gemini-4-hydrogen": {
        "title": "Gemini 4 Hydrogen",
        "group": "gemini-lite",
        "provider": "gemini"
      },
      "gemma-4-31b-it": {
        "title": "Gemma 4 31B IT",
        "group": "gemma-4",
        "provider": "gemini"
      },
      "deepseek-ai": {
        "model": "deepseek-ai/DeepSeek-V3",
        "title": "DeepSeek V3",
        "provider": "SiliconAI"
      },
      "qwen": {
        "model": "Qwen/Qwen2.5-72B-Instruct",
        "title": "Qwen 2.5 72B",
        "provider": "SiliconAI"
      }
    },
    "ai-providers": {
      "gemini": {
        "transport": "gemini",
        "authorization": "url",
        "webhook": "https://generativelanguage.googleapis.com/v1beta/models/{$model}:generateContent?key={$apikey}",
        "apikey": "ВАШ_КЛЮЧ_API"
      },
      "OpenRouter": {
        "transport": "openai",
        "authorization": "bearer",
        "webhook": "https://openrouter.ai/api/v1/chat/completions",
        "apikey": "ВАШ_КЛЮЧ_API"
      },
      "SiliconAI": {
        "transport": "openai",
        "authorization": "bearer",
        "webhook": "https://api.siliconflow.com/v1/chat/completions",
        "apikey": "ВАШ_КЛЮЧ_API"
      }
    }
  },
  "Session": {
    "AlwaysSend": {
      "OpenTabs": false,
      "ProjectInfo": true,
      "ProjectFileTree": false
    }
  }
}
```

Для работы через OpenAI-совместимый API укажите `"transport": "openai"`, соответствующий адрес вебхука и токен авторизации.

---

## 4. Первый запуск и работа

1. Откройте рабочий проект в NetBeans.
2. В контекстном меню проекта выберите **Sparky: Чат** (или откройте окно через **Window → Sparky → Чат**).
3. Все регламенты по архитектуре и конфигурации зашиты в плагин. Достаточно поставить задачу в свободной форме — Искра не только адаптирует файлы проекта, но и самостоятельно настроит параметры самого плагина, подтянет контекст через протокол `needs` и сформирует точечные патчи.
