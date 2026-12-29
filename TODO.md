# Defensive Measures — TODO List

## Current Ticket: [Implement Trebuchet Platform (#79)](#implement-trebuchet-platform-79)

- [ ] **Trebuchet Platform Crafting & Parts**
  - [x] Finalize Fabrication Matrix recipes (`trebuchet_platform_base`, `trebuchet_platform_vertical_frame` with `count: 2`, `trebuchet_platform_axel`, and final `trebuchet_platform` assembly)
  - [x] Move `fabmat_trebuchet_platform_base.json` into `_fabrication_matrix/parts/tier3/trebuchet_platform/` alongside the other parts
  - [x] Add Trebuchet part items to `data/dm/tags/item/trebuchet_platform.json` and sync lang entries across `en_us`, `fil_ph`, `ru_ru`, `zh_cn`
  - [ ] Create recipe advancement for all Trebuchet parts and final assembly.
  - [ ] Add Trebuchet Platform crafting recipes to the workshop recipe list. 
  - [ ] Add Trebuchet Platform's flat recipe to the workshop recipe list.
- [ ] **Long-Range Turret & Projectile Chunk Simulation**
  - [ ] Add per-dimension `SavedData` registry for long-range turrets (`maxAttackRange > simulationDistance * 16`)
  - [ ] Issue self-expiring `TicketType` (1 chunk, ~60-tick TTL) on a 20–40 tick cadence when any player is within a registered turret's attack range
  - [ ] Add short-TTL Ender-Pearl-style chunk ticket + hard flight-time/range cap for long-range projectiles so shots don't freeze mid-air across non-ticking chunks
  - [ ] Bump `BLOCK_PROJECTILE` `clientTrackingRange` in `ModEntities.java` from `8` (128 blocks) to `10`–`12` (160–192 blocks)

---

## Remaining for `v1.2.0-beta`

- [ ] **[Reduce Projectile Persistence After Block Hit (#76)](#reduce-projectile-persistence-after-block-hit-76)**
  - [ ] Halve kinetic projectile ground despawn time in `TurretProjectileEntity#tickDespawn()` from `1200` ticks (60s) to `600` ticks (30s)
- [ ] **Refactor `BaseTurretModel` Core Animations**
  - [ ] Migrate `setup`, `teardown`, `shoot`, and `death` animations to use the new `Animation` record
- [ ] **Remaining Tier 3 Turrets**
  - [ ] Implement **Howitzer** (reusing `IndirectFireTurret` arc-targeting interface)
- [ ] **Unit Testing (Final Item for `v1.2.0-beta`)**
  - [ ] Add JUnit test suite covering pure-Java logic (`MathUtil` ballistics, `AttributeValues` cascading config, `CustomShapedRecipePattern`, etc.)

---

## Backlog & Future Updates

- [ ] **`TurretItemRetrievedCriterion`** — Rework into an advancement trigger for crafting/creating the player's first turret
- [ ] **`TargetPlayerGoal`** — Finish full implementation once turret UI is added
- [ ] **Manual Emplacements Update (Drawing Board)**
  - [ ] 20mm Oerlikon, Puckle Gun, Hotchkiss Revolving Cannon
  - [ ] Fun Easter egg: shootable `Cannon Head` arm-cannon (Flint & Steel + string + cannonball) & pompadour head mode
- [ ] **`v1.5-beta` Roadmap** — Villager variants & structures

---

## Detailed Notes

### Update Code to 26.3 for Defensive Measures v1.2.0-beta (#75)

## Implement Trebuchet Platform (#79)

# Trebuchet Platform

Trebuchet is a form of catapult that uses counterweight instead of torsion/tension to power its shots.

<img alt="Image" src="https://github.com/user-attachments/assets/df8be0b4-58d4-480f-bf23-548be21de0d3" />

[From HowStuffWorks](https://history.howstuffworks.com/european-history/trebuchet.htm)

The defensive emplacement is considered as a Tier-3 turret and thus, can only be crafted in the Workshop.

As for its projectile, it will lob blocks as a custom block entity under the Defensive Measures namespace, allowing for a broader customization. Said projectile will be under the Explosive Projectile base class and for now, will use Cobblestone. The reasoning behind the use of Explosive Projectile as base class is for a future implementation that will allow Block Projectiles to be explosive, depending on a configuration.

This turret will be part of the Tier-3 turrets, occupying a 3x3 area and can only be crafted with the 9x9 bench called [Workshop](https://github.com/Virus5600/Defensive-Measures-Mod/issues/48).

## Reduce Projectile Persistence After Block Hit (#76)

According to **[PlagueDottore](https://www.curseforge.com/members/plaguedottore)** in CurseForge:
> Small feedback, if possible, reduce the time it takes for ballista bolts to disappear (maybe by half). If you have a few, like 10-20 and they keep shooting, the bolts start to stack up and it hits the FPS.
> Maybe of course I missed some menu where you can edit it, but if it is part of the mod, would be amazing if you adjust it - really helps with performance.

With this in mind, persistence time will be reduced to 30 seconds (600 ticks), halving the persistence time of any kinetic projectiles' life from the original 60 seconds (1200 ticks).

If issue persist, re-open this issue and peg the persistence time further to just 10 seconds (200 ticks).
