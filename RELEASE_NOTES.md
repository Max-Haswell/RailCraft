### Внесённые изменения

| # | Описание изменения | Коммит |
|---:|---|---|
| 1 | Обновлена база Railcraft до GTNH 9.18.2; сохранены fake-player ownership и защита EventHelper. | [2704a21](https://github.com/Max-Haswell/RailCraft/commit/2704a21) · [65de447](https://github.com/Max-Haswell/RailCraft/commit/65de447) |
| 2 | Обновлена серверная интеграция EventHelper до 1.13.8; версии библиотек закреплены и проверяются по SHA-256 при сборке. | [2704a21](https://github.com/Max-Haswell/RailCraft/commit/2704a21) · [9674bbc](https://github.com/Max-Haswell/RailCraft/commit/9674bbc) |
| 3 | Сохранены отдельные client/server JAR. Клиентская сборка не содержит EventHelper и отключает его protection/config hooks. | [65de447](https://github.com/Max-Haswell/RailCraft/commit/65de447) |
| 4 | Проверено состояние fake-player профиля при чтении/записи NBT; устранено сохранение устаревшего профиля при отсутствии или повреждении NBT-данных. | Исправление в v4 |

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.2-GTNH-v4-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.2-GTNH-v4-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/1.7.10-1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
