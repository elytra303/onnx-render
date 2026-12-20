# onnx render

Стартовый клиентский мод для **Minecraft Java Edition 26.2** на Fabric. Пока мод только пишет `onnx render initialized` в лог клиента. Fabric API не требуется.

## Сборка и запуск

Установите **JDK 25** и **Gradle 9.5.1**. Для первой сборки нужен интернет: Gradle скачает зависимости, включая файлы игры с серверов Mojang.

```sh
gradle build
gradle runClient
```

Сборка создаёт `build/libs/onnx-render-0.1.0.jar`. Для обычной установки поместите JAR в папку `mods` клиентского профиля Minecraft **26.2** с Fabric Loader **0.20.1**.

## GitHub Actions

[Build](.github/workflows/build.yml) запускается при push и pull request. После успешной сборки JAR доступен в разделе **Artifacts** соответствующего запуска под именем `onnx-render`.
