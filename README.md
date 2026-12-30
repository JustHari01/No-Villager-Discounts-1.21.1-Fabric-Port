# No Villager Discounts (UNOFFICIAL)

Build with Gradle 8.14.3 and Java 21 using gradle build. Based on the behavior of [the original Fabric 1.0 release](https://modrinth.com/mod/no-villager-discounts/version/dcZJFqPb). This implementation uses vanilla entity NBT instead of Architectury attributes.

## Keep villager prices predictable

By default, curing a zombie villager and earning Hero of the Village grant no new price discounts. Ordinary trade reputation and existing gossip still affect prices.

Install on a Fabric 1.21.1 server or in your singleplayer mods folder with Java 21 and Fabric Loader 0.16.14+. Multiplayer clients can join without the mod.

## Adjust the discounts

Start once to generate config/no_villager_cure_discount.json. Edit the file while the server is stopped and restart to apply changes.

- For half-strength cure rewards, set disableCureDiscount to false and nerfCureDiscount to 0.5.
- For normal raid discounts, set disableHeroOfTheVillage to false and nerfHeroOfTheVillage to 1.
- The original spelling capCureAtempts is retained. Set it to false for unlimited qualifying cures, or set maxCureAttempts to the number of rewards per villager.

The port stores the counter on the villager and applies the cap even at full strength. It does not import counters from the old attribute system.

Dedicated server tests verified zero, half and full Hero discounts and checked cure reputation with and without the cap. Client menus were not tested.

Unofficial Fabric port by JustHari01 based on [PandaIsMyName1's MIT-licensed No Villager Discounts](https://www.curseforge.com/minecraft/mc-mods/no-villager-discounts). [Port source](https://github.com/JustHari01/No-Villager-Discounts-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon preparation and documentation.
