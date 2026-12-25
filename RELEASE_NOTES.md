### Изменения в v35

- Исправлен краш при создании вагонеток в клиентских сборках, где отсутствует поле `Entity.renderDistanceWeight`: RailCraft теперь устанавливает множитель только при наличии этого поля. [Коммит](https://github.com/Max-Haswell/RailCraft/commit/cd9b7e8)

---

### Установка

1. Установите Minecraft 1.7.10 и совместимый Forge (сборка использует Forge 10.13.4.1614).
2. На клиент поместите `Railcraft-v9.18.3-GTNH-v35-client.jar` в папку `mods`.
3. На сервер поместите `Railcraft-v9.18.3-GTNH-v35-server.jar` в папку `mods` вместо клиентского JAR.
4. Установите на сервер [EventHelper](https://github.com/Max-Haswell/EventHelper/releases/tag/v1.13.8). Клиентская сборка EventHelper не требует.
5. Удалите предыдущие версии Railcraft на клиенте и сервере, если они установлены.
