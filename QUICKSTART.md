# Quick Start: Sparky for Apache NetBeans

Sparky is an engineering assistant and task-planning tool built into the Apache NetBeans IDE. The project repository is available at [GitHub](https://github.com/alexCRAZY74/Sparky).

---

## 1. Environment Requirements and JavaFX

The plugin interface (the embedded browser for the mind map and the chat) requires a Java runtime with full **JavaFX (OpenJFX)** support.

* **Recommended build:** **BellSoft Liberica JDK 21 (Full package)**. Standard OpenJDK or Oracle JDK builds without JavaFX cause a `ClassNotFoundException: javafx.*` error when the plugin windows are opened.
* **IDE:** Apache NetBeans 21 or newer.
* **Configuration:** Make sure NetBeans is actually running on this JDK (the `jdkhome` parameter in `etc/netbeans.conf`).

---

## 2. Installing the Plugin

1. Download the plugin's binary package `*.nbm` from the [Releases](https://github.com/alexCRAZY74/Sparky/releases) section.
2. In the NetBeans main menu open: **Tools → Plugins → Downloaded** tab.
3. Click **Add Plugins...**, select the downloaded `.nbm` file and confirm the installation (**Install**).
4. Restart the IDE if prompted.

---

## 3. Configuring the AI Provider

Open the configuration file from the main menu: **Window → Sparky → Settings**. If the file does not exist, the plugin creates it automatically at `config/crazy_sparky/settings.json`.

Minimal configuration to get started:

```json
{
  "language": "en",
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
        "apikey": "YOUR_API_KEY"
      },
      "OpenRouter": {
        "transport": "openai",
        "authorization": "bearer",
        "webhook": "https://openrouter.ai/api/v1/chat/completions",
        "apikey": "YOUR_API_KEY"
      },
      "SiliconAI": {
        "transport": "openai",
        "authorization": "bearer",
        "webhook": "https://api.siliconflow.com/v1/chat/completions",
        "apikey": "YOUR_API_KEY"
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

To work through an OpenAI-compatible API, set `"transport": "openai"`, the corresponding webhook address and the authorisation token.

---

## 4. First Run and Usage

1. Open a working project in NetBeans.
2. In the project's context menu choose **Sparky: Chat** (or open the window via **Window → Sparky → Chat**).
3. All rules for architecture and configuration are built into the plugin. Simply state the task in free form: Sparky will not only adapt the project files but also configure the plugin's own parameters, pull in context through the `needs` protocol and produce targeted patches.
