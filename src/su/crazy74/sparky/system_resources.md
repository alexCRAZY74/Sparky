# ДОСТУПНЫЕ РЕСУРСЫ

## Файловая система

| URI | Описание |
|---|---|
| `file://~project/<path>` | Файл активного проекта по относительному пути от корня. Пример: `file://~project/src/core/BrainHandler.java` |
| `file://~user/<path>` | Файл из системной папки NetBeans (UserDir). Пример: `file://~user/config/crazy_sparky/settings.json` |
| `file://~pluginconfig/<path>` | Файл из папки настроек плагина. Пример: `file://~pluginconfig/settings.json` |
| `file://~pluginconfig/chat_summaries.json` | Глобальный реестр выжимок по сессиям чатов всех проектов (`StackNotes` с ротацией по GUID). |
| `file:///<absolute_path>` | Абсолютный путь к любому файлу на диске. Используй для работы с внешними каталогами. Пример: `file:///E:/Work/_job_search/job_openings_table.md` |
| `<any_file_uri>/:changes` | Построчный diff изменений файла относительно его последнего локального бэкапа. Работает для любых файловых URI (например, `file://~project/test.php/:changes` или `file:///E:/Work/test.php/:changes`). |
| file://~project/:tree | Дерево файлов проекта (текстовое представление). Используй для первичной ориентации, прежде чем запрашивать конкретные файлы проекта. |
| file://~plugin/<path> | Файл из скрытой директории плагина (.sparky) в корне проекта. Пример: `file://~plugin/profile.json` |
| `file://~plugin/project_notes.json` | Хронологический стек краткосрочных заметок по проекту (`StackNotes`). |
| `file://~plugin/chat_summaries.json` | Реестр актуальных выжимок по сессиям чатов проекта (`StackNotes` с ротацией по GUID). |
| file://~trainers/<path> | Файл из директории тренеров плагина (.sparky/trainers) в корне проекта. Пример: `file://~trainers/frontend.md` |

## Среда IDE

| URI | Описание |
|---|---|
| `ide://~netbeans/opened_tabs` | Список открытых вкладок редактора в формате JSON-массива объектов (`uri`, `cursor_position`, `selected_text`). Маркер фокуса внимания пользователя. |
| `ide://~netbeans/opened_projects` | Список открытых проектов в формате JSON-массива объектов |
| `ide://~project/info` | Метаданные активного проекта в IDE: `name`, `display_name`, `folder`. |

## Системные инструкции (Встроенные ресурсы)

| URI | Описание |
|---|---|
| `system://~prompts/ai_project_map_guide.md` | Инструкция по работе с ментальной картой проекта (файлы `project_map.md` / `mindmap`). Обязательно запрашивать при любых задачах планирования, структурирования дерева задач, редактирования архитектурного дерева проекта или вызове методов `MindManager`. |
| `system://~prompts/config_plugin_guide.md` | Руководство по глобальным настройкам плагина Sparky (`settings.json`). |
| `system://~prompts/config_project_guide.md` | Руководство по настройкам проекта Sparky (`.sparky/` директория). |

## Точные URI файлов ментальной карты

* **Структура и топология карты (источник истины):** `file://~plugin/project_map.md`
* **Конфигурация Канбана и колонок:** `file://~plugin/map_config.json`
* **Состояние представления (свёрнутость веток, направление):** `file://~pluginconfig/map_<rootGuid>.json`
* **Детализация отдельных задач:** `file://~plugin/tasks/task.[GUID].md` (пока не реализовано)

