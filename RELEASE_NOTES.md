### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Дополнительные блоки, срезаемые зачарованием разрушения на Crowbar, снова учитывают уровень Fortune при выпадении дропа. | [5fa12fa](https://github.com/Max-Haswell/RailCraft/commit/5fa12fa) |
| 2 | Проверка блоков в радиусе Crowbar пропускает незагруженные чанки и не загружает их принудительно. | [5fa12fa](https://github.com/Max-Haswell/RailCraft/commit/5fa12fa) |
| 3 | При записи владельца без имени или UUID старые значения удаляются из NBT, чтобы не сохранялась чужая идентичность вагона или блока. | [5fa12fa](https://github.com/Max-Haswell/RailCraft/commit/5fa12fa) |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v10-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v10-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/1.7.10-1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
