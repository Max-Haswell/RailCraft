### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Исправлено падение клиента при создании Railcraft tile entity: fake-player контейнер создаётся через совместимый конструктор с профилем и tile entity, без несовместимого вызова `ModNexusFactory.wrapFake`. | [d233646](https://github.com/Max-Haswell/RailCraft/commit/d233646) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v30-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v30-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
